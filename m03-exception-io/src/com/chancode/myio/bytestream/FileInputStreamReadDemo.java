package com.chancode.myio.bytestream;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * 字节输入流 {@link FileInputStream} 逐字节读取演练。
 *
 * <p>细节要点：
 * <ul>
 *   <li>{@link FileInputStream#read()} 返回 {@code 0~255} 的字节整数，读到文件末尾返回 {@code -1}；</li>
 *   <li>打印纯英文 ASCII 文本时需强转为 {@code (char) b}，直接打印 {@code b} 会输出整数编码；</li>
 *   <li>若文件含中文等多字节字符，逐字节强转 {@code char} 会拆断编码导致乱码，应改用字符流。</li>
 * </ul>
 */
public class FileInputStreamReadDemo {

    public static void main(String[] args) {
        System.out.println("FileInputStreamReadDemo：仅作 API 练习演示，默认不读取本地文件。");
        System.out.println("如需运行，请传入已存在的纯文本路径调用 readAsciiFile(String)。");
    }

    /**
     * 逐字节读取指定文件并以 ASCII 字符形式打印到控制台。
     *
     * @param sourcePath 源文件路径
     * @throws IOException 读取失败时抛出
     */
    public static void readAsciiFile(String sourcePath) throws IOException {
        try (FileInputStream fis = new FileInputStream(sourcePath)) {
            int b;
            while ((b = fis.read()) != -1) {
                System.out.print((char) b);
            }
        }
    }
}
