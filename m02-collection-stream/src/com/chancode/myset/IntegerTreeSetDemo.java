package com.chancode.myset;

import java.util.Iterator;
import java.util.TreeSet;

/**
 * TreeSet 基础练习：演示 Integer 元素的自动排序与去重，以及三种遍历方式。
 */
public class IntegerTreeSetDemo {
    public static void main(String[] args) {

        TreeSet<Integer> ts = new TreeSet<>();

        // 故意乱序且重复添加，才能验证"排序 + 去重"两个特性
        ts.add(3);
        ts.add(1);
        ts.add(2);
        ts.add(2);

        System.out.println(ts); // [1, 2, 3]，重复的 2 被吞掉

        System.out.println("----------");

        // 方式一：迭代器遍历
        Iterator<Integer> it = ts.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        System.out.println("----------");

        // 方式二：增强 for（底层还是迭代器，只是语法糖）
        for (Integer i : ts) {
            System.out.println(i);
        }

        System.out.println("----------");

        // 方式三：forEach + Lambda（JDK8+）
        ts.forEach((i) -> System.out.println(i));
    }
}
