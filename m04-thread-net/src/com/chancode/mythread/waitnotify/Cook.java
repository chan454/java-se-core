package com.chancode.mythread.waitnotify;

/**
 * 生产者线程（厨师）：基于 {@code wait / notifyAll} 与吃货线程交替协作。
 *
 * <p>核心要点：
 * <ul>
 *   <li>使用 {@code while} 循环检查等待条件，避免线程被虚假唤醒后误生产；</li>
 *   <li>出餐后先更新 {@link Desk#foodFlag} 状态，再调用 {@code notifyAll()} 唤醒消费者。</li>
 * </ul>
 */
public class Cook extends Thread {

    public Cook(String name) {
        super(name);
    }

    @Override
    public void run() {
        while (true) {
            synchronized (Desk.LOCK) {
                while (Desk.foodFlag == 1 && Desk.remainingCount > 0) {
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

                System.out.println(getName() + " 做好了一碗面条");
                Desk.foodFlag = 1;
                Desk.LOCK.notifyAll();
            }
        }
    }
}
