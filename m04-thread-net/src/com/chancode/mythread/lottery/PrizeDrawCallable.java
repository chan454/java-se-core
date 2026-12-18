package com.chancode.mythread.lottery;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/**
 * 基于 {@link Callable} 的多线程抽奖任务。
 *
 * <p>核心要点：
 * <ul>
 *   <li>通过构造方法注入共享奖池 {@code prizePool}，各线程在各自方法栈内维护局部中奖记录 {@code drawnPrizes}；</li>
 *   <li>以共享奖池对象本身作为同步锁，确保每次洗牌与移除操作线程安全且不重复发奖；</li>
 *   <li>全部抽完后返回当前线程抽到的最大奖项金额，若未抽到任何奖项则返回 {@code null}。</li>
 * </ul>
 */
public class PrizeDrawCallable implements Callable<Integer> {

    private final List<Integer> prizePool;

    /**
     * 构造抽奖任务。
     *
     * @param prizePool 多个抽奖线程共享的奖池集合
     */
    public PrizeDrawCallable(List<Integer> prizePool) {
        this.prizePool = prizePool;
    }

    @Override
    public Integer call() {
        List<Integer> drawnPrizes = new ArrayList<>();

        while (true) {
            synchronized (prizePool) {
                if (prizePool.isEmpty()) {
                    System.out.println(Thread.currentThread().getName() + " 抽中奖项明细：" + drawnPrizes);
                    break;
                }
                Collections.shuffle(prizePool);
                Integer prize = prizePool.remove(0);
                drawnPrizes.add(prize);
            }

            // 锁外短暂休眠，便于多个抽奖箱线程交替抽取
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        if (drawnPrizes.isEmpty()) {
            return null;
        }
        return Collections.max(drawnPrizes);
    }
}
