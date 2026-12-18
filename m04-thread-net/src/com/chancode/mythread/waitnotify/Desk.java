package com.chancode.mythread.waitnotify;

/**
 * 生产者-消费者（等待唤醒机制）共享餐桌状态类。
 *
 * <p>集中维护共享状态与唯一公共锁对象 {@link #LOCK}，
 * 确保厨师线程与吃货线程在同一把锁上互斥访问并完成 {@code wait / notifyAll} 协作。
 */
public final class Desk {

    /**
     * 共享公共锁对象（声明为 final，防止引用被重新赋值导致锁失效）。
     */
    public static final Object LOCK = new Object();

    /**
     * 餐桌食物状态标记：0 表示暂无食物，1 表示已有食物待取用。
     */
    public static int foodFlag = 0;

    /**
     * 剩余待消费的食物总碗数。
     */
    public static int remainingCount = 10;

    private Desk() {
    }
}
