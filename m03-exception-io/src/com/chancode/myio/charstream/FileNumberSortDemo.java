package com.chancode.myio.charstream;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringJoiner;

/**
 * 字符流文件排序演练（常规集合版）：读取 {@code "2-1-4-6-7-9"} 格式文本，排序后写回文件。
 *
 * <p>实现步骤：
 * <ol>
 *   <li>用 {@link FileReader} 读取全部文本并 {@code trim()} 去掉首尾换行符，避免末尾换行导致
 *       {@link Integer#parseInt(String)} 抛出 {@link NumberFormatException}；</li>
 *   <li>按 {@code "-"} 拆分并解析为 {@link Integer} 列表，调用 {@link Collections#sort(List)} 排序；</li>
 *   <li>用 {@link StringJoiner} 拼接为 {@code "-"} 分隔字符串，由 {@link FileWriter} 写出。</li>
 * </ol>
 */
public class FileNumberSortDemo {

    public static void main(String[] args) {
        System.out.println("FileNumberSortDemo：仅作字符流读取与排序演示，默认不修改本地文件。");
        System.out.println("如需运行，请传入临时文本路径调用 sortNumbersInFile(String, String)。");
    }

    /**
     * 读取源文件中的短横线分隔整数，升序排序后写入目标文件。
     *
     * @param sourcePath 源文本文件路径（内容形如 {@code 2-1-4-6-7-9}）
     * @param targetPath 目标文本文件路径
     * @throws IOException 读写失败时抛出
     */
    public static void sortNumbersInFile(String sourcePath, String targetPath) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (FileReader fr = new FileReader(sourcePath)) {
            int ch;
            while ((ch = fr.read()) != -1) {
                sb.append((char) ch);
            }
        }

        // 去除首尾空白与换行符；若文件为空则直接返回
        String content = sb.toString().trim();
        if (content.isEmpty()) {
            return;
        }

        String[] parts = content.split("-");
        List<Integer> numbers = new ArrayList<>(parts.length);
        for (String part : parts) {
            numbers.add(Integer.valueOf(part.trim()));
        }

        Collections.sort(numbers);

        // 用 StringJoiner 自动处理连接符，省去手写判断最后一个元素的分支
        StringJoiner sj = new StringJoiner("-");
        for (Integer num : numbers) {
            sj.add(String.valueOf(num));
        }

        try (FileWriter fw = new FileWriter(targetPath)) {
            fw.write(sj.toString());
        }
    }
}
