package com.chancode.myfile;

import java.io.File;

/**
 * {@link File} 递归检索演练：在指定安全目录树中递归查找所有 {@code .txt} 文件。
 *
 * <p>安全与健壮性说明：
 * <ul>
 *   <li>不建议对 {@link File#listRoots()} 返回的全盘根目录盲目递归——系统盘文件数量庞大、
 *       耗时极长且包含大量受保护目录；</li>
 *   <li>递归进入子目录时，必须对 {@link File#listFiles()} 的返回值做 {@code null} 判空，
 *       避免遇到无权限目录时直接触发 {@link NullPointerException}。</li>
 * </ul>
 */
public class RecursiveTxtSearchDemo {

    public static void main(String[] args) {
        // 仅在当前模块目录内做只读演示，避免全盘扫描
        File targetDir = new File("m03-exception-io/src");
        System.out.println("开始递归检索目录：" + targetDir.getPath());
        findTxtFiles(targetDir);
        System.out.println("检索结束。");
    }

    /**
     * 递归遍历指定目录，打印所有以 {@code .txt} 结尾的文件路径。
     *
     * @param dir 起始目录
     */
    public static void findTxtFiles(File dir) {
        if (dir == null || !dir.isDirectory()) {
            return;
        }
        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (file.isFile()) {
                if (file.getName().endsWith(".txt")) {
                    System.out.println(file.getAbsolutePath());
                }
            } else if (file.isDirectory()) {
                findTxtFiles(file);
            }
        }
    }
}
