package com.chancode.mythread.blockingqueue;

import java.util.concurrent.BlockingQueue;

/**
 * 基于阻塞队列的消费者线程（吃货）。
 *
 * <p>调用 {@link BlockingQueue#take()} 获取元素，队列为空时由队列内部锁自动阻塞等待。
 */
public class Foodie extends Thread {

    private final BlockingQueue<String> queue;
    private final int totalCount;

    /**
     * 构造吃货线程。
     *
     * @param name       线程名称
     * @param queue      生产与消费共享的有界阻塞队列
     * @param totalCount 计划消费的总碗数
     */
    public Foodie(String name, BlockingQueue<String> queue, int totalCount) {
        super(name);
        this.queue = queue;
        this.totalCount = totalCount;
    }

    @Override
    public void run() {
        for (int i = 1; i <= totalCount; i++) {
            try {
                String food = queue.take();
                System.out.println(getName() + " 吃掉了" + food);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
