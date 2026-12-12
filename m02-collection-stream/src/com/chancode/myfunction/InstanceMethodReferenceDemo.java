package com.chancode.myfunction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 特定类型成员方法引用演练：利用 {@code 类名::成员方法名} 提取对象属性并收集为字符串数组。
 *
 * <p>{@code Student::getName} 属于「引用任意对象的实例方法」：
 * 流中的每个 {@link Student} 元素作为隐式第一参数（方法调用者），等价于 {@code s -> s.getName()}。
 */
public class InstanceMethodReferenceDemo {

    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("zhangsan", 23));
        list.add(new Student("lisi", 24));
        list.add(new Student("wangwu", 18));

        // 类名引用成员方法：将 Student 流映射为姓名 String 流，再通过数组构造引用收集
        String[] names = list.stream()
                .map(Student::getName)
                .toArray(String[]::new);

        System.out.println(Arrays.toString(names));
    }
}
