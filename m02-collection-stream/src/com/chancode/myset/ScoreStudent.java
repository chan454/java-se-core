package com.chancode.myset;

/**
 * 多科成绩 JavaBean：重写 compareTo，按"总分 → 语文 → 数学 → 年龄 → 姓名"逐级比较。
 */
public class ScoreStudent implements Comparable<ScoreStudent> {
    private String name;
    private int age;
    private int chinese;
    private int math;
    private int english;

    public ScoreStudent() {
    }

    public ScoreStudent(String name, int age, int chinese, int math, int english) {
        this.name = name;
        this.age = age;
        this.chinese = chinese;
        this.math = math;
        this.english = english;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getChinese() {
        return chinese;
    }

    public void setChinese(int chinese) {
        this.chinese = chinese;
    }

    public int getMath() {
        return math;
    }

    public void setMath(int math) {
        this.math = math;
    }

    public int getEnglish() {
        return english;
    }

    public void setEnglish(int english) {
        this.english = english;
    }

    @Override
    public String toString() {
        return "ScoreStudent{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", chinese=" + chinese +
                ", math=" + math +
                ", english=" + english +
                '}';
    }

    /**
     * 多级比较：先比总分，再依次比语文、数学、年龄，最后用姓名兜底。
     * 修复要点：第一级必须用"两人总分之差"；旧代码只算了 this 的总分（没和 o 比较），
     * 导致返回的比较结果始终只反映自己，排序与去重全部失效。
     */
    @Override
    public int compareTo(ScoreStudent o) {
        // 第一级：两人总分升序（各自三科之和再相减）
        int i = (this.chinese + this.math + this.english)
                - (o.chinese + o.math + o.english);
        // 后续各级仅在上一级相等时才生效；用姓名兜底，确保真正相同的元素才会被 TreeSet 去重
        i = i == 0 ? this.chinese - o.chinese : i;
        i = i == 0 ? this.math - o.math : i;
        i = i == 0 ? this.age - o.age : i;
        i = i == 0 ? this.name.compareTo(o.name) : i;
        return i;
    }
}
