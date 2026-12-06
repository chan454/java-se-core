package com.chancode.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 * Collections 工具类常用方法演示：批量添加、随机抽取、整体打乱。
 *
 * <p>注意区分 {@link Collections}（工具类，全是静态方法）与 {@code Collection}（集合根接口）。
 */
public class CollectionsDemo {

    /** 随机数对象复用即可，无需每次抽取都新建 */
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        // 补上泛型：裸类型 ArrayList 会触发 unchecked 警告，且取出时还得手动强转
        ArrayList<String> list = new ArrayList<>();

        // addAll：一次性批量装入元素，等价于连续调用多次 add
        Collections.addAll(list, "a", "b", "c", "d", "e", "f");

        // 方式一：按下标随机抽取。nextInt(bound) 取值区间是 [0, bound)，天然不会越界
        int index = RANDOM.nextInt(list.size());
        System.out.println("随机抽中的元素：" + list.get(index));

        // 方式二：先打乱再取首位，同样是一次随机抽取，代价是改变了原集合的顺序
        Collections.shuffle(list);
        System.out.println("打乱后的首位元素：" + list.get(0));
    }
}
