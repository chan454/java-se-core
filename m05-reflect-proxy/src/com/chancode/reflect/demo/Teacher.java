package com.chancode.reflect.demo;

/**
 * 教师实体类，用于演示反射读取字段及基于配置文件的动态方法调用。
 */
public class Teacher {

    private String name;
    private double salary;

    public Teacher() {
    }

    public Teacher(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    /**
     * 模拟授课行为，供反射动态调用演示使用。
     */
    public void teach() {
        System.out.println("老师正在授课...");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
