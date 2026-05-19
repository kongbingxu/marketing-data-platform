package com.br.marketing.domain.pushexport.gateway;

import com.br.marketing.common.constants.context.ContextItemConstants;
import com.br.marketing.common.result.Result;
import com.br.marketing.common.result.ResultCode;
import com.br.marketing.common.util.thread.ThreadConfig;
import com.br.marketing.common.util.thread.ThreadFactory;
import com.br.marketing.common.util.thread.ThreadPoolListenerFactory;
import com.br.marketing.domain.pushexport.factory.PushSoleFactory;
import com.br.marketing.domain.pushexport.model.entity.config.PushExportConfig;
import com.br.marketing.domain.pushexport.model.entity.context.PushContext;
import com.br.marketing.domain.pushexport.model.entity.push.PushDataCollection;
import com.br.marketing.domain.pushexport.model.entity.push.PushMappingRule;
import com.br.marketing.domain.pushexport.model.entity.push.PushSoleData;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.aop.framework.AopContext;

import javax.annotation.Resource;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;

@Slf4j
public abstract class AbstractSinglePushGateway<S, T> implements PushGateway {

    @Resource
    private PushSoleFactory pushSoleFactory;

    @Override
    public Result push(PushDataCollection pushDataCollection, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        List<S> pushInDataList = pushDataCollection.getPushInDataList();
//        Result pushResult = pushByThreadPool(pushInDataList, pushExportConfig);
        Result pushResult = push(pushInDataList, pushExportConfig, pushContext);
        return pushResult;
    }

    public Result pushByThreadPool(List<S> pushInDataList, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        // Step create ThreadPool
        ThreadConfig pushThread = pushExportConfig.getPushThread();
        // TODO 修改为检查线程池是否存在，存在使用，不存在创建
        ThreadPoolExecutor pool = ThreadFactory.createThreadPool(pushThread);

        // Step listenThreadPool
        Thread listenThread = ThreadPoolListenerFactory.createListener(pool);

        CompletableFuture<Result> future = CompletableFuture.supplyAsync(() -> {
            Result pushResult;
            try {
                pushResult = push(pushInDataList, pushExportConfig, pushContext);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            return pushResult;
        }, pool);
        Result result = future.join();

        // remove ListenThreadPool
        ThreadPoolListenerFactory.removeListener(listenThread);

        return result;
    }

    public Result push(List<S> pushInDataList, PushExportConfig pushExportConfig, PushContext pushContext) throws Exception {
        for (S pushInData : pushInDataList) {
            try {
                // beforeCall  e.g change status
                Result beforeResult = beforeCall(pushInData);
                if (beforeResult == null || !beforeResult.isSuccess()) {
                    continue;
                }

                String apiCode = (String) pushContext.get(ContextItemConstants.API_CODE);
                if (ObjectUtils.isNotEmpty(pushExportConfig.getPushSoleRule())) {
                    PushSoleData pushSoleData = pushSoleFactory.assemblePushSoleData(pushInData, pushExportConfig.getPushSoleRule(), apiCode);
                    boolean apply = pushSoleFactory.apply(pushSoleData, pushExportConfig.getPushSoleRule());
                    if (apply) {
                        log.warn("去重策略已拦截");
                        continue;
                    }
                }

                // push mapping
                Result<T> mappingResult = mappingPushData(pushInData, pushExportConfig.getPushMappingRule());
                if (mappingResult == null || !mappingResult.isSuccess() || mappingResult.getData() == null) {
                    continue;
                }
                T pushOutData = mappingResult.getData();

                // push
                AbstractSinglePushGateway gateway = (AbstractSinglePushGateway) AopContext.currentProxy();
                Result pushResult = gateway.push(pushOutData, pushExportConfig.getRetryRule());
                // afterCall  e.g change end status
                Result afterResult = afterCall(pushInData, pushOutData, pushResult);
                if (afterResult == null || !afterResult.isSuccess()) {
                    log.warn("单条push, afterCall异常");
                }
            } catch (Exception e) {
                log.warn("单条push异常", e);
            }
        }
        return new Result().setCode(ResultCode.SUCCESS.getValue());
    }

    public abstract Result beforeCall(S pushInData) throws Exception;

    public abstract Result<T> mappingPushData(S pushInData, PushMappingRule pushMappingRule) throws Exception;

    /**
     * 实现接口的推送方法
     * @param pushOutData 推送参数
     * @param retryRule 重试参数
     * @return
     * @throws Exception
     */
    public abstract Result push(T pushOutData, RetryRule retryRule) throws Exception;

    public abstract Result afterCall(S pushInData, T pushOutData, Result pushResult);
}