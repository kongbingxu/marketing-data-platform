package com.br.marketing.infrastructure.service.redis;

import io.lettuce.core.KeyValue;
import io.lettuce.core.ScriptOutputType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface RedisClient {
     void set(String key, String value);

    /**
     * 写入值，并且加上过期时间
     *
     * @param key
     * @param value
     * @param seconds 秒
     */
     void setex(String key, String value, int seconds);

    /**
     * key不存在才会写入
     * 失效时间和写入操作非原子性
     *
     * @param key     redisKey
     * @param value   redis值
     * @param seconds 失效时间 单位秒
     * @return
     */
    Boolean setnx(String key, String value, int seconds);

    String get(String key);

    //删除key
    long del(String key);

    /**
     * INCR命令用于由一个递增key的整数值。如果该key不存在，返回1
     *
     * @param key
     * @return
     */
    Long incr(String key);

    /**
     * 增加传入的数量
     *
     * @param key
     * @param number
     * @return
     */
    Long incrBy(String key, long number);

    /**
     * 给key添加过期时间
     *
     * @param key
     * @param seconds 单位 秒
     * @return
     */
    Boolean expire(String key, int seconds);

    /**
     * 获取该hash的所有key
     *
     * @param hkey
     * @return
     */
    List<String> hkeys(String hkey);

    /**
     * 获取该hash中key的值
     *
     * @param hkey
     * @param key
     * @return
     */
    String hget(String hkey, String key);

    List<KeyValue<String, String>> hmget(String hkey, String... key);


    /**
     * 给hash赋值一个key和value
     *
     * @param hkey
     * @param key
     * @param value
     * @return
     */
    Boolean hset(String hkey, String key, String value);

    String hset(String hkey, HashMap<String, String> map);

    /**
     * 删除hash中的key
     *
     * @param hkey
     * @param key
     * @return
     */
    Long hdel(String hkey, String key);
    /**
     * 删除hash中的key
     *
     * @param hkey
     * @param key
     * @return
     */
    Long hdel(String hkey, String... key);

    /**
     * 获取hash的长度
     *
     * @param hkey
     * @return
     */
    Long hlen(String hkey);

    /**
     * 判断数据key是否存在
     *
     * @param key
     * @return
     */
    Boolean exists(String key);

    /**
     * set添加一个list
     *
     * @param key
     * @param value
     * @return 返回的添加成功的数量
     */
    Long sadd(String key, List<String> value);

    /**
     * set添加一个数组
     *
     * @param key
     * @param member
     * @return 返回添加成功的数量
     */
    Long saddMember(String key, String... member);

    /**
     * 判断set中是否存在该对象
     *
     * @param key
     * @param member
     * @return
     */
    Boolean sismember(String key, String member);


    /**
     * 返回set中所有的成员
     *
     * @param key
     * @return
     */
    Set<String> smembers(String key);

    /**
     * 2022/11/17 15:53
     * 移除集合中的指定 key 的一个或多个随机元素，移除后会返回移除的元素
     */
    Set<String> spop(String key, int count);

    /**
     * 2022/9/1 17:55
     * 获取set元素中的个数
     */
    Long scard(String key);

    void lock(String lockKey, String value);

    boolean lock(String lockKey, String requestId, Long milliseconds);

    boolean unlock(String lockKey, String requestId);

    void delBigSet(String bigSetKey, int deleteCount);

    void delBigHash(String bigSetKey, int deleteCount);
    Object eval(String script, ScriptOutputType outputType, String[] keys, String... args);

    /**
     * 2024-03-12 13:48
     * 返回哈希表中，所有的字段和值
     *
     * @param hkey hash key
     * @return 字段名(field name), 字段的值(value)
     */
    Map<String, Object> hgetall(String hkey);

    Boolean hsetnx(String hkey, String field, String value);
}
