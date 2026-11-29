package com.chancode.mygenerics;

import java.util.Arrays;

/** 泛型类练习：元素类型 E 延迟到使用处再指定 */
public class MyArrayList<E> {

    // 底层用 Object[] 存储（泛型擦除后统一按 Object 处理）
    // 练习用简化版：定长 10，不做扩容，超出会抛越界异常
    private final Object[] obj = new Object[10];
    private int size; // 实际元素个数

    public boolean add(E e) {
        obj[size] = e;
        size++;
        return true;
    }

    @SuppressWarnings("unchecked") // 强转回 E：编译期类型安全由泛型保证
    public E get(int index) {
        return (E) obj[index];
    }

    @Override
    public String toString() {
        // 只打印有效区间 [0, size)，避免把末尾的空槽位 null 也输出
        return Arrays.toString(Arrays.copyOf(obj, size));
    }
}
