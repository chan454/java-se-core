package com.chancode.poker.serial;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.TreeSet;

/**
 * 斗地主发牌演示 —— 版本二：给牌编号，借 TreeSet 的自然排序完成排牌。
 *
 * <p>核心思路是「把排序问题转化为序号问题」：给 54 张牌分配 1~54 的连续编号，
 * 且编号按<b>点数优先、花色其次</b>的顺序生成（3 的四花色占 1~4，4 的四花色占 5~8……），
 * 于是对编号做自然排序就等价于对牌面排序，一行比较器都不用写。
 *
 * <p>代价是引入了一张 {@code HashMap} 做「编号 → 牌面」的反查。
 */
public class PokerGame {

    /** 编号 → 牌面 */
    private static final HashMap<Integer, String> POKERS = new HashMap<>();

    /**
     * 编号池。
     *
     * <p>编号要单独放一个集合：发牌阶段洗的是编号、分的也是编号，
     * 只有到打印时才把编号翻译回牌面，这样排序压力全落在轻量级的 Integer 上。
     */
    private static final ArrayList<Integer> SERIALS = new ArrayList<>();

    static {
        String[] colors = {"♠", "♣", "♦", "♥"};
        String[] numbers = {
                "3", "4", "5", "6", "7", "8", "9", "10",
                "J", "Q", "K", "A", "2"
        };

        int serialNumber = 1;

        // 循环方向是本版本的关键：外层点数、内层花色。
        // 若写成外层花色、内层点数，连续编号就变成了「先按花色分组」，排序结果自然出错
        for (String number : numbers) {
            for (String color : colors) {
                POKERS.put(serialNumber, color + number);
                SERIALS.add(serialNumber);
                serialNumber++;
            }
        }

        // 53、54 留给两张王：小王在前、大王在后，编号更大即牌更大
        POKERS.put(serialNumber, "blackJoker");
        SERIALS.add(serialNumber);
        serialNumber++;

        POKERS.put(serialNumber, "redJoker");
        SERIALS.add(serialNumber);
    }

    /** 全部逻辑都是静态的，把构造方法私有化，杜绝无意义的实例化 */
    private PokerGame() {
    }

    /**
     * 洗牌并模拟发牌，结果直接打印到控制台。
     *
     * <p>打印顺序由 {@link TreeSet} 保证：牌一进入手牌集合就按编号升序排好了。
     */
    public static void deal() {
        // 洗的是编号，牌面再按编号去 map 中取
        Collections.shuffle(SERIALS);

        TreeSet<Integer> lord = new TreeSet<>();
        TreeSet<Integer> player1 = new TreeSet<>();
        TreeSet<Integer> player2 = new TreeSet<>();
        TreeSet<Integer> player3 = new TreeSet<>();

        // 与版本一相同的分配规则：前 3 张为底牌，后 51 张按 i % 3 轮询，每家 17 张
        for (int i = 0; i < SERIALS.size(); i++) {
            int serialNumber = SERIALS.get(i);

            if (i <= 2) {
                lord.add(serialNumber);
                continue;
            }

            if (i % 3 == 0) {
                player1.add(serialNumber);
            } else if (i % 3 == 1) {
                player2.add(serialNumber);
            } else {
                player3.add(serialNumber);
            }
        }

        lookPoker("topCards", lord);
        lookPoker("Eric", player1);
        lookPoker("Leo", player2);
        lookPoker("Alfred", player3);
    }

    /**
     * 把编号翻译回牌面并打印。
     *
     * @param name 玩家名称
     * @param hand 该玩家的手牌编号集合，遍历顺序即编号升序
     */
    private static void lookPoker(String name, TreeSet<Integer> hand) {
        System.out.print(name + ": ");

        for (Integer serialNumber : hand) {
            System.out.print(POKERS.get(serialNumber) + " ");
        }

        System.out.println();
    }
}
