package com.chancode.myio.bytestream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * 字节数组缓冲拷贝演练：通过 {@code byte[]} 批量读写大幅减少 I/O 次数。
 *
 * <p>关键易错点：写出时必须调用 {@code fos.write(buffer, 0, len)} 而非 {@code fos.write(buffer)}——
 * 最后一次读取往往填不满整个数组，直接写出整块数组会把上一次残留的尾部脏字节一并写入目标文件。
 */
public class BufferedArrayFileCopyDemo {

    /** 常用 8 KB 缓冲区大小（也可按场景调整，避免盲目分配过大数组占用堆内存）。 */
    private static final int BUFFER_SIZE = 8 * 1024;

    public static void main(String[] args) {
        System.out.println("BufferedArrayFileCopyDemo：仅作缓冲拷贝演示，默认不操作磁盘文件。");
        System.out.println("如需运行，请传入安全临时路径调用 copyWithBuffer(String, String)。");
    }

    /**
     * 使用字节数组缓冲区复制文件。
     *
     * @param sourcePath 源文件路径
     * @param targetPath 目标文件路径
     * @throws IOException 读写失败时抛出
     */
    public static void copyWithBuffer(String sourcePath, String targetPath) throws IOException {
        try (FileInputStream fis = new FileInputStream(sourcePath);
             FileOutputStream fos = new FileOutputStream(targetPath)) {
            byte[] buffer = new byte[BUFFER_SIZE];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                // 只写出本次实际读到的 len 个有效字节，避免写入上轮残留数据
                fos.write(buffer, 0, len);
            }
        }
    }
}
