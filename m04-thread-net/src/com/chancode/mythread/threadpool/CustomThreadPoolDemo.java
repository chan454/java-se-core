package com.chancode.mythread.threadpool;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * 自定义线程池（{@link ThreadPoolExecutor}）七大核心参数配置与使用演示。
 *
 * <p>参数说明：核心线程数 3、最大线程数 6、临时线程空闲存活时间 60 秒、
 * 有界任务队列容量 3、默认线程工厂、{@link ThreadPoolExecutor.AbortPolicy} 拒绝策略。
 */
public class CustomThreadPoolDemo {

    public static void main(String[] args) {
        ThreadPoolExecutor pool = new ThreadPoolExecutor(
                3,
                6,
                60,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(3),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );

        try {
            // 提交 6 个任务：3 个由核心线程直接执行，其余 3 个进入有界队列等待复用执行
            for (int i = 1; i <= 6; i++) {
                pool.submit(new PrintTask(i));
            }
        } finally {
            // 不再接收新任务，等待已提交任务全部执行完成后关闭线程池
            pool.shutdown();
        }
    }
}
