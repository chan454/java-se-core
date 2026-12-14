package com.chancode.myio.objectstream;

import java.io.Serial;
import java.io.Serializable;

/**
 * 可序列化学生实体类（JavaBean），用于对象流序列化与反序列化演练。
 *
 * <p>序列化核心要素：
 * <ul>
 *   <li>实现标记接口 {@link Serializable}，声明该类实例允许被对象流持久化；</li>
 *   <li>显式固定 {@code serialVersionUID}，防止后续增删非关键字段导致旧序列化数据反序列化时抛出
 *       {@link java.io.InvalidClassException}；</li>
 *   <li>{@code address} 使用 {@code transient} 修饰，序列化时会被忽略，反序列化恢复为默认值 {@code null}。</li>
 * </ul>
 */
public class Student implements Serializable {

    @Serial
    private static final long serialVersionUID = 2246353445736461460L;

    private String name;
    private int age;

    /** 瞬态字段：不参与序列化，反序列化后值为 {@code null}。 */
    private transient String address;

    public Student() {
    }

    public Student(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", address='" + address + '\'' +
                '}';
    }
}
