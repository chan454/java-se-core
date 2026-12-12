package com.chancode.myio.charstream;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

/**
 * 字符流文件排序演练（Stream 流版）：读取 {@code "2-1-4-6-7-9"} 格式文本，通过 Stream 排序后写回。
 *
 * <p>核心修复与要点：
 * <ul>
 *   <li>{@link Arrays#toString(Object[])} 产出格式为 {@code "[1, 2, 4]"}（逗号后带空格），
 *       替换分隔符时必须用 {@code replace(", ", "-")} 而非 {@code replace(",", "-")}，否则结果会多出空格；</li>
 *   <li>{@code Integer::parseInt} 是静态方法引用，传入的是「转换规则」本身（等价于 {@code s -> Integer.parseInt(s)}），
 *       因此不能加括号写成 {@code parseInt(s)}。</li>
 * </ul>
 */
public class FileNumberSortStreamDemo {

    public static void main(String[] args) {
        System.out.println("FileNumberSortStreamDemo：仅作字符流 + Stream 排序演示，默认不修改本地文件。");
        System.out.println("如需运行，请传入临时文本路径调用 sortNumbersWithStream(String, String)。");
    }

    /**
     * 读取源文件中的短横线分隔整数，通过 Stream 升序排序后写入目标文件。
     *
     * @param sourcePath 源文本文件路径（内容形如 {@code 2-1-4-6-7-9}）
     * @param targetPath 目标文本文件路径
     * @throws IOException 读写失败时抛出
     */
    public static void sortNumbersWithStream(String sourcePath, String targetPath) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (FileReader fr = new FileReader(sourcePath)) {
            int ch;
            while ((ch = fr.read()) != -1) {
                sb.append((char) ch);
            }
        }

        String content = sb.toString().trim();
        if (content.isEmpty()) {
            return;
        }

        // 方法引用 Integer::parseInt 将字符串流映射为整数流，再排序并收集为数组
        Integer[] sorted = Arrays.stream(content.split("-"))
                .map(String::trim)
                .map(Integer::parseInt)
                .sorted()
                .toArray(Integer[]::new);

        // Arrays.toString 形如 "[1, 2, 4]"：先替换 ", " 为 "-"，再截去首尾方括号
        String formatted = Arrays.toString(sorted).replace(", ", "-");
        String result = formatted.substring(1, formatted.length() - 1);

        try (FileWriter fw = new FileWriter(targetPath)) {
            fw.write(result);
        }
    }
}
