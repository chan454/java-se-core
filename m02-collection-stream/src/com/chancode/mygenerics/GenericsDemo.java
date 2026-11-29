package com.chancode.mygenerics;

import java.util.ArrayList;

public class GenericsDemo {
    public static void main(String[] args) {
        // 泛型类：编译期就锁定只能放 String，get 出来无需强转
        MyArrayList<String> list = new MyArrayList<>();

        list.add("a");
        list.add("b");
        list.add("c");

        System.out.println(list.get(1)); // b
        System.out.println(list);        // [a, b, c]（只打印有效元素）

        System.out.println("-------------------");

        // 泛型方法：E 由实参自动推断为 Integer
        ArrayList<Integer> list2 = new ArrayList<>();
        ListUtil.addAll(list2, 1, 2, 3);

        System.out.println(list2); // [1, 2, 3]
    }
}
