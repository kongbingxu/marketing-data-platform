package com.br.marketing.infrastructure.redission.util;

import org.redisson.api.*;

import java.time.Duration;
import java.util.Collection;
import java.util.concurrent.TimeUnit;

/**
 * @author lixiang
 * @description RedissonReadUtil
 * @date 2024/11/12 17:29
 */
public abstract class AbstractRedissonUtil {

    public abstract RedissonClient getRedissonClient();

    public Object get(String key) {
        return getRBucket(key).get();
    }

    public void set(String key, Object value) {
        getRBucket(key).set(value);
    }

    public void set(String key, Object value, Duration duration) {
        getRBucket(key).set(value, duration);
    }

    public boolean delete(String key) {
        return getRBucket(key).delete();
    }

    public boolean isExists(String key) {
        return getRBucket(key).isExists();
    }

    public boolean rQAdd(String key, Object o) {
        return getRQueue(key).add(o);
    }

    public Object rQPoll(String key) {
        return getRQueue(key).poll();
    }

    public boolean rQAddAll(String key, Collection<?> c) {
        return getRQueue(key).addAll(c);
    }

    public int rQSize(String key) {
        return getRQueue(key).size();
    }

    /**
     * 获取字符串对象
     *
     * @param objectName
     * @return
     */
    public <T> RBucket<T> getRBucket(String objectName) {
        RBucket<T> bucket = getRedissonClient().getBucket(objectName);
        return bucket;
    }

    /**
     * 获取Map对象
     *
     * @param objectName
     * @return
     */
    public <K, V> RMap<K, V> getRMap(String objectName) {
        RMap<K, V> map = getRedissonClient().getMap(objectName);
        return map;
    }

    /**
     * 获取有序集合
     *
     * @param objectName
     * @return
     */
    public <V> RSortedSet<V> getRSortedSet(String objectName) {
        RSortedSet<V> sortedSet = getRedissonClient().getSortedSet(objectName);
        return sortedSet;
    }

    /**
     * 获取集合
     *
     * @param objectName
     * @return
     */
    public <V> RSet<V> getRSet(String objectName) {
        RSet<V> rSet = getRedissonClient().getSet(objectName);
        return rSet;
    }

    /**
     * 获取列表
     *
     * @param objectName
     * @return
     */
    public <V> RList<V> getRList(String objectName) {
        RList<V> rList = getRedissonClient().getList(objectName);
        return rList;
    }

    /**
     * 获取队列
     *
     * @param objectName
     * @return
     */
    public <V> RQueue<V> getRQueue(String objectName) {
        RQueue<V> rQueue = getRedissonClient().getQueue(objectName);
        return rQueue;
    }

    /**
     * 获取双端队列
     *
     * @param objectName
     * @return
     */
    public <V> RDeque<V> getRDeque(String objectName) {
        RDeque<V> rDeque = getRedissonClient().getDeque(objectName);
        return rDeque;
    }

    /**
     * 获取原子数
     *
     * @param objectName
     * @return
     */
    public RAtomicLong getRAtomicLong(String objectName) {
        RAtomicLong rAtomicLong = getRedissonClient().getAtomicLong(objectName);
        return rAtomicLong;
    }

    public RAtomicDouble getRAtomicDouble(String objectName) {
        RAtomicDouble RAtomicDouble = getRedissonClient().getAtomicDouble(objectName);
        return RAtomicDouble;
    }

    /**
     * 获取记数锁
     *
     * @param objectName
     * @return
     */
    public RCountDownLatch getRCountDownLatch(String objectName) {
        RCountDownLatch rCountDownLatch = getRedissonClient().getCountDownLatch(objectName);
        return rCountDownLatch;
    }

    /**
     * 获取消息的Topic
     *
     * @param objectName
     * @return
     */
    public RTopic getRTopic(String objectName) {
        RTopic rTopic = getRedissonClient().getTopic(objectName);
        return rTopic;
    }

    /**
     * 获取zset
     *
     * @param key
     * @return
     */
    public RScoredSortedSet<Object> getScoredSortedSet(String key) {
        RScoredSortedSet<Object> scoredSortedSet = getRedissonClient().getScoredSortedSet(key);
        return scoredSortedSet;
    }

    /**
     * 批量删除
     *
     * @param keys
     * @return
     */
    public void batchDel(String... keys) {
        this.getRedissonClient().getKeys().delete(keys);
    }
}