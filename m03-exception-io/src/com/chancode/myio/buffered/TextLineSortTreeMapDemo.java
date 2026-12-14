package com.chancode.myio.buffered;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

/**
 * 字符缓冲流实战（TreeMap 自动排序版）：按行首序号排序并剥离序号写出正文。
 *
 * <p>利用 {@link TreeMap} 按键（整数序号）自然升序的特性，读入即有序，省去额外的集合排序步骤。
 *
 * <p>修复要点：拆分行首序号时使用 {@code split("\\.", 2)} 限制最多切为两段，避免正文内部出现英文句点
 * {@code '.'} 时把后半段内容截断丢失；同时跳过空白行并假定行号唯一（若存在重复序号，后读入会覆盖先读入）。
 */
public class TextLineSortTreeMapDemo {

    public static void main(String[] args) {
        System.out.println("TextLineSortTreeMapDemo：仅作 TreeMap 行排序演练，默认不读写磁盘文件。");
        System.out.println("如需运行，请传入临时路径调用 sortLinesWithTreeMap(String, String)。");
    }

    /**
     * 读取带行首序号的文本文件，利用 {@link TreeMap} 自动按序号升序排列并将正文写入目标文件。
     *
     * @param sourcePath 乱序源文件路径（每行形如 {@code 3.正文内容}）
     * @param targetPath 排序后目标文件路径（仅写出正文部分）
     * @throws IOException 读写失败时抛出
     */
    public static void sortLinesWithTreeMap(String sourcePath, String targetPath) throws IOException {
        Map<Integer, String> sortedLines = new TreeMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(sourcePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                // limit = 2 确保只在第一个 "." 处切分，保留正文中可能包含的其他 "."
                String[] parts = line.split("\\.", 2);
                if (parts.length == 2) {
                    sortedLines.put(Integer.parseInt(parts[0].trim()), parts[1]);
                }
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(targetPath))) {
            for (String content : sortedLines.values()) {
                bw.write(content);
                bw.newLine();
            }
        }
    }
}
