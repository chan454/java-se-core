package com.chancode.myfile;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * {@link File} 递归统计演练：利用 {@link Map} 统计指定目录树下各类文件后缀的出现次数。
 *
 * <p>核心改进点：
 * <ul>
 *   <li>用 {@code lastIndexOf('.')} 提取后缀并要求 {@code dotIndex > 0 && dotIndex < name.length() - 1}，
 *       避免用 {@code split("\\.")} 把 {@code .gitignore}、{@code .DS_Store} 等隐藏文件误判为后缀名；</li>
 *   <li>对 {@link File#listFiles()} 判空，并用 {@link Map#merge} 简化计数累加与子目录结果合并。</li>
 * </ul>
 */
public class FileExtensionStatsDemo {

    public static void main(String[] args) {
        // 仅对当前模块源码目录做只读统计，不产生任何文件副作用
        File targetDir = new File("m03-exception-io/src");
        Map<String, Integer> stats = countByExtension(targetDir);
        System.out.println("目录 " + targetDir.getPath() + " 文件后缀统计：" + stats);
    }

    /**
     * 递归统计目录及所有子目录中各文件扩展名的数量。
     *
     * @param dir 待统计的根目录
     * @return 键为扩展名（不含点号）、值为对应文件数的映射表
     */
    public static Map<String, Integer> countByExtension(File dir) {
        Map<String, Integer> counts = new HashMap<>();
        if (dir == null || !dir.isDirectory()) {
            return counts;
        }
        File[] files = dir.listFiles();
        if (files == null) {
            return counts;
        }

        for (File file : files) {
            if (file.isFile()) {
                String name = file.getName();
                int dotIndex = name.lastIndexOf('.');
                // 排除无后缀文件、以点开头的隐藏文件（如 .DS_Store）以及末尾带点的异常文件名
                if (dotIndex > 0 && dotIndex < name.length() - 1) {
                    String ext = name.substring(dotIndex + 1);
                    counts.merge(ext, 1, Integer::sum);
                }
            } else if (file.isDirectory()) {
                Map<String, Integer> subCounts = countByExtension(file);
                subCounts.forEach((ext, count) -> counts.merge(ext, count, Integer::sum));
            }
        }
        return counts;
    }
}
