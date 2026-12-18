package com.chancode.mythread.waitnotify;

/**
 * 消费者线程（吃货）：基于 {@code wait / notifyAll} 与厨师线程交替协作。
 *
 * <p>核心要点：
 * <ul>
 *   <li>使用 {@code while} 循环检查餐桌状态，防止虚假唤醒；</li>
 *   <li>遵循「先更新共享状态（扣减剩余碗数并清空餐桌标记），再调用 {@code notifyAll()} 唤醒生产者」的规范顺序。</li>
 * </ul>
 */
public class Foodie extends Thread {

    public Foodie(String name) {
        super(name);
    }

    @Override
    public void run() {
        while (true) {
            synchronized (Desk.LOCK) {
                while (Desk.foodFlag == 0 && Desk.remainingCount > 0) {
                    try {
                        Desk.LOCK.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                if (Desk.remainingCount == 0) {
                    break;
                }

                Desk.remainingCount--;
                System.out.println(getName() + " 吃掉了一碗面条，还能再吃 " + Desk.remainingCount + " 碗");
                Desk.foodFlag = 0;
                Desk.LOCK.notifyAll();
            }
        }
    }
}
