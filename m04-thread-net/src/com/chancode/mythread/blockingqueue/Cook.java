package com.chancode.mythread.blockingqueue;

import java.util.concurrent.BlockingQueue;

/**
 * 基于阻塞队列的生产者线程（厨师）。
 *
 * <p>调用 {@link BlockingQueue#put(Object)} 放入元素，队列已满时由队列内部锁自动阻塞等待。
 */
public class Cook extends Thread {

    private final BlockingQueue<String> queue;
    private final int totalCount;

    /**
     * 构造厨师线程。
     *
     * @param name       线程名称
     * @param queue      生产与消费共享的有界阻塞队列
     * @param totalCount 计划生产的总碗数
     */
    public Cook(String name, BlockingQueue<String> queue, int totalCount) {
        super(name);
        this.queue = queue;
        this.totalCount = totalCount;
    }

    @Override
    public void run() {
        for (int i = 1; i <= totalCount; i++) {
            String food = "第 " + i + " 碗面条";
            try {
                queue.put(food);
                System.out.println(getName() + " 放入了" + food);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
