package com.br.marketing.infrastructure.redission.config;

import com.br.marketing.infrastructure.redission.util.RedissonLockUtil;
import lombok.extern.slf4j.Slf4j;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;

/**
 * @author lixiang
 * @date: 2021/3/19
 */
@Configuration
@Slf4j
public class RedissonConfig {

    /**
     * redissonRW 单机模式
     */
    @Bean(name = "redissonRW")
    RedissonClient redissonRW() throws IOException {
        log.info("redisson单机配置-RW");
        Config config = Config.fromYAML(new ClassPathResource("redisson.yml").getInputStream());
        return Redisson.create(config);
    }

    /**
     * RedissonLockUtil 装配locker类，并将实例注入到RedissonLockUtil中
     * @return
     */
    @Bean
    RedissonLockUtil redissonLockUtil(@Qualifier("redissonRW")RedissonClient redissonClient) {
        RedissonLockUtil redissonLockUtil = new RedissonLockUtil();
        redissonLockUtil.setRedissonClient(redissonClient);
        return redissonLockUtil;
    }
}
