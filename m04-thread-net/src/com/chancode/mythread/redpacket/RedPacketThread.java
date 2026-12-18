package com.chancode.mythread.redpacket;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

/**
 * 多线程抢红包线程（总金额 100 元，拆分为 3 个随机红包，精确到分）。
 *
 * <p>核心要点：
 * <ul>
 *   <li>采用 {@link BigDecimal} 进行金额运算，避免二进制浮点精度漂移；</li>
 *   <li>通过公共锁 {@code LOCK} 保证「余额判断、随机切分、扣减余额与个数」原子执行；</li>
 *   <li>每次随机上限为 {@code 剩余金额 - (剩余个数 - 1) * 0.01}，为后续红包保底预留 {@code 0.01} 元，
 *       最后一个红包直接获得全部剩余金额。</li>
 * </ul>
 */
public class RedPacketThread extends Thread {

    private static final BigDecimal MIN_AMOUNT = new BigDecimal("0.01");
    private static final Object LOCK = new Object();
    private static final Random RANDOM = new Random();

    private static BigDecimal remainingMoney = new BigDecimal("100.00");
    private static int remainingCount = 3;

    public RedPacketThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        synchronized (LOCK) {
            if (remainingCount == 0) {
                System.out.println(getName() + " 没抢到红包");
                return;
            }

            BigDecimal prize;
            if (remainingCount == 1) {
                // 最后一个红包直接拿走全部剩余金额
                prize = remainingMoney;
            } else {
                // 为剩下的 (remainingCount - 1) 个红包各保底预留 0.01 元
                BigDecimal reserved = MIN_AMOUNT.multiply(BigDecimal.valueOf(remainingCount - 1));
                BigDecimal maxBounds = remainingMoney.subtract(reserved);
                double randomValue = RANDOM.nextDouble() * maxBounds.doubleValue();
                prize = BigDecimal.valueOf(randomValue).setScale(2, RoundingMode.HALF_UP);
                if (prize.compareTo(MIN_AMOUNT) < 0) {
                    prize = MIN_AMOUNT;
                } else if (prize.compareTo(maxBounds) > 0) {
                    prize = maxBounds;
                }
            }

            remainingMoney = remainingMoney.subtract(prize);
            remainingCount--;
            System.out.println(getName() + " 抢到了 " + prize + " 元");
        }
    }
}
