package com.chancode.mygenerics;

import java.util.List;

/** 工具类练习：泛型方法（<E> 写在返回值前面） */
public class ListUtil {

    private ListUtil() { // 工具类不需要实例，私有构造拦截 new
    }

    /** 批量添加元素；参数用接口 List 而非实现类 ArrayList，面向接口编程 */
    @SafeVarargs // 泛型可变参数会产生堆污染警告，方法只读不存，标记安全
    public static <E> void addAll(List<E> list, E... elements) {
        for (E element : elements) {
            list.add(element);
        }
    }
}
