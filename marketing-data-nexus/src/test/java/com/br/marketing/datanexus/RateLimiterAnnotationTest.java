package com.br.marketing.datanexus;

import com.alibaba.fastjson.JSONObject;
import com.br.marketing.common.result.Result;
import com.br.marketing.domain.pushexport.model.entity.push.RateLimiterConfig;
import com.br.marketing.infrastructure.domain.pushexport.ratelimit.RateLimitService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.concurrent.CountDownLatch;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = DataNexusMain.class)
@Slf4j
public class RateLimiterAnnotationTest {
    
    @Autowired
    private RateLimitService rateLimitService;
    
    private static final int threadCount = 10;
 
    @Test
    public void testAnnotation() throws InterruptedException {
        log.warn("start");
        CountDownLatch latch = new CountDownLatch(threadCount);

        for (int i = 0; i < threadCount; i++) {
            new Thread(() -> {
                String threadName = Thread.currentThread().getName();
                log.info("threadName: {}, call", threadName);
                Result callResult = rateLimitService.call("", null);
                log.info("threadName: {}, call result: {}:", threadName, JSONObject.toJSONString(callResult));
                latch.countDown();
                log.info("threadName: {}, latch count {}", threadName, latch.getCount());
            }).start();
        }
        log.info("latch.await()");
        latch.await();
        log.info("end");
    }

    @Test
    public void testParamsConfig() throws InterruptedException {
        log.warn("start testParamsConfig");
        CountDownLatch latch = new CountDownLatch(threadCount);

        for (int i = 0; i < threadCount; i++) {
            new Thread(() -> {
                String threadName = Thread.currentThread().getName();
                log.info("threadName: {}, call", threadName);
                RateLimiterConfig config = new RateLimiterConfig();
                config.setName("rateLimiter");
                config.setMode("1");
                config.setRate("1");
                config.setRateInterval("10");
                config.setRateIntervalUnit("s");
                config.setAcquireRate("1");
                config.setAcquireWaitInterval("20");
                config.setAcquireWaitIntervalUnit("s");
                Result callResult = rateLimitService.call("", config);
                log.info("threadName: {}, call result: {}:", threadName, JSONObject.toJSONString(callResult));
                latch.countDown();
                log.info("threadName: {}, latch count {}", threadName, latch.getCount());
            }).start();
        }
        log.info("latch.await()");
        latch.await();
        log.info("end");
    }
}