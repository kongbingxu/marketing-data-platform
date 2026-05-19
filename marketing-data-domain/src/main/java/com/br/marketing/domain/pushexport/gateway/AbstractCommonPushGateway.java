package com.br.marketing.domain.pushexport.gateway;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.factory.PushSoleFactory;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.aop.framework.AopContext;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
public abstract class AbstractCommonPushGateway<S, T> implements PushGateway {

    @Resource
    private PushSoleFactory pushSoleFactory;

    @Override
    public Result push(PushDataCollection pushDataCollection, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        List<S> pushInDataList = pushDataCollection.getPushInDataList();
        Result pushResult = push(pushInDataList, pushExportConfig, pushContext);
        return pushResult;
    }

    public Result push(List<S> pushInDataList, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        Result result = new Result().failure();
        String apiCode = (String) pushContext.get(ContextItemConstants.API_CODE);
        if (CollectionUtils.isEmpty(pushInDataList)) {
            return result;
        }
        try {
            // push sole
            PushSoleRule pushSoleRule = pushExportConfig.getPushSoleRule();
            List<S> soledPushInDataList = pushInDataList.stream().filter(data -> {
                try {
                    PushSoleData pushSoleData = pushSoleFactory.assemblePushSoleData(data, pushSoleRule, apiCode);
                    boolean apply = pushSoleFactory.apply(pushSoleData, pushSoleRule);
                    return !apply;
                } catch (Exception e) {
                    return true;
                }
            }).collect(Collectors.toList());

            log.warn("soledPushInDataList: " + JSONObject.toJSONString(soledPushInDataList));
            if (CollectionUtils.isEmpty(soledPushInDataList)) {
                return result.success();
            }

            // beforeCall
            Result beforeResult = beforePush(soledPushInDataList, pushContext);
            if (beforeResult == null || !beforeResult.isSuccess()) {
                return result.failure();
            }

            // push mapping
            Result<List<T>> mappingResult = mappingPushData(soledPushInDataList, pushExportConfig.getPushMappingRule());
            if (mappingResult == null || !mappingResult.isSuccess() || mappingResult.getData() == null) {
                return result.failure();
            }
            List<T> pushOutDataList = mappingResult.getData();

            // push
            AbstractCommonPushGateway gateway = (AbstractCommonPushGateway) AopContext.currentProxy();
            Result pushResult = gateway.push(pushOutDataList, pushExportConfig.getRetryRule());
            if (pushResult == null || !pushResult.isSuccess()) {
                return result.failure();
            }

            // afterCall
            Result afterResult = afterPush(soledPushInDataList, pushOutDataList, pushResult);
            if (afterResult == null || !afterResult.isSuccess()) {
                log.warn("afterCall异常");
            }
        } catch (Exception e) {
            log.warn("push异常", e);
        }
        return result.success();
    }

    public abstract Result beforePush(List<S> pushInDataList, PushContext pushContext) throws Exception;

    public abstract Result<List<T>> mappingPushData(List<S> pushInDataList, PushMappingRule pushMappingRule) throws Exception;

    public abstract Result push(List<T> pushOutDataList, RetryRule retryRule) throws Exception;

    public abstract Result afterPush(List<S> pushInData, List<T> pushOutData, Result pushResult);
}