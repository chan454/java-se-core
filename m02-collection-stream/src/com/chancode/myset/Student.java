package com.chancode.myset;

/**
 * 演示自然排序的简单 JavaBean：重写 compareTo，规定按年龄升序。
 */
public class Student implements Comparable<Student> {
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name, int age) {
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
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    /**
     * 自然排序规则：按年龄升序。
     * 注：此处用减法简洁，但极端数据下 int 相减可能溢出，生产代码建议用 Integer.compare(this.age, o.age)。
     */
    @Override
    public int compareTo(Student o) {
        return this.age - o.age;
    }
}
