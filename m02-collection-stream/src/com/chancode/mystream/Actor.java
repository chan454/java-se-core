package com.chancode.mystream;

/**
 * 演员实体类（JavaBean），用于 Stream 流对象封装演练。
 *
 * <p>保留无参构造以遵循标准 JavaBean 规范，并按「字段 → 构造方法 → Getter/Setter → toString」
 * 的常规顺序组织成员，提升可读性。
 */
public class Actor {
    private String name;
    private int age;

    public Actor() {
    }

    public Actor(String name, int age) {
        this.name = name;
        this.age = age;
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

    @Override
    public String toString() {
        return "Actor{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
