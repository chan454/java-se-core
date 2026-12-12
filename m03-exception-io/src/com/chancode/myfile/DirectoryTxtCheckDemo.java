package com.chancode.myfile;

import java.io.File;

/**
 * {@link File} 单层目录检索演练：判断指定目录的直接子项中是否存在 {@code .txt} 文件。
 *
 * <p>关键防御点：{@link File#listFiles()} 在路径不存在、非目录或无读取权限时会返回 {@code null}，
 * 遍历前必须判空，否则直接增强 {@code for} 循环会抛出 {@link NullPointerException}。
 */
public class DirectoryTxtCheckDemo {

    public static void main(String[] args) {
        // 仅对当前模块源码目录做只读检查，不创建或修改任何本地文件
        File dir = new File("m03-exception-io/src");
        System.out.println("目录 " + dir.getPath() + " 下是否直接包含 .txt 文件：" + hasTxtFile(dir));
    }

    /**
     * 检查目标目录的第一层子项中是否存在后缀为 {@code .txt} 的普通文件（不递归子目录）。
     *
     * @param dir 待检查的目录
     * @return 若存在至少一个 {@code .txt} 文件返回 {@code true}，否则返回 {@code false}
     */
    public static boolean hasTxtFile(File dir) {
        if (dir == null || !dir.isDirectory()) {
            return false;
        }
        File[] files = dir.listFiles();
        // listFiles() 在无访问权限或 I/O 异常时可能返回 null
        if (files == null) {
            return false;
        }
        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".txt")) {
                return true;
            }
        }
        return false;
    }
}
