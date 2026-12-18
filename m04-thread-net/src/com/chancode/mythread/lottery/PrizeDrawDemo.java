package com.chancode.mythread.lottery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/**
 * {@link java.util.concurrent.Callable} 与 {@link FutureTask} 综合演示：
 * 两个抽奖箱线程并发抽取共享奖池，并在结束后汇总各自抽到的最大奖项。
 */
public class PrizeDrawDemo {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        List<Integer> prizePool = new ArrayList<>();
        Collections.addAll(prizePool, 20, 10, 899, 400, 303, 2000);

        PrizeDrawCallable task = new PrizeDrawCallable(prizePool);

        FutureTask<Integer> box1Result = new FutureTask<>(task);
        FutureTask<Integer> box2Result = new FutureTask<>(task);

        Thread t1 = new Thread(box1Result, "抽奖箱1");
        Thread t2 = new Thread(box2Result, "抽奖箱2");

        t1.start();
        t2.start();

        // FutureTask.get() 会阻塞等待对应线程执行结束并返回结果
        Integer max1 = box1Result.get();
        Integer max2 = box2Result.get();

        System.out.println("抽奖箱1最大奖项：" + max1);
        System.out.println("抽奖箱2最大奖项：" + max2);
    }
}
