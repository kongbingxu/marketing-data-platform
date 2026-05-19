package com.br.marketing.common.util.thread;

import com.br.common.util.BrExecutors;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadPoolExecutor;

@Service
public class ThreadFactory {

    public static ThreadPoolExecutor createThreadPool(ThreadConfig ThreadConfig){
        ThreadPoolExecutor pool = BrExecutors.getThreadPool(ThreadConfig.getCoreSize(), ThreadConfig.getMaxSize());
        return pool;
    }
}
