package com.chancode.mythread.sync;

/**
 * 多线程售票窗口线程。
 *
 * <p>核心要点：
 * <ul>
 *   <li>多个窗口线程共享静态票号 {@code ticket}，通过公共锁对象 {@code LOCK} 保证「判断余票 + 递增票号」的原子性；</li>
 *   <li>将短暂休眠放在同步块之外，避免线程持锁睡眠导致其他窗口无法交替执行；</li>
 *   <li>捕获 {@link InterruptedException} 时恢复线程中断标记并优雅退出。</li>
 * </ul>
 */
public class TicketWindowThread extends Thread {

    private static final int TOTAL_TICKETS = 100;
    private static final Object LOCK = new Object();
    private static int ticket = 0;

    public TicketWindowThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        while (true) {
            synchronized (LOCK) {
                if (ticket >= TOTAL_TICKETS) {
                    break;
                }
                ticket++;
                System.out.println(getName() + " 正在售出第 " + ticket + " 张票");
            }

            // 模拟出票耗时，放在锁外让多个窗口公平竞争 CPU
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
