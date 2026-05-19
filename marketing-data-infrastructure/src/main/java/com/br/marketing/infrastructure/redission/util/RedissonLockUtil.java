package com.br.marketing.infrastructure.redission.util;

import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;

import java.util.concurrent.TimeUnit;

/**
 * redis分布式锁工具类
 * @author lixiang
 * @date: 2021/3/19
 */
@Slf4j
public class RedissonLockUtil {
	private RedissonClient redissonClient;

	public void setRedissonClient(RedissonClient locker) {
		redissonClient = locker;
	}

	/**
	 * 获取RLock实例
	 *
	 * @param lockKey
	 * @return
	 */
	public RLock getLock(String lockKey) {
		return redissonClient.getLock(lockKey);
	}

	/**
	 * 加锁
	 * 
	 * @param lockKey
	 * @return
	 */
	public RLock lock(String lockKey) {
		RLock lock = redissonClient.getLock(lockKey);
		lock.lock();
		return lock;
	}
	
	public static boolean tryLock(RLock lock, long waitTime, long leaseTime, TimeUnit unit) {
		try {
			long time = unit.toMillis(waitTime);
	        long current = System.currentTimeMillis();
			boolean tryLock = lock.tryLock(0, leaseTime, unit);
			if(tryLock) {
				return true;
			}
			
			while (!tryLock) {
				long remain = time - (System.currentTimeMillis() - current);
				if (remain <= 0) {
					return false;
				}
				Thread.sleep(100);
				tryLock = lock.tryLock(0, leaseTime, unit);
			}
			return true;
		}
		catch (Exception e) {
			log.error("tryLock is error", e);
			Thread.currentThread().interrupt();
			return false;
		}
	}

	/**
	 * 释放锁
	 * 
	 * @param lockKey
	 */
	public void unlock(String lockKey) {
		RLock lock = redissonClient.getLock(lockKey);
		lock.unlock();
	}

	/**
	 * 释放锁
	 * 
	 * @param lock
	 */
	public void unlock(RLock lock) {
		lock.unlock();
	}
}