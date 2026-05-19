package com.br.marketing.infrastructure.domain.pushexport.retry;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.github.rholder.retry.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class RetryFactory {

    public Retryer<Result> buildRetryer(int retryNowAttempts, long delay, TimeUnit timeUnit) {
        // 构建重试实例 可以设置重试源且可以支持多个重试源 可以配置重试次数或重试超时时间，以及可以配置等待时间间隔
        Retryer<Result> retriever = RetryerBuilder.<Result>newBuilder()
                // 重试的异常类以及子类
                .retryIfExceptionOfType(Exception.class)
                // 根据返回值进行重试
                .retryIfResult(result -> !result.isSuccess())
                // 设置等待间隔时间,每次请求间隔1s
                .withWaitStrategy(WaitStrategies.fixedWait(delay, timeUnit))
                // 设置最大重试次数,尝试请求5次
                .withStopStrategy(StopStrategies.stopAfterAttempt(retryNowAttempts))
                .withRetryListener(new RetryListener() {
                    @Override
                    public <V> void onRetry(Attempt<V> attempt) {
                        long attemptNumber = attempt.getAttemptNumber();
                        V result = attempt.getResult();
                        log.warn("RetryListener: 第{}次调用, result: {}", attemptNumber, JSONObject.toJSONString(result));
                    }
                })
                .build();
       return retriever;
    }

    public Result retryPush(RetryRule retryRule, Callable<Result> callable) throws Exception {
        Retryer<Result> retriever = buildRetryer(retryRule.getRetryNowAttempts(), retryRule.getDelay(), retryRule.getFormatDelayUnit());
        Result callResult = retriever.call(callable);

        if(retryRule.getRetryDbAttempts()<1){
            return callResult;
        }

        String jsonString = JSONObject.toJSONString(callable);
        log.warn(jsonString);
        return callResult;
    }
}