package com.chancode.mystream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Stream 流收集为 {@link Map} 演练：按年龄过滤人员记录并提取「姓名 → 年龄」映射。
 *
 * <p>先通过 {@code map(s -> s.split(","))} 统一完成切分，避免在 {@code filter}、
 * {@code keyMapper} 与 {@code valueMapper} 中对同一条记录重复调用 {@link String#split(String)}。
 *
 * <p>注意：双参数 {@link Collectors#toMap} 要求键必须唯一，若数据中出现重名会抛出
 * {@link IllegalStateException}；生产环境存在重键风险时应使用三参数重载显式指定合并策略。
 */
public class StreamToMapDemo {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        Collections.addAll(list, "zhangsan,24", "lisi,25", "wangwu,18");

        Map<String, Integer> adultMap = list.stream()
                // 每条记录仅切分一次，减少正则分割的重复开销
                .map(s -> s.split(","))
                .filter(parts -> Integer.parseInt(parts[1]) >= 24)
                .collect(Collectors.toMap(
                        parts -> parts[0],
                        parts -> Integer.parseInt(parts[1])
                ));

        System.out.println(adultMap);
    }
}
