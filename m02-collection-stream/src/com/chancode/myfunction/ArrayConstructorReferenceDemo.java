package com.chancode.myfunction;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 数组构造方法引用演练：利用 {@code 类型[]::new} 将流收集为指定类型的对象数组。
 *
 * <p>无参 {@code Stream#toArray()} 只能返回 {@code Object[]}；传入数组构造引用
 * {@code Student[]::new}（对应 {@code IntFunction<Student[]>}，接收长度参数并创建数组）
 * 可直接得到强类型的 {@code Student[]}。
 */
public class ArrayConstructorReferenceDemo {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Collections.addAll(list, "zhangsan,24", "lisi,18", "wangwu,26");

        // 组合使用「构造方法引用」与「数组构造方法引用」
        Student[] arr = list.stream()
                .map(Student::new)
                .toArray(Student[]::new);

        System.out.println(Arrays.toString(arr));
    }
}
