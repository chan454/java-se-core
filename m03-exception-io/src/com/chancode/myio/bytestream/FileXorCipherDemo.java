package com.chancode.myio.bytestream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * 字节流简单异或（XOR）加解密演练。
 *
 * <p>核心原理：异或运算满足自反律 {@code (b ^ key) ^ key == b}，因此对同一文件使用相同
 * {@code key} 执行一次为加密、再执行一次即可无损还原。
 *
 * <p>注意：单字节异或仅用于演示字节流位运算原理，不具备现代密码学安全性，生产环境应使用 AES 等标准算法。
 */
public class FileXorCipherDemo {

    public static void main(String[] args) {
        System.out.println("FileXorCipherDemo：仅作字节流异或加解密原理演示，默认不操作磁盘文件。");
        System.out.println("如需运行，请传入临时路径与密钥调用 transform(String, String, int)。");
    }

    /**
     * 对源文件逐字节执行异或变换并写出到目标文件（加密与解密复用同一方法）。
     *
     * @param sourcePath 源文件路径
     * @param targetPath 目标文件路径
     * @param key        单字节异或密钥（建议取值 {@code 1~255}）
     * @throws IOException 读写失败时抛出
     */
    public static void transform(String sourcePath, String targetPath, int key) throws IOException {
        try (FileInputStream fis = new FileInputStream(sourcePath);
             FileOutputStream fos = new FileOutputStream(targetPath)) {
            int b;
            while ((b = fis.read()) != -1) {
                // 对同一字节连续异或两次相同 key 即可还原原值
                fos.write(b ^ key);
            }
        }
    }
}
