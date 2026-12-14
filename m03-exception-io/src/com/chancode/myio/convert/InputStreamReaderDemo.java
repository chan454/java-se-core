package com.chancode.myio.convert;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * 转换流 {@link InputStreamReader} 演练：按指定字符集将字节输入流桥接为字符缓冲流逐行读取。
 *
 * <p>典型用途：
 * <ul>
 *   <li>当底层只有字节流（如网络 {@code Socket} 输入流或文件字节流），又想按行读取文本时，
 *       通过 {@code BufferedReader(new InputStreamReader(in, charset))} 完成桥接；</li>
 *   <li>显式传入 {@link Charset}（如 {@link StandardCharsets#UTF_8} 或 {@code Charset.forName("GBK")}）
 *       以正确解码非默认编码文件，避免中文乱码。</li>
 * </ul>
 */
public class InputStreamReaderDemo {

    public static void main(String[] args) {
        System.out.println("InputStreamReaderDemo：仅作转换流按编码读取演练，默认不读取本地文件。");
        System.out.println("如需运行，请传入文件路径与编码调用 readLinesWithCharset(String, Charset)。");
    }

    /**
     * 使用指定字符集逐行读取文件并打印到控制台。
     *
     * @param sourcePath 源文件路径
     * @param charset    文件字符编码（如 {@link StandardCharsets#UTF_8}）
     * @throws IOException 读取失败时抛出
     */
    public static void readLinesWithCharset(String sourcePath, Charset charset) throws IOException {
        // 包装链：FileInputStream(字节) → InputStreamReader(解码转字符) → BufferedReader(缓冲按行读)
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(sourcePath), charset))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
