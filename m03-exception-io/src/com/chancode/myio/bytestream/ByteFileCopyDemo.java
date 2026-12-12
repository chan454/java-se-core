package com.chancode.myio.bytestream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * 字节流单字节拷贝演练：演示「边读边写」的基本文件复制模型。
 *
 * <p>使用 {@code try-with-resources} 声明两个流时，JVM 会按「先开后关」顺序自动释放资源
 * （先关闭 {@code fos}，再关闭 {@code fis}）。
 *
 * <p>注：逐字节拷贝每次读写都触发系统调用，大文件场景性能较差，生产环境应配合字节数组缓冲区
 * （参见 {@link BufferedArrayFileCopyDemo}）。
 */
public class ByteFileCopyDemo {

    public static void main(String[] args) {
        System.out.println("ByteFileCopyDemo：仅作拷贝逻辑演示，默认不创建或覆盖任何文件。");
        System.out.println("如需运行，请传入安全临时路径调用 copyByteByByte(String, String)。");
    }

    /**
     * 逐字节将源文件复制到目标路径。
     *
     * @param sourcePath 源文件路径
     * @param targetPath 目标文件路径
     * @throws IOException 读写失败时抛出
     */
    public static void copyByteByByte(String sourcePath, String targetPath) throws IOException {
        try (FileInputStream fis = new FileInputStream(sourcePath);
             FileOutputStream fos = new FileOutputStream(targetPath)) {
            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }
        }
    }
}
