package com.chancode.myset;

import java.util.TreeSet;

/**
 * 自定义对象自然排序：Student 实现 Comparable 并重写 compareTo（按年龄升序），
 * 直接放入 TreeSet 即可自动排序，无需额外传入比较器。
 */
public class ComparableStudentDemo {
    public static void main(String[] args) {

        TreeSet<Student> ts = new TreeSet<>();

        Student s1 = new Student("zhangsan", 23);
        Student s2 = new Student("lisi", 24);
        Student s3 = new Student("wangwu", 25);

        // 乱序添加，验证 TreeSet 会按 compareTo 的规则（年龄）自动排序
        ts.add(s2);
        ts.add(s1);
        ts.add(s3);

        System.out.println(ts);
    }
}
