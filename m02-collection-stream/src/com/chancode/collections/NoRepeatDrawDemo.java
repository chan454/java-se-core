package com.chancode.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 * 不放回抽样演示：单轮内用 remove 把抽中者移出候选池，保证不重复；
 * 一轮抽空后把暂存区回灌候选池，再进入下一轮。
 */
public class NoRepeatDrawDemo {

    /** 抽取轮数 */
    private static final int ROUNDS = 2;

    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        // 候选池
        ArrayList<String> pool = new ArrayList<>();
        Collections.addAll(pool, "a", "b", "c", "d");

        // 本轮已抽中的人，轮次结束后归还候选池
        ArrayList<String> drawn = new ArrayList<>();

        for (int round = 1; round <= ROUNDS; round++) {
            System.out.println("第" + round + "轮");

            // 内层以「池子是否为空」作为终止条件：原写法提前缓存 size，
            // 一旦缓存值大于真实剩余数量，nextInt(0) 会直接抛 IllegalArgumentException
            while (!pool.isEmpty()) {
                String name = pool.remove(RANDOM.nextInt(pool.size()));
                drawn.add(name);
                System.out.println(name);
            }

            pool.addAll(drawn);
            drawn.clear();
        }
    }
}
