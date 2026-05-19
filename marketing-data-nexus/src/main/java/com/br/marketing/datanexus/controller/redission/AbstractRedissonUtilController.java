package com.br.marketing.datanexus.controller.redission;

import com.br.marketing.infrastructure.redission.util.AbstractRedissonUtil;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Collection;
import java.util.concurrent.TimeUnit;

/**
 * AbstractRedissonUtilController
 * @author lixiang
 *
 */
@Slf4j
public abstract class AbstractRedissonUtilController {

	public abstract AbstractRedissonUtil getUtil();

    @GetMapping("/get")
    @ApiOperation(value = "get", notes = "get")
    public Object get(String key) {
        Object o = getUtil().get(key);
        log.info(String.valueOf(o));
        return o;
    }

    @GetMapping("/set")
    @ApiOperation(value = "set", notes = "set")
    public void set(String key, String value) {
    	getUtil().set(key,value);
    }

    @GetMapping("/trySet")
    @ApiOperation(value = "trySet", notes = "trySet")
    public boolean trySet(String key, Object value) {
        return getUtil().getRBucket(key).trySet(value);
    }
 
    @GetMapping("/setByExpire")
    @ApiOperation(value = "setByExpire", notes = "setByExpire")
    public void setByExpire(String key, Object value, long time, TimeUnit unit) {
    	getUtil().getRBucket(key).set(value, time, unit);
    }
    
    @GetMapping("/trySetByExpire")
    @ApiOperation(value = "trySetByExpire", notes = "trySetByExpire")
    public boolean trySetByExpire(String key, Object value, long time, TimeUnit unit) {
        return getUtil().getRBucket(key).trySet(value, time, unit);
    }
    
    @GetMapping("/delete")
    @ApiOperation(value = "delete", notes = "delete")
    public boolean delete(String key) {
        return getUtil().getRBucket(key).delete();
    }
    
    @GetMapping("/isExists")
    @ApiOperation(value = "isExists", notes = "isExists")
    public boolean isExists(String key) {
        return getUtil().getRBucket(key).isExists();
    }
    
    @GetMapping("/rQAdd")
    @ApiOperation(value = "rQAdd", notes = "rQAdd")
    public boolean rQAdd(String key, Object o) {
        return getUtil().getRQueue(key).add(o);
    }
    
    @GetMapping("/rQPoll")
    @ApiOperation(value = "rQPoll", notes = "rQPoll")
    public Object rQPoll(String key) {
    	return getUtil().getRQueue(key).poll();
    }
    
    @GetMapping("/rQAddAll")
    @ApiOperation(value = "rQAddAll", notes = "rQAddAll")
    public boolean rQAddAll(String key, Collection<?> c) {
    	return getUtil().getRQueue(key).addAll(c);
    }
    
    @GetMapping("/rQSize")
    @ApiOperation(value = "rQSize", notes = "rQSize")
    public int rQSize(String key) {
    	return getUtil().getRQueue(key).size();
    }
    

}
