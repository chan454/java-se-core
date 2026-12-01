package com.chancode.mytreemap;

import java.util.Objects;

/**
 * 学生类：作为 TreeMap 的自定义键。
 * 自然排序规则：先按年龄升序，年龄相同再按姓名字典序升序。
 */
public class Student implements Comparable<Student> {

    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 只暴露 getter，不提供 setter：
    // 对象一旦作为 TreeMap 的键，再修改参与排序的字段会破坏已建立的树结构顺序
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    /**
     * 自然排序：先比年龄，相同再比姓名。
     * 用 Integer.compare 代替减法，避免极端取值下 int 溢出导致排序错乱。
     */
    @Override
    public int compareTo(Student o) {
        int result = Integer.compare(this.age, o.age);
        return result == 0 ? this.name.compareTo(o.name) : result;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
