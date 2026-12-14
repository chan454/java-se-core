package com.chancode.myio.buffered;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * 字符缓冲流实战（List + Comparator 版）：按行首序号重排乱序文本（如 {@code "3.正文"}）并写出。
 *
 * <p>相比逐字符读写，{@link BufferedReader#readLine()} 与 {@link BufferedWriter#newLine()}
 * 按行处理文本更直观且自动适配平台换行符；排序使用 {@link Comparator#comparingInt} 替代减法比较，避免整数溢出风险。
 */
public class TextLineSortListDemo {

    public static void main(String[] args) {
        System.out.println("TextLineSortListDemo：仅作缓冲流按行排序演练，默认不读写磁盘文件。");
        System.out.println("如需运行，请传入临时路径调用 sortLinesWithList(String, String)。");
    }

    /**
     * 读取带行首序号的文本文件，按序号升序重排后写出到目标文件（保留原行序号）。
     *
     * @param sourcePath 乱序源文件路径
     * @param targetPath 排序后目标文件路径
     * @throws IOException 读写失败时抛出
     */
    public static void sortLinesWithList(String sourcePath, String targetPath) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(sourcePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        }

        // 提取行首 "." 之前的序号作为排序键（limit=2 防止正文含句点时产生多余切分）
        lines.sort(Comparator.comparingInt(line -> Integer.parseInt(line.split("\\.", 2)[0].trim())));

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(targetPath))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }
    }
}
