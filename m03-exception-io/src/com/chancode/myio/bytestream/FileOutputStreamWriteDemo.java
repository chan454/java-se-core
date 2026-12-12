package com.chancode.myio.bytestream;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * 字节输出流 {@link FileOutputStream} 写出与换行演练。
 *
 * <p>工程要点：
 * <ul>
 *   <li>使用 {@code try-with-resources} 自动关闭流，避免写出途中抛异常导致文件句柄泄漏；</li>
 *   <li>换行符使用 {@link System#lineSeparator()} 替代硬编码的 {@code "\r"}，保证跨平台兼容
 *       （Windows 为 {@code "\r\n"}，macOS/Linux 为 {@code "\n"}）；</li>
 *   <li>显式指定 {@link StandardCharsets#UTF_8}，避免依赖操作系统默认编码。</li>
 * </ul>
 */
public class FileOutputStreamWriteDemo {

    public static void main(String[] args) {
        System.out.println("FileOutputStreamWriteDemo：仅作 API 练习演示，默认不向磁盘写入文件。");
        System.out.println("如需运行，请传入安全临时路径调用 writeSampleText(String)。");
    }

    /**
     * 向目标文件写入两行示例文本（默认覆盖写入；如需续写可将构造第二参数设为 {@code true}）。
     *
     * @param targetPath 目标文件路径
     * @throws IOException 写入失败时抛出
     */
    public static void writeSampleText(String targetPath) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(targetPath)) {
            fos.write("helloJava".getBytes(StandardCharsets.UTF_8));
            fos.write(System.lineSeparator().getBytes(StandardCharsets.UTF_8));
            fos.write("good".getBytes(StandardCharsets.UTF_8));
        }
    }
}
