package com.chancode.mymap;

import java.util.HashMap;
import java.util.Map;

/**
 * Map 遍历示例。
 *
 * <p>演示 {@link HashMap} 的两种主流遍历方式：
 * 通过 {@code entrySet()} 手动迭代，以及 JDK 8 起支持的 {@code forEach} + Lambda。
 */
public class MapTraversalDemo {
    public static void main(String[] args) {

        // 键、值均为 String，使用菱形语法让编译器推断泛型
        Map<String, String> map = new HashMap<>();

        map.put("a", "b");
        map.put("c", "d");
        map.put("e", "f");

        // 方式一：遍历键值对集合 entrySet，逐个取出 Entry
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        System.out.println("------------");

        // 方式二：forEach + BiConsumer，写法更简洁
        map.forEach((key, value) -> System.out.println(key + " : " + value));

    }
}
