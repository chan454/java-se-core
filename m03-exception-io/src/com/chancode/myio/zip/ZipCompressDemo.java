package com.chancode.myio.zip;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 压缩流 {@link ZipOutputStream} 演练：递归压缩整个目录并在同级目录生成同名 {@code .zip} 压缩包。
 *
 * <p>核心思路：
 * <ul>
 *   <li>在源目录的父路径下创建 {@code 源目录名 + ".zip"}，避免向文件夹本身写出字节；</li>
 *   <li>递归遍历子目录时，持续拼接压缩包内部相对路径 {@code entryPath}（如 {@code "photos/sub/a.txt"}），
 *       这样既能保留目录层级，又不会把本机绝对路径暴露进压缩包；</li>
 *   <li>写每个文件前先 {@link ZipOutputStream#putNextEntry(ZipEntry)} 贴上条目路径标签，
 *       写完后 {@link ZipOutputStream#closeEntry()} 封闭当前条目。</li>
 * </ul>
 */
public class ZipCompressDemo {

    private static final int BUFFER_SIZE = 8 * 1024;

    public static void main(String[] args) {
        System.out.println("ZipCompressDemo：仅作递归压缩演练，默认不在本地生成压缩包。");
        System.out.println("如需运行，请在隔离临时目录上调用 zipDirectory(File)。");
    }

    /**
     * 将指定目录压缩到其同级父目录下，输出文件名为 {@code 目录名 + ".zip"}。
     *
     * @param sourceDir 待压缩的源目录
     * @return 生成的压缩包文件对象
     * @throws IOException 压缩或写出失败时抛出
     */
    public static File zipDirectory(File sourceDir) throws IOException {
        if (sourceDir == null || !sourceDir.isDirectory()) {
            throw new IllegalArgumentException("源路径必须存在且为目录");
        }

        // 输出压缩包放在源目录同级位置（如 /tmp/photos → /tmp/photos.zip）
        File destZip = new File(sourceDir.getParentFile(), sourceDir.getName() + ".zip");
        byte[] buffer = new byte[BUFFER_SIZE];

        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(destZip))) {
            addDirToZip(sourceDir, zos, sourceDir.getName(), buffer);
        }
        return destZip;
    }

    /**
     * 递归将目录内容写入压缩流。
     *
     * @param currentDir 当前遍历的磁盘目录
     * @param zos        目标压缩输出流
     * @param entryPath  当前目录在压缩包内的相对路径前缀
     * @param buffer     复用的读写缓冲区
     * @throws IOException 读写失败时抛出
     */
    private static void addDirToZip(File currentDir, ZipOutputStream zos, String entryPath, byte[] buffer)
            throws IOException {
        File[] files = currentDir.listFiles();
        if (files == null) {
            return;
        }
        // 空目录显式写入以 "/" 结尾的目录条目，保留目录结构
        if (files.length == 0) {
            zos.putNextEntry(new ZipEntry(entryPath + "/"));
            zos.closeEntry();
            return;
        }

        for (File file : files) {
            String childEntryPath = entryPath + "/" + file.getName();
            if (file.isFile()) {
                zos.putNextEntry(new ZipEntry(childEntryPath));
                try (FileInputStream fis = new FileInputStream(file)) {
                    int len;
                    while ((len = fis.read(buffer)) != -1) {
                        zos.write(buffer, 0, len);
                    }
                }
                zos.closeEntry();
            } else if (file.isDirectory()) {
                addDirToZip(file, zos, childEntryPath, buffer);
            }
        }
    }
}
