package com.chancode.myio.objectstream;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 对象序列化流 {@link ObjectOutputStream} 演练：将多个 {@link Student} 装入集合一次性序列化落盘。
 *
 * <p>将多个对象统一放入 {@link ArrayList}（已实现 {@link java.io.Serializable}）后整体写出，
 * 可避免反序列化时因未知对象个数而反复捕获 {@link java.io.EOFException}。
 */
public class ObjectSerializeDemo {

    public static void main(String[] args) {
        System.out.println("ObjectSerializeDemo：仅作对象序列化演练，默认不向磁盘写出文件。");
        System.out.println("如需运行，请传入临时输出路径调用 serializeSampleStudents(String)。");
    }

    /**
     * 构造示例学生集合并将其序列化写入目标文件。
     *
     * @param targetPath 序列化输出文件路径
     * @throws IOException 写出失败时抛出
     */
    public static void serializeSampleStudents(String targetPath) throws IOException {
        List<Student> students = new ArrayList<>();
        Collections.addAll(
                students,
                new Student("zhangsan", 23, "Shenzhen"),
                new Student("lisi", 24, "Beijing"),
                new Student("wangwu", 25, "Shanghai")
        );

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(targetPath))) {
            oos.writeObject(students);
        }
    }
}
