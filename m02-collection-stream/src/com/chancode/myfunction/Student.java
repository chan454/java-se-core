package com.chancode.myfunction;

/**
 * 学生实体类（JavaBean），用于构造方法引用与成员方法引用演练。
 *
 * <p>除标准无参及全参构造外，额外提供 {@link #Student(String)} 单参构造方法解析
 * {@code "name,age"} 格式字符串，使 {@code Student::new} 能直接匹配
 * {@code Function<String, Student>}。
 */
public class Student {
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * 通过 {@code "姓名,年龄"} 格式字符串构造对象，配合 {@code Student::new} 使用。
     *
     * @param str 逗号分隔的学生信息（如 {@code "zhangsan,24"}）
     * @throws IllegalArgumentException 当字符串为 {@code null} 或格式不包含两段数据时抛出
     */
    public Student(String str) {
        if (str == null) {
            throw new IllegalArgumentException("学生信息不能为空");
        }
        String[] split = str.split(",");
        if (split.length != 2) {
            throw new IllegalArgumentException("学生信息格式有误，应为 \"name,age\"：" + str);
        }
        this.name = split[0].trim();
        this.age = Integer.parseInt(split[1].trim());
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
}
