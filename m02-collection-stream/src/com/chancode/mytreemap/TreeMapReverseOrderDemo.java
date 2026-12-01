package com.chancode.mytreemap;

import java.util.Comparator;
import java.util.TreeMap;

/**
 * TreeMap 自定义排序演示：构造时传入比较器，实现按键降序排列。
 */
public class TreeMapReverseOrderDemo {
    public static void main(String[] args) {

        // 自定义比较器：把 o1、o2 反过来比，即得到降序
        TreeMap<Integer, String> treeMap = new TreeMap<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                // 用 Integer.compare 而非 o2 - o1，避免 int 溢出
                return Integer.compare(o2, o1);
            }
        });

        treeMap.put(1, "a");
        treeMap.put(2, "b");
        treeMap.put(3, "c");

        // 输出：{3=c, 2=b, 1=a}
        System.out.println(treeMap);
    }
}
