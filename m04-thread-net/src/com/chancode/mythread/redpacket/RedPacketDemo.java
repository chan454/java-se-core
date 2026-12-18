package com.chancode.mythread.redpacket;

/**
 * 多线程抢红包演示：5 名用户并发争抢 3 个总计 100 元的随机红包。
 */
public class RedPacketDemo {

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            new RedPacketThread("user" + i).start();
        }
    }
}
