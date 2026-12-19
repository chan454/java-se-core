package com.chancode.reflect.demo;

import java.io.BufferedWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * 反射实战演示：通用对象字段持久化。
 * 通过反射获取任意对象的所有成员变量（含私有字段），以 key=value 格式写入本地文本文件。
 */
public class ObjectFieldSaverDemo {

    private static final Path OUTPUT_PATH = Paths.get("m05-reflect-proxy/object-fields.txt");

    public static void main(String[] args) throws IOException, IllegalAccessException {
        Student student = new Student("zhangsan", 18, "男", 183.0);
        saveObject(student, OUTPUT_PATH);
        System.out.println("对象字段已写入: " + OUTPUT_PATH);
    }

    /**
     * 将任意对象的全部声明字段及其当前值写入指定文本文件。
     *
     * @param obj        待持久化的目标对象（不可为 null）
     * @param outputPath 输出文件路径
     * @throws IllegalAccessException 反射访问字段失败时抛出
     * @throws IOException            文件写入失败时抛出
     */
    private static void saveObject(Object obj, Path outputPath) throws IllegalAccessException, IOException {
        if (obj == null) {
            throw new IllegalArgumentException("目标对象不能为 null");
        }

        // 使用通配符 Class<?> 保留泛型类型检查，避免退化为原始类型 Class
        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();

        // 写纯文本优先使用 UTF-8 字符缓冲流，借助 try-with-resources 自动刷新并关闭资源
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath, StandardCharsets.UTF_8)) {
            for (Field field : fields) {
                // 临时取消私有字段的访问权限检查
                field.setAccessible(true);
                String fieldName = field.getName();
                Object fieldValue = field.get(obj);

                writer.write(fieldName + "=" + fieldValue);
                writer.newLine();
            }
        }
    }
}
