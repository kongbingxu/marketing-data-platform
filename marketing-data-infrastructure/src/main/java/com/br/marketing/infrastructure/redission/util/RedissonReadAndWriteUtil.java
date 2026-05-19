package com.br.marketing.infrastructure.redission.util;

import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

/**
 * @description RedissonReadAndWriteUtil
 * @author lixiang
 * @date 2020/10/22 17:29
 */
@Component(value="RedissonReadAndWriteUtil")
public class RedissonReadAndWriteUtil extends AbstractRedissonUtil{

    @Resource(name = "redissonRW")
    private RedissonClient redissonClient;
    
    private RedissonReadAndWriteUtil instance;

    @PostConstruct
    public void init() {
    	instance = this;
    }

    @Override
	public RedissonClient getRedissonClient() {
		return instance.redissonClient;
	}
}