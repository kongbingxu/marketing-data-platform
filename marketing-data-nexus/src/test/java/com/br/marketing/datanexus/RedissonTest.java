package com.br.marketing.datanexus;


import lombok.extern.slf4j.Slf4j;
import org.redisson.Redisson;
import org.redisson.api.RBucket;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.core.io.ClassPathResource;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/**
 * @author lixiang
 */
@Slf4j
public class RedissonTest {

    public static void main(String[] args) throws IOException {
        log.info("redisson测试");
        Config config = Config.fromYAML(new ClassPathResource("redisson.yml").getInputStream());
        RedissonClient redissonClient = Redisson.create(config);

        //test
        testLock(redissonClient);
    }

    public static void test01(RedissonClient redissonClient) {
        log.info("test01");
        RBucket<String> bucket = redissonClient.getBucket("test");
        bucket.set("test01");
        String value = bucket.get();
        System.out.println(value);
    }

    public static void testLock(RedissonClient redissonClient) {
        log.info("testLock");
        String lockKey = "testLock";
        RLock lock = redissonClient.getLock(lockKey);
        boolean lockFlag = false;
        try {
            // 尝试获取锁,最多等待5秒,20秒之后自动释放
            lockFlag = lock.tryLock(5, 40, TimeUnit.SECONDS);
            if (lockFlag) {
                // 获取锁成功
                log.info("获取锁成功");
                Thread.sleep(20000);
                log.info("业务处理完成");
            } else {
                // 获取锁失败
                log.info("获取锁失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (lockFlag &&lock.isHeldByCurrentThread()) {
                lock.unlock();
                log.info("释放锁成功");
            }
        }
    }
}
