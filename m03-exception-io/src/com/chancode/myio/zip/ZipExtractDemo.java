package com.chancode.myio.zip;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * 解压流 {@link ZipInputStream} 演练：将 ZIP 压缩包安全解压到目标目录。
 *
 * <p>核心原理与安全要点：
 * <ul>
 *   <li>ZIP 内部条目（{@link ZipEntry}）是拍平的相对路径清单，单层 {@code while} 即可遍历完毕，无需递归；</li>
 *   <li>{@link ZipInputStream#closeEntry()} 用于结束当前子条目的读取，准备读取下一条目；
 *       整个 ZIP 流由外层 {@code try-with-resources} 自动关闭；</li>
 *   <li>解压前校验目标路径必须落在目标根目录内，防止恶意压缩包含 {@code "../"} 触发 Zip Slip 路径穿越；</li>
 *   <li>部分压缩包不单独存储目录条目，写文件前需确保父目录 {@code mkdirs()} 存在。</li>
 * </ul>
 */
public class ZipExtractDemo {

    private static final int BUFFER_SIZE = 8 * 1024;

    public static void main(String[] args) {
        System.out.println("ZipExtractDemo：仅作 ZIP 解压演练，默认不读取或解压任何本地文件。");
        System.out.println("如需运行，请在隔离临时目录上调用 unzip(File, File)。");
    }

    /**
     * 将源 ZIP 文件安全解压至指定目标目录。
     *
     * @param zipFile 源压缩包文件
     * @param destDir 解压目标目录
     * @throws IOException 读取、解压失败或检测到非法路径穿越条目时抛出
     */
    public static void unzip(File zipFile, File destDir) throws IOException {
        if (zipFile == null || !zipFile.isFile() || destDir == null) {
            throw new IllegalArgumentException("源 ZIP 文件必须存在且为文件，目标目录不能为空");
        }
        if (!destDir.exists() && !destDir.mkdirs()) {
            throw new IOException("无法创建解压目标目录：" + destDir.getAbsolutePath());
        }

        String destCanonical = destDir.getCanonicalPath();
        byte[] buffer = new byte[BUFFER_SIZE];

        try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                File outFile = new File(destDir, entry.getName());

                // Zip Slip 防护：确保解压落盘路径位于目标目录内部
                String outCanonical = outFile.getCanonicalPath();
                if (!outCanonical.equals(destCanonical)
                        && !outCanonical.startsWith(destCanonical + File.separator)) {
                    throw new IOException("检测到非法 ZIP 条目路径（路径穿越）：" + entry.getName());
                }

                if (entry.isDirectory()) {
                    if (!outFile.exists() && !outFile.mkdirs()) {
                        throw new IOException("无法创建目录：" + outFile.getAbsolutePath());
                    }
                } else {
                    // 兜底创建父目录，兼容不含独立目录条目的压缩包
                    File parent = outFile.getParentFile();
                    if (parent != null && !parent.exists() && !parent.mkdirs()) {
                        throw new IOException("无法创建父目录：" + parent.getAbsolutePath());
                    }
                    try (FileOutputStream fos = new FileOutputStream(outFile)) {
                        int len;
                        while ((len = zis.read(buffer)) != -1) {
                            fos.write(buffer, 0, len);
                        }
                    }
                }
                // 合上当前子条目，准备 getNextEntry() 读取下一项
                zis.closeEntry();
            }
        }
    }
}
