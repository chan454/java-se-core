package com.chancode.mythread.waitnotify;

/**
 * 等待唤醒机制（{@code wait / notifyAll}）演示：厨师与吃货交替完成 10 碗面的生产与消费。
 */
public class WaitNotifyDemo {

    public static void main(String[] args) {
        Cook cook = new Cook("厨师");
        Foodie foodie = new Foodie("吃货");

        cook.start();
        foodie.start();
    }
}
