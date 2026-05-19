package com.br.marketing.datanexus.controller.redission;

import com.br.marketing.infrastructure.redission.util.AbstractRedissonUtil;
import com.br.marketing.infrastructure.redission.util.RedissonReadAndWriteUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * RedissonController
 */
@RestController
@RequestMapping("/redisson")
@Slf4j
public class RedissonController extends AbstractRedissonUtilController{

    @Resource
    private RedissonReadAndWriteUtil redissonUtil;

	@Override
	public AbstractRedissonUtil getUtil() {
		return redissonUtil;
	}


}
