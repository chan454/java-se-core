package com.chancode.poker.value;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/**
 * 斗地主发牌演示 —— 版本三：牌保持字符串形态，按牌面价值配 Comparator 排序。
 *
 * <p>与 {@code poker.serial} 用编号「借刀杀人」不同，本版本不预先给牌编号，
 * 而是排序时现场解析点数换算成价值：价值不同则价值优先，价值相同再用花色兜底，
 * 从而保证同点数的牌也有确定顺序，结果稳定可复现。
 *
 * <p>思路更贴近真实业务（牌本身就是牌面，不需要中间编号），代价是每次比较都要解析字符串。
 */
public class PokerGame {

    /** 一副牌，共 4 × 13 + 2 = 54 张 */
    private static final ArrayList<String> POKERS = new ArrayList<>();

    /**
     * 牌面 → 价值。
     *
     * <p>只登记无法直接当作数字使用的牌：J/Q/K/A/2 与两张王；
     * 3~10 不入表，取值时直接按字面数字解析，省掉一半以上的键。
     */
    private static final HashMap<String, Integer> VALUES = new HashMap<>();

    static {
        String[] colors = {"♠", "♣", "♦", "♥"};
        String[] numbers = {
                "3", "4", "5", "6", "7", "8", "9", "10",
                "J", "Q", "K", "A", "2"
        };

        // 双重循环配对花色与点数
        for (String color : colors) {
            for (String number : numbers) {
                POKERS.add(color + number);
            }
        }

        POKERS.add("blackJoker");
        POKERS.add("redJoker");

        // 2 高于 A，两张王远高于一切；数值间隔足够大，不会被普通点数追平
        VALUES.put("J", 11);
        VALUES.put("Q", 12);
        VALUES.put("K", 13);
        VALUES.put("A", 14);
        VALUES.put("2", 15);
        VALUES.put("blackJoker", 50);
        VALUES.put("redJoker", 100);
    }

    /** 全部逻辑都是静态的，把构造方法私有化，杜绝无意义的实例化 */
    private PokerGame() {
    }

    /**
     * 洗牌、发牌、排序，结果直接打印到控制台。
     */
    public static void deal() {
        Collections.shuffle(POKERS);

        // 必须先完整发牌、后统一排序：洗完牌立刻排序等于白洗，随机性会被覆盖掉
        ArrayList<String> lord = new ArrayList<>();
        ArrayList<String> player1 = new ArrayList<>();
        ArrayList<String> player2 = new ArrayList<>();
        ArrayList<String> player3 = new ArrayList<>();

        // 分配规则与前两版一致：前 3 张为底牌，后 51 张按 i % 3 轮询，每家 17 张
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

        order(lord);
        order(player1);
        order(player2);
        order(player3);

        lookPoker("topCards", lord);
        lookPoker("Eric", player1);
        lookPoker("Leo", player2);
        lookPoker("Alfred", player3);
    }

    /**
     * 打印某一方持有的牌，一行一人。
     *
     * @param name 玩家名称
     * @param hand 该玩家已排序的手牌
     */
    private static void lookPoker(String name, ArrayList<String> hand) {
        System.out.print(name + ": ");

        for (String poker : hand) {
            System.out.print(poker + " ");
        }

        System.out.println();
    }

    /**
     * 对手牌就地排序：先比点数价值，价值相同再比花色。
     *
     * @param hand 待排序的手牌
     */
    private static void order(ArrayList<String> hand) {
        hand.sort(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int value = getValue(o1) - getValue(o2);

                // 相减写法在本例安全：价值落在 3~100 的窄区间，不会溢出 int；
                // 若换成任意量级的分值，必须改用 Integer.compare 规避溢出
                if (value != 0) {
                    return value;
                }

                // 点数相同（如 ♠3 与 ♥3）时用花色定序，否则同点数牌的先后仍是随机的
                String color1 = o1.substring(0, 1);
                String color2 = o2.substring(0, 1);
                return color1.compareTo(color2);
            }
        });
    }

    /**
     * 取出一张牌的价值。
     *
     * @param card 牌面，形如 {@code "♠3"}、{@code "redJoker"}
     * @return 牌面价值，数值越大牌越大
     */
    private static int getValue(String card) {
        // 判断的必须是「这张牌是不是王」，而不是「映射表里有没有这个键」——
        // 原写法 VALUES.containsKey("blackJoker") 恒为 true，会让每张牌都返回 50，
        // 所有两两比较都相等，排序退化成只按花色分堆
        if ("blackJoker".equals(card)) {
            return VALUES.get("blackJoker");
        }

        if ("redJoker".equals(card)) {
            return VALUES.get("redJoker");
        }

        // 普通牌剥掉花色只留点数：J/Q/K/A/2 查表，3~10 直接按数字解析
        String number = card.substring(1);
        Integer value = VALUES.get(number);

        return value != null ? value : Integer.parseInt(number);
    }
}
