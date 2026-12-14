package com.chancode.myio.objectstream;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.List;

/**
 * 对象反序列化流 {@link ObjectInputStream} 演练：从序列化文件中恢复 {@link Student} 集合。
 *
 * <p>打印还原后的每个对象时，可观察到被 {@code transient} 修饰的 {@code address} 字段为 {@code null}。
 *
 * <p>安全提示：Java 原生反序列化仅适合受信任的本地数据；生产环境处理不可信输入应使用 JSON/Protobuf 等格式，
 * 避免反序列化漏洞。
 */
public class ObjectDeserializeDemo {

    public static void main(String[] args) {
        System.out.println("ObjectDeserializeDemo：仅作对象反序列化演练，默认不读取本地文件。");
        System.out.println("如需运行，请先用 ObjectSerializeDemo 生成临时文件，再调用 deserializeStudents(String)。");
    }

    /**
     * 从指定序列化文件中读取学生列表并逐条打印。
     *
     * @param sourcePath 序列化文件路径
     * @throws IOException            读取失败时抛出
     * @throws ClassNotFoundException 反序列化目标类不在类路径中时抛出
     */
    @SuppressWarnings("unchecked")
    public static void deserializeStudents(String sourcePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(sourcePath))) {
            List<Student> students = (List<Student>) ois.readObject();
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
}
