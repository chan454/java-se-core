package com.chancode.mystream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Stream 流过滤与收集演练：筛选集合中的偶数并收集为新 {@link List}。
 *
 * <p>核心流程为「数据源 → 中间操作 {@code filter} → 终结操作 {@code collect}」：
 * 流操作不会修改原集合 {@code list}，而是按条件产出新的结果集合。
 *
 * <p>注：{@link Collectors#toList()} 返回的列表通常可变（JDK 实现为 {@link ArrayList}），
 * 若仅需只读结果，Java 16+ 也可直接使用 {@code .toList()} 返回不可变列表。
 */
public class StreamFilterCollectDemo {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        Collections.addAll(list, 1, 2, 3, 4, 5);

        // filter 为延迟执行的中间操作，直到遇到终结操作 collect 才会触发遍历与过滤
        List<Integer> evenNumbers = list.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println(evenNumbers);
    }
}
