package com.chancode.mytreemap;

import java.util.TreeMap;

/**
 * TreeMap 自定义键演示：键为实现 Comparable 的 Student 对象，
 * 排序依赖 Student 的自然排序（先年龄，后姓名）。
 */
public class TreeMapCustomKeyDemo {
    public static void main(String[] args) {

        TreeMap<Student, String> treeMap = new TreeMap<>();

        // 两人年龄相同，比较姓名字典序：lisi < zhangsan，故 lisi 排在前面
        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("lisi", 23);

        treeMap.put(s1, "Beijing");
        treeMap.put(s2, "Shanghai");

        // 输出：{Student{name='lisi', age=23}=Shanghai, Student{name='zhangsan', age=23}=Beijing}
        System.out.println(treeMap);
    }
}
