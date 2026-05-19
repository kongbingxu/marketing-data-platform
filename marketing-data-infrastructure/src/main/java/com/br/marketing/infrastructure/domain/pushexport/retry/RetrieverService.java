package com.br.marketing.infrastructure.domain.pushexport.retry;

import com.br.marketing.common.annoation.Retryable;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.model.entity.push.RetryRule;
import com.github.rholder.retry.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class RetrieverService {

    @Resource
    private RetryFactory retryFactory;

    public boolean call(String param) {
        // 构建重试实例 可以设置重试源且可以支持多个重试源 可以配置重试次数或重试超时时间，以及可以配置等待时间间隔
        Retryer<Boolean> retriever = RetryerBuilder.<Boolean>newBuilder()
                // 重试的异常类以及子类
                .retryIfExceptionOfType(Exception.class)
                // 根据返回值进行重试
                .retryIfResult(result -> !result)
                // 设置等待间隔时间,每次请求间隔1s
                .withWaitStrategy(WaitStrategies.fixedWait(2, TimeUnit.SECONDS))
                // 设置最大重试次数,尝试请求5次
                .withStopStrategy(StopStrategies.stopAfterAttempt(5))
                .withRetryListener(new RetryListener() {
                    @Override
                    public <V> void onRetry(Attempt<V> attempt) {
                        System.out.println("RetryListener: 第" + attempt.getAttemptNumber() + "次调用");
                    }
                })
                .build();
        try {
            return retriever.call(() -> randomResult(param));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    /**
     * 根据随机数模拟各种情况
     */
    public boolean randomResult(String param) throws Exception {
        log.warn("进入测试任务，参数：{}", param);

        int i = new Random().nextInt(10);
        log.warn("随机生成的数：{}", i);
        switch (i) {
            case 0: {
                log.warn("数字为0，返回成功");
                return true;
            }
            case 1: {
                log.warn("数字为1，返回失败");
                return false;
            }
            case 2:
            case 3:
            case 4:
            case 5: {
                log.warn("数字为2、3、4、5，抛出参数异常");
                throw new IllegalArgumentException("参数异常");
            }
            default: {
                log.warn("数字大于5，抛出自定义异常");
                throw new Exception("远程调用失败");
            }
        }
    }

    /**
     * 显式调用retryPush
     * @param param
     * @return
     * @throws Exception
     */
    public Result retryPush(String param) throws Exception {
        RetryRule retryRule = new RetryRule();
        retryRule.setRetryNowAttempts(3);
        retryRule.setRetryDbAttempts(3);
        retryRule.setDelay(2);
        retryRule.setDelayUnit("s");
        Result result = retryFactory.retryPush(retryRule, () -> new Result().setDate(randomResult(param)));
        return result;
    }

    /**
     * 注解调用retry
     * @param param
     * @return
     * @throws Exception
     */
    @Retryable(retryNowAttempts = "#retryRule.retryNowAttempts", retryDbAttempts = "3", delay = "2", delayUnit = "'s'")
    public Result callRetry(String param, RetryRule retryRule) throws Exception {
        boolean b = randomResult(param);
        return b? new Result().success(): new Result().failure();
    }

}