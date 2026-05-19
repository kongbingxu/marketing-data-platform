package com.br.marketing.infrastructure.domain.pushexport.ratelimit;

import com.br.marketing.common.annoation.RateLimiter;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.model.entity.push.RateLimiterConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RateLimitService {

    /**
     * 注解调用RateLimiter
     * @param param
     * @return
     * @throws Exception
     */
    @RateLimiter(
            name = "'call_rateLimiter'",
            mode = "'1'", rate = "'1'",
            rateInterval = "'5'",
            rateIntervalUnit = "'s'",
            acquireRate = "1",
            acquireWaitInterval = "20",
            acquireWaitIntervalUnit = "'s'"
    )
    public Result call(String param, RateLimiterConfig rateLimiterConfig){
        Result result = new Result();
        log.warn("acquired");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return result.success();
    }

}