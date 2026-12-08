package com.chancode.mystream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Stream 流综合演练：分别过滤男/女演员列表、合并双流并封装为 {@link Actor} 对象集合。
 *
 * <p>演示多个常用中间操作的组合使用：
 * {@code filter}（条件筛选）、{@code limit}/{@code skip}（截断与跳过）、
 * {@link Stream#concat(Stream, Stream)}（合并同类型流）以及 {@code map}（字符串映射为实体对象）。
 */
public class StreamConcatActorDemo {

    public static void main(String[] args) {
        List<String> menList = new ArrayList<>();
        List<String> womenList = new ArrayList<>();

        Collections.addAll(menList, "Eric,30", "Alfred,24", "Leo,18");
        Collections.addAll(womenList, "Alice,25", "Emma,23", "Kitty,13");

        // 男演员：筛选姓名长度不超过 4 的记录，仅保留前 1 位
        Stream<String> menStream = menList.stream()
                .filter(s -> s.split(",")[0].length() <= 4)
                .limit(1);

        // 女演员：筛选姓名长度不少于 4 的记录，跳过第 1 位
        Stream<String> womenStream = womenList.stream()
                .filter(s -> s.split(",")[0].length() >= 4)
                .skip(1);

        // 合并两个流并将 "name,age" 映射为 Actor 实例（单次 split 避免重复分割）
        List<Actor> actors = Stream.concat(menStream, womenStream)
                .map(s -> {
                    String[] parts = s.split(",");
                    return new Actor(parts[0], Integer.parseInt(parts[1]));
                })
                .collect(Collectors.toList());

        System.out.println(actors);
    }
}
