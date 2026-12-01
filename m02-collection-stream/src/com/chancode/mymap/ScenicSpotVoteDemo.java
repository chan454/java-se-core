package com.chancode.mymap;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * 景点投票统计示例（Map 的典型应用）。
 *
 * <p>场景：某班 80 名同学从 A、B、C、D 四个景点中各选一个，
 * 用 {@code Map<景点, 票数>} 累加统计，最后找出得票最高（最受欢迎）的景点。
 */
public class ScenicSpotVoteDemo {
    public static void main(String[] args) {

        // 候选景点数组，随机取下标模拟每位同学的投票
        String[] spots = {"A", "B", "C", "D"};

        // 键为景点名称，值为该景点累计票数
        HashMap<String, Integer> map = new HashMap<>();

        Random r = new Random();
        for (int i = 0; i < 80; i++) {
            int index = r.nextInt(spots.length);

            // 该景点已有票数则 +1，首次出现则记为 1
            if (map.containsKey(spots[index])) {
                int count = map.get(spots[index]);
                count++;
                map.put(spots[index], count);
            } else {
                map.put(spots[index], 1);
            }
        }

        Set<Map.Entry<String, Integer>> entries = map.entrySet();

        // 先求出最高票数；票数恒为正，初始 0 可作为安全下限
        int max = 0;
        for (Map.Entry<String, Integer> entry : entries) {
            if (entry.getValue() > max) {
                max = entry.getValue();
            }
        }

        // 只有先拿到最高票数，才能反向找出所有并列第一的景点
        System.out.println("各景点得票统计：" + map);
        System.out.println("最高票数：" + max);
        System.out.print("最受欢迎的景点：");
        for (Map.Entry<String, Integer> entry : entries) {
            if (entry.getValue() == max) {
                System.out.print(entry.getKey() + " ");
            }
        }
        System.out.println();
    }
}
