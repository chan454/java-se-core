package com.chancode.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

/**
 * 用「等概率抽下标」模拟「不等概率事件」。
 *
 * <p>随机数只能均匀取值，想让某事件按指定概率发生，就按该比例把标记铺进样本池，
 * 再均匀抽取即可：本例 7 个 1、3 个 0，命中 1 的概率即为 70%。
 */
public class ProbabilityDrawDemo {

    /** 男生组的权重标记，其在样本池中的出现次数决定概率大小 */
    private static final int BOY_FLAG = 1;

    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        // 样本池：10 个元素按 7:3 铺放，均匀抽取即转化为 70% / 30% 的结果
        ArrayList<Integer> pool = new ArrayList<>();
        Collections.addAll(pool, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0);

        // 接收为 int 而非 Integer：比较时不依赖自动拆箱，也就没有 null 引发 NPE 的隐患
        int flag = pool.get(RANDOM.nextInt(pool.size()));

        ArrayList<String> boyList = new ArrayList<>();
        ArrayList<String> girlList = new ArrayList<>();
        Collections.addAll(boyList, "Leo", "Eric", "Alfred");
        Collections.addAll(girlList, "Alice", "Melody");

        // 命中概率组后，再在组内均匀抽取具体人选
        if (flag == BOY_FLAG) {
            System.out.println("抽中男生组（70%）：" + boyList.get(RANDOM.nextInt(boyList.size())));
        } else {
            System.out.println("抽中女生组（30%）：" + girlList.get(RANDOM.nextInt(girlList.size())));
        }
    }
}
