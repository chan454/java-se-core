package com.chancode.myexception;

/**
 * 人员实体类（JavaBean），在 Setter 中演示自定义运行时异常的参数校验。
 *
 * <p>由于 {@link NameFormatException} 与 {@link AgeOutOfBoundsException} 均继承自
 * {@link RuntimeException}，方法签名无需冗余声明 {@code throws RuntimeException}。
 */
public class Person {
    private static final int MIN_NAME_LENGTH = 3;
    private static final int MAX_NAME_LENGTH = 12;
    private static final int MIN_AGE = 18;
    private static final int MAX_AGE = 40;

    private String name;
    private int age;

    public Person() {
    }

    public Person(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    /**
     * 设置姓名并校验非空与长度范围（3~12 个字符）。
     *
     * @param name 待设置的姓名
     * @throws NameFormatException 当姓名为 {@code null} 或长度不在合法区间时抛出
     */
    public void setName(String name) {
        if (name == null) {
            throw new NameFormatException("姓名不能为空");
        }
        String trimmed = name.trim();
        int len = trimmed.length();
        if (len < MIN_NAME_LENGTH || len > MAX_NAME_LENGTH) {
            throw new NameFormatException("姓名 \"" + name + "\" 长度有误，需在 "
                    + MIN_NAME_LENGTH + "~" + MAX_NAME_LENGTH + " 个字符之间");
        }
        this.name = trimmed;
    }

    public int getAge() {
        return age;
    }

    /**
     * 设置年龄并校验合法范围（18~40 岁）。
     *
     * @param age 待设置的年龄
     * @throws AgeOutOfBoundsException 当年龄超出合法区间时抛出
     */
    public void setAge(int age) {
        if (age < MIN_AGE || age > MAX_AGE) {
            throw new AgeOutOfBoundsException("年龄 " + age + " 超出范围，需在 "
                    + MIN_AGE + "~" + MAX_AGE + " 之间");
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
