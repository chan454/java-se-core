package com.chancode.poker.shuffle;

import java.util.ArrayList;
import java.util.Collections;

/**
 * 斗地主发牌演示 —— 版本一：只洗牌，不排序。
 *
 * <p>本版本聚焦「发牌」这一件事：一副牌抽象成 {@code List<String>}，用
 * {@link Collections#shuffle(List)} 打乱后按轮询分给三家，剩下的顺序问题
 * 留给 {@code poker.serial} 与 {@code poker.value} 两个版本用不同思路解决。
 *
 * <p>这里选 {@code List} 而不是 {@code Set}，是因为业务关心的正是「洗完之后
 * 的先后顺序」，而 {@code Set} 会立刻把这层顺序信息丢掉。
 */
public class PokerGame {

    /**
     * 一副牌，共 4 × 13 + 2 = 54 张。
     *
     * <p>用静态代码块初始化：静态代码块随类的加载执行且仅执行一次，
     * 相当于「一副牌只生成一次」，反复调用 {@link #deal()} 不会不断往里累加元素。
     */
    private static final ArrayList<String> POKERS = new ArrayList<>();

    static {
        // 花色统一用单码元字符（♠ U+2660 等），不要带 U+FE0F 变体选择符：
        // 一旦下游用 substring(0, 1) 取花色，多出的码元会让点数解析串错位并抛 NumberFormatException
        String[] colors = {"♠", "♣", "♦", "♥"};
        String[] numbers = {
                "3", "4", "5", "6", "7", "8", "9", "10",
                "J", "Q", "K", "A", "2"
        };

        // 双重循环配对花色与点数，先定花色再遍历点数
        for (String color : colors) {
            for (String number : numbers) {
                POKERS.add(color + number);
            }
        }

        // 两张王不参与花色配对，单独追加
        POKERS.add("blackJoker");
        POKERS.add("redJoker");
    }

    /** 全部逻辑都是静态的，把构造方法私有化，杜绝无意义的实例化 */
    private PokerGame() {
    }

    /**
     * 洗牌并模拟发牌，结果直接打印到控制台。
     */
    public static void deal() {
        Collections.shuffle(POKERS);

        ArrayList<String> lord = new ArrayList<>();
        ArrayList<String> player1 = new ArrayList<>();
        ArrayList<String> player2 = new ArrayList<>();
        ArrayList<String> player3 = new ArrayList<>();

        // 前 3 张留作底牌，后 51 张按 i % 3 轮询发给三家，正好每家 17 张；
        // 底牌分支用 continue 提前结束，避免它再参与下面的取模分配
        for (int i = 0; i < POKERS.size(); i++) {
            String card = POKERS.get(i);

            if (i <= 2) {
                lord.add(card);
                continue;
            }

            if (i % 3 == 0) {
                player1.add(card);
            } else if (i % 3 == 1) {
                player2.add(card);
            } else {
                player3.add(card);
            }
        }

        lookPoker("topCards", lord);
        lookPoker("Eric", player1);
        lookPoker("Leo", player2);
        lookPoker("Alfred", player3);
    }

    /**
     * 打印某一方持有的牌，一行一人。
     *
     * @param name 玩家名称
     * @param hand 该玩家的手牌
     */
    private static void lookPoker(String name, ArrayList<String> hand) {
        System.out.print(name + ": ");

        for (String poker : hand) {
            System.out.print(poker + " ");
        }

        System.out.println();
    }
}
