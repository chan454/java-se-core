package com.chancode.myset;

import java.util.TreeSet;

/**
 * 多条件排序练习：ScoreStudent 重写 compareTo，按"总分 → 语文 → 数学 → 年龄 → 姓名"逐级比较。
 */
public class ScoreStudentSortDemo {
    public static void main(String[] args) {

        TreeSet<ScoreStudent> ts = new TreeSet<>();

        ScoreStudent s1 = new ScoreStudent("zhangsan", 23, 90, 95, 50);  // 总分 235
        ScoreStudent s2 = new ScoreStudent("lisi", 24, 78, 60, 90);      // 总分 228
        ScoreStudent s3 = new ScoreStudent("wangwu", 25, 100, 68, 79);   // 总分 247

        // 乱序添加，期望按总分升序输出：lisi(228) → zhangsan(235) → wangwu(247)
        ts.add(s2);
        ts.add(s1);
        ts.add(s3);

        for (ScoreStudent s : ts) {
            System.out.println(s);
        }
    }
}
