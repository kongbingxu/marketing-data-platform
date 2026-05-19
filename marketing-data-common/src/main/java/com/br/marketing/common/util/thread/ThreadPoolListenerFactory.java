package com.br.marketing.common.util.thread;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadPoolExecutor;

@Service
@Slf4j
public class ThreadPoolListenerFactory {

    public static Thread createListener(ThreadPoolExecutor threadPoolExecutor) {
        String taskId = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + Math.random();
        Thread thread = new Thread(() -> {
            try {
                while (true) {
                    log.warn(String.format("任务：%s 的线程池运行状态 " +
                                    "活动线程数：%d" +
                                    "，核心线程数：%d" +
                                    "，最大线程数：%d" +
                                    "，队列量：%d"
                            , taskId
                            , threadPoolExecutor.getActiveCount()
                            , threadPoolExecutor.getCorePoolSize()
                            , threadPoolExecutor.getMaximumPoolSize()
                            , threadPoolExecutor.getQueue().size()));

                    Thread.sleep(60000L);

                }
            } catch (InterruptedException e) {
                log.warn(String.format("任务监听线程：%s 收到中断信号", taskId));
            }
        });
        thread.start();
        return thread;
    }

    public static void removeListener(Thread thread) {
        if (thread != null) {
            thread.interrupt();
        }
    }
}
