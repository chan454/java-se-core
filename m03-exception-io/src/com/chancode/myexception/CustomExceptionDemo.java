package com.chancode.myexception;

import java.util.Scanner;

/**
 * 自定义异常交互演练：循环读取用户录入的姓名与年龄，直到全部通过校验为止。
 *
 * <p>捕获策略要点：
 * <ul>
 *   <li>精准捕获 {@link NumberFormatException} 处理非数字输入，避免用过宽的父类误吞业务异常；</li>
 *   <li>使用 Java 7+ multi-catch 统一处理 {@link NameFormatException} 与
 *       {@link AgeOutOfBoundsException}，并通过 {@code System.out} 输出 {@code e.getMessage()}，
 *       避免 {@code printStackTrace()} 走 {@code System.err} 导致控制台提示乱序。</li>
 * </ul>
 */
public class CustomExceptionDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Person person = new Person();

        while (true) {
            try {
                System.out.println("请输入姓名（3~12 个字符）：");
                String name = sc.nextLine();
                person.setName(name);

                System.out.println("请输入年龄（18~40）：");
                String ageInput = sc.nextLine().trim();
                int age = Integer.parseInt(ageInput);
                person.setAge(age);

                break;
            } catch (NumberFormatException e) {
                System.out.println("年龄格式有误，请输入有效的整数，请重新录入。");
            } catch (NameFormatException | AgeOutOfBoundsException e) {
                System.out.println(e.getMessage() + "，请重新录入。");
            }
        }

        System.out.println("录入成功：" + person);
    }
}
