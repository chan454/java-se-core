package com.chancode.myfunction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 构造方法引用演练：利用 {@code 类名::new} 将字符串流直接映射为 {@link Student} 集合。
 *
 * <p>当函数式接口 {@code Function<String, Student>} 的入参与返回值类型与
 * {@link Student#Student(String)} 构造器匹配时，可将匿名内部类/Lambda 简写为 {@code Student::new}。
 */
public class ConstructorReferenceDemo {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Collections.addAll(list, "zhangsan,24", "lisi,18", "wangwu,26");

        // 通过构造方法引用替代 s -> new Student(s)
        List<Student> students = list.stream()
                .map(Student::new)
                .collect(Collectors.toList());

        System.out.println(students);
    }
}
