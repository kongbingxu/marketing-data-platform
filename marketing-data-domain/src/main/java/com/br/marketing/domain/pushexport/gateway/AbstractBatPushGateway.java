package com.br.marketing.domain.pushexport.gateway;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.factory.PushSoleFactory;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.aop.framework.AopContext;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
public abstract class AbstractBatPushGateway<S, T> implements PushGateway {

    /**
     * 单批条数上限
     */
    private static final int PUSH_BATCH_SIZE_LIMIT = 500;

    @Resource
    private PushSoleFactory pushSoleFactory;

    @Override
    public Result push(PushDataCollection pushDataCollection, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        Result pushResult = push(pushDataCollection.getPushInDataList(), pushExportConfig, pushContext);
        return pushResult;
    }

    public Result push(List<S> pushInDataList, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        Result result = new Result().failure();
        // push sole
        String apiCode = (String) pushContext.get(ContextItemConstants.API_CODE);
        PushSoleRule pushSoleRule = pushExportConfig.getPushSoleRule();
        List<S> soledPushInDataList = new ArrayList<>();
        if (ObjectUtils.isNotEmpty(pushExportConfig.getPushSoleRule())) {
            soledPushInDataList = pushInDataList.stream().filter(data -> {
                try {
                    PushSoleData pushSoleData = pushSoleFactory.assemblePushSoleData(data, pushSoleRule, apiCode);
                    boolean apply = pushSoleFactory.apply(pushSoleData, pushSoleRule);
                    return !apply;
                } catch (Exception e) {
                    return true;
                }
            }).collect(Collectors.toList());
        }else{
            soledPushInDataList = pushInDataList;
        }

        log.warn("soledPushInDataList: " + JSONObject.toJSONString(soledPushInDataList));
        if (CollectionUtils.isEmpty(soledPushInDataList)) {
            return result.success();
        }

        // 可通过 PushExportConfig.pushBatchSize 自定义，如 100
        int pageSize = resolvePushBatchSize(pushExportConfig);
        int totalCount = soledPushInDataList.size();
        int pageCount = totalCount % pageSize == 0 ? totalCount / pageSize : totalCount / pageSize + 1;
        for (int i = 1; i <= pageCount; i++) {
            List<S> subList;
            if (i == pageCount) {
                subList = soledPushInDataList.subList((i - 1) * pageSize, totalCount);
            } else {
                subList = soledPushInDataList.subList((i - 1) * pageSize, pageSize * (i));
            }

            // mapping pushData
            Result<T> mappingResult = mappingPushData(subList, pushContext, pushExportConfig.getPushMappingRule());
            if (mappingResult == null || !mappingResult.isSuccess() || mappingResult.getData() == null) {
                continue;
            }
            T pushOutData = mappingResult.getData();

            // push（retryRule 为空时给默认值，避免 @Retryable 切面 SpEL 取 #retryRule 为空；
            // rulePrecede=true 时切面整表使用该对象，与未配置重试时「只调一次、不落库重试」一致）
            AbstractBatPushGateway gateway = (AbstractBatPushGateway) AopContext.currentProxy();
            Result pushResult = gateway.push(pushOutData, resolveRetryRule(pushExportConfig));
            if (pushResult == null || !pushResult.isSuccess()) {
                continue;
            }

            // afterPush
            Result afterResult = afterPush(subList, pushOutData);
            if (afterResult == null || !afterResult.isSuccess()) {
                continue;
            }
        }
        return result.success().setDate(soledPushInDataList);
    }

    public abstract Result<T> mappingPushData(List<S> subPushInDataList, PushContext pushContext, PushMappingRule pushMappingRule) throws Exception;

    public abstract Result push(T pushOutData, RetryRule retryRule) throws Exception;

    public abstract Result afterPush(List<S> subPushInDataList, T pushOutData) throws Exception;

    /**
     * 解析每批推送条数：未配置、非正数时用默认值；超过上限时截断并打日志。
     */
    /**
     * 节点未配置 retryRule 时提供可安全传入 @Retryable 切面的默认值；
     * rulePrecede=true 时重试切面使用该对象全部字段，不再与注解中的 SpEL 拼接。
     */
    private static RetryRule resolveRetryRule(PushExportConfig pushExportConfig) {
        RetryRule rule = pushExportConfig != null ? pushExportConfig.getRetryRule() : null;
        if (rule != null) {
            return rule;
        }
        RetryRule fallback = new RetryRule();
        fallback.setRetryNowAttempts(3);
        fallback.setRetryDbAttempts(3);
        fallback.setDelay(2L);
        fallback.setDelayUnit("s");
        fallback.setRulePrecede(true);
        return fallback;
    }

    private static int resolvePushBatchSize(PushExportConfig pushExportConfig) {
        if (pushExportConfig == null || pushExportConfig.getPushBatchSize() == null) {
            return PUSH_BATCH_SIZE_LIMIT;
        }
        int configured = pushExportConfig.getPushBatchSize();
        if (configured < 1 || configured > PUSH_BATCH_SIZE_LIMIT) {
            log.warn("pushBatchSize={} 不在有效范围 [1, {}] 内，使用 {}",
                    configured, PUSH_BATCH_SIZE_LIMIT, PUSH_BATCH_SIZE_LIMIT);
            return PUSH_BATCH_SIZE_LIMIT;
        }
        return configured;
    }
}