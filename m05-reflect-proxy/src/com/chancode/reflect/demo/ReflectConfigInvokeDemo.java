package com.chancode.reflect.demo;

import java.io.BufferedReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

/**
 * 反射实战演示：基于配置文件动态创建对象并调用方法。
 * 通过修改外部 properties 文件即可切换目标类与方法，无需改动和重新编译 Java 代码。
 */
public class ReflectConfigInvokeDemo {

    private static final Path CONFIG_PATH = Paths.get("m05-reflect-proxy/reflect-config.properties");

    public static void main(String[] args) throws IOException, ReflectiveOperationException {
        // 1. 使用 UTF-8 字符流加载配置文件，避免含中文注释或键值时乱码
        Properties prop = new Properties();
        try (BufferedReader reader = Files.newBufferedReader(CONFIG_PATH, StandardCharsets.UTF_8)) {
            prop.load(reader);
        }

        // 2. 通过 getProperty 读取配置项，避免直接调用继承自 Hashtable 的 get() 带来的强制类型转换
        String className = prop.getProperty("classname");
        String methodName = prop.getProperty("methodname");
        if (className == null || methodName == null) {
            throw new IllegalStateException("配置文件缺少必要的 classname 或 methodname 配置项");
        }

        // 3. 加载目标类并获取无参构造器创建实例
        Class<?> clazz = Class.forName(className.trim());
        Constructor<?> constructor = clazz.getDeclaredConstructor();
        constructor.setAccessible(true);
        Object instance = constructor.newInstance();

        // 4. 获取目标无参方法并反射调用
        Method method = clazz.getDeclaredMethod(methodName.trim());
        method.setAccessible(true);
        method.invoke(instance);
    }
}
