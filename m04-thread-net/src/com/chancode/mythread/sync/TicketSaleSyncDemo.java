package com.chancode.mythread.sync;

/**
 * 多线程同步售票演示：3 个窗口线程并发售卖 100 张电影票。
 */
public class TicketSaleSyncDemo {

    public static void main(String[] args) {
        TicketWindowThread window1 = new TicketWindowThread("窗口1");
        TicketWindowThread window2 = new TicketWindowThread("窗口2");
        TicketWindowThread window3 = new TicketWindowThread("窗口3");

        window1.start();
        window2.start();
        window3.start();
    }
}
