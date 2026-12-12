package com.chancode.myio.bytestream;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * 字节流递归拷贝目录演练：将源目录（含全部子目录与任意类型文件）完整复制到目标目录。
 *
 * <p>因为目录中可能包含图片、音视频等二进制文件，所以必须使用字节流（{@link FileInputStream}/
 * {@link FileOutputStream}）而非字符流。
 *
 * <p>安全防护：递归前校验目标目录不能位于源目录内部，避免「把父目录拷进自己」引发无限递归。
 */
public class DirectoryCopyDemo {

    private static final int BUFFER_SIZE = 8 * 1024;

    public static void main(String[] args) {
        System.out.println("DirectoryCopyDemo：仅作递归拷贝练习演示，默认不创建或复制任何目录。");
        System.out.println("如需运行，请在隔离临时路径上调用 copyDir(File, File)。");
    }

    /**
     * 递归拷贝整个目录。
     *
     * @param sourceDir 源目录
     * @param targetDir 目标目录（不存在时自动创建）
     * @throws IOException              读写失败时抛出
     * @throws IllegalArgumentException 当源目录非法或目标目录位于源目录内部时抛出
     */
    public static void copyDir(File sourceDir, File targetDir) throws IOException {
        if (sourceDir == null || !sourceDir.isDirectory() || targetDir == null) {
            throw new IllegalArgumentException("源目录必须存在且为文件夹，目标目录不能为空");
        }

        // 防止 targetDir 是 sourceDir 本身或其子目录导致无限递归拷贝
        String srcCanonical = sourceDir.getCanonicalPath();
        String dstCanonical = targetDir.getCanonicalPath();
        if (dstCanonical.equals(srcCanonical) || dstCanonical.startsWith(srcCanonical + File.separator)) {
            throw new IllegalArgumentException("目标目录不能是源目录本身或其子目录");
        }

        if (!targetDir.exists() && !targetDir.mkdirs()) {
            throw new IOException("无法创建目标目录：" + targetDir.getAbsolutePath());
        }

        File[] files = sourceDir.listFiles();
        if (files == null) {
            return;
        }

        for (File file : files) {
            File dest = new File(targetDir, file.getName());
            if (file.isFile()) {
                copySingleFile(file, dest);
            } else if (file.isDirectory()) {
                copyDir(file, dest);
            }
        }
    }

    private static void copySingleFile(File src, File dest) throws IOException {
        try (FileInputStream fis = new FileInputStream(src);
             FileOutputStream fos = new FileOutputStream(dest)) {
            byte[] buffer = new byte[BUFFER_SIZE];
            int len;
            while ((len = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, len);
            }
        }
    }
}
