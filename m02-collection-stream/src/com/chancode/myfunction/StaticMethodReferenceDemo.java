package com.chancode.myfunction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 静态方法引用演练：利用 {@code 类名::静态方法名} 将数字字符串流转换为 {@link Integer}。
 *
 * <p>从增强 {@code for} 循环 → 匿名 {@link java.util.function.Function} → Lambda 表达式 → 方法引用，
 * 方法引用本质上是 Lambda 的语法糖；前提是目标方法的形参列表、返回值类型与函数式接口的抽象方法完全兼容
 * （此处 {@link Integer#parseInt(String)} 匹配 {@code Function<String, Integer>}，自动装箱为 {@link Integer}）。
 */
public class StaticMethodReferenceDemo {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Collections.addAll(list, "1", "2", "3", "4", "5");

        // Integer::parseInt 为静态方法引用；System.out::println 为特定对象的实例方法引用
        list.stream()
                .map(Integer::parseInt)
                .forEach(System.out::println);
    }
}
