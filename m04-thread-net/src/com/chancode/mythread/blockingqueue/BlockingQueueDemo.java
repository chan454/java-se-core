package com.chancode.mythread.blockingqueue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

/**
 * 有界阻塞队列（{@link ArrayBlockingQueue}）实现生产者-消费者模型演示。
 *
 * <p>队列容量设为 {@code 2} 表示餐桌最多同时放置 2 碗面条（缓冲区上限），
 * 生产与消费总次数通过 {@code TOTAL_BOWLS} 显式控制以便线程正常结束。
 */
public class BlockingQueueDemo {

    private static final int QUEUE_CAPACITY = 2;
    private static final int TOTAL_BOWLS = 10;

    public static void main(String[] args) {
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(QUEUE_CAPACITY);

        Cook cook = new Cook("厨师", queue, TOTAL_BOWLS);
        Foodie foodie = new Foodie("吃货", queue, TOTAL_BOWLS);

        cook.start();
        foodie.start();
    }
}
