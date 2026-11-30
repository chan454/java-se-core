package com.chancode.myset;

import java.util.TreeSet;

/**
 * 比较器排序：用 Lambda 传入 Comparator，按"长度优先、长度相同再按字典序"排序。
 * 排序规则完全由比较器决定，不依赖元素自身是否重写 compareTo。
 */
public class ComparatorStringDemo {
    public static void main(String[] args) {

        TreeSet<String> ts = new TreeSet<>((o1, o2) -> {
            // 第一级：按长度升序
            int i = o1.length() - o2.length();
            // 第二级：长度相同再按字典序，保证元素唯一、避免被 TreeSet 去重
            return i == 0 ? o1.compareTo(o2) : i;
        });

        ts.add("c");
        ts.add("ab");
        ts.add("df");
        ts.add("qwer");

        System.out.println(ts); // [c, ab, df, qwer]
    }
}
