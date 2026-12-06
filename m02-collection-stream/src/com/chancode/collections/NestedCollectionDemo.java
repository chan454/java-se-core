package com.chancode.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;

/**
 * 集合嵌套演示：Map 的值再挂一个 List，构成「一对多」结构。
 *
 * <p>常见场景如一个城市对应多个区、一个分组对应多个成员，
 * 即 {@code Map<String, List<String>>}。
 *
 * <p>本例刻意用 {@link LinkedHashMap} 而不是 HashMap：HashMap 的遍历顺序由哈希值决定、
 * 与插入顺序无关，演示时每次输出都可能不同；LinkedHashMap 按插入顺序遍历，结果稳定可对照。
 */
public class NestedCollectionDemo {

    public static void main(String[] args) {
        // 声明用接口 Map、实现用 LinkedHashMap：日后换实现不必改动下游代码
        Map<String, ArrayList<String>> regions = new LinkedHashMap<>();

        ArrayList<String> beijing = new ArrayList<>();
        Collections.addAll(beijing, "a", "b", "c");

        ArrayList<String> shanghai = new ArrayList<>();
        Collections.addAll(shanghai, "c", "d", "e");

        ArrayList<String> shenzhen = new ArrayList<>();
        Collections.addAll(shenzhen, "f", "g", "h");

        regions.put("Beijing", beijing);
        regions.put("Shanghai", shanghai);
        regions.put("Shenzhen", shenzhen);

        // 用 entrySet 一次遍历同时拿到键和值，比 keySet 再逐个 get 少一次哈希查找
        Set<Map.Entry<String, ArrayList<String>>> entries = regions.entrySet();

        for (Map.Entry<String, ArrayList<String>> entry : entries) {
            // StringJoiner 自动处理分隔符，省掉「最后一个元素不加逗号」的手写判断
            StringJoiner sj = new StringJoiner(", ");

            for (String region : entry.getValue()) {
                sj.add(region);
            }

            System.out.println(entry.getKey() + " = " + sj);
        }
    }
}
