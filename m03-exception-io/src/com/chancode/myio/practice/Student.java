package com.chancode.myio.practice;

/**
 * 带权重随机点名器使用的学生实体类。
 *
 * <p>文本持久化格式约定为：{@code 姓名-性别-年龄-权重}，例如 {@code 张三-男-20-1.0}。
 */
public class Student {

    private String name;
    private String gender;
    private int age;
    private double weight;

    public Student() {
    }

    public Student(String name, String gender, int age, double weight) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return name + "-" + gender + "-" + age + "-" + weight;
    }
}
