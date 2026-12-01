package com.chancode.mytreemap;

import java.util.StringJoiner;
import java.util.TreeMap;

/**
 * TreeMap 应用演示：统计字符串中每个字母出现的次数，并按 "a(6)b(5)..." 格式拼接输出。
 * 选 TreeMap 是为了让结果按键（字符）自然升序排列。
 */
public class TreeMapCharCountDemo {
    public static void main(String[] args) {
        // 目标：统计 "abbbbasadabdkasdkad" 中各字母出现次数，并按指定格式输出

        // 统计思路对比：
        // 1. 独立计数器变量：字符种类一多就难以维护
        // 2. Map 集合：键存元素、值存次数；需要对结果排序时用 TreeMap，否则 HashMap 即可

        String str = "abbbbasadabdkasdkad";

        // 键是 char（从 String 中逐个截取的字符），不是 String
        TreeMap<Character, Integer> treeMap = new TreeMap<>();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            if (treeMap.containsKey(c)) {
                // 已存在：取出次数自增后覆盖回去
                int count = treeMap.get(c);
                count++;
                treeMap.put(c, count);
            } else {
                // 首次出现：次数记为 1
                treeMap.put(c, 1);
            }
        }

        // 输出：{a=6, b=5, d=4, k=2, s=2}
        System.out.println(treeMap);

        // 按 "字母(次数)" 的格式拼接：分隔符为空串，每个片段单独 add
        StringJoiner sj = new StringJoiner("");
        treeMap.forEach((Character key, Integer value) -> sj.add(String.valueOf(key)).add("(").add(String.valueOf(value)).add(")"));

        // 输出：a(6)b(5)d(4)k(2)s(2)
        System.out.println(sj);
    }
}
