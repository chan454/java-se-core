package com.chancode.myio.practice;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * IO 综合练习：带权重的随机点名器（中签后权重减半并写回文件）。
 *
 * <p>核心要点：
 * <ul>
 *   <li>读取阶段跳过空行并校验字段格式与总权重，防止空文件或异常数据导致除零与越界；</li>
 *   <li>将归一化权重转为前缀和区间，末位固定为 {@code 1.0} 以消除浮点累加误差；</li>
 *   <li>使用 {@link Arrays#binarySearch(double[], double)} 定位区间时，区分精确命中（非负下标）与未命中（插入点）两种返回值；</li>
 *   <li>读写流均采用 {@code try-with-resources} 与 UTF-8 编码。</li>
 * </ul>
 */
public class WeightedRandomRollCallDemo {

    public static void main(String[] args) {
        System.out.println("WeightedRandomRollCallDemo：仅作带权重随机点名逻辑演练，默认不读写磁盘文件。");
        System.out.println("如需运行，请传入学生数据文件调用 drawOnceAndUpdateWeight(File)。");
    }

    /**
     * 执行一次带权重随机点名：读取学生列表、按权重抽取 1 人、将其权重减半并写回原文件。
     *
     * @param dataFile 学生数据文件（每行格式：{@code 姓名-性别-年龄-权重}）
     * @return 本次被抽中的学生；若文件为空或无有效记录则返回 {@code null}
     * @throws IOException 读写文件失败时抛出
     */
    public static Student drawOnceAndUpdateWeight(File dataFile) throws IOException {
        // 1. 从文件读取所有学生记录
        List<Student> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(dataFile, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.trim().split("-");
                if (parts.length != 4) {
                    throw new IllegalArgumentException("数据格式错误，应为「姓名-性别-年龄-权重」: " + line);
                }
                Student student = new Student(
                        parts[0],
                        parts[1],
                        Integer.parseInt(parts[2]),
                        Double.parseDouble(parts[3])
                );
                students.add(student);
            }
        }

        if (students.isEmpty()) {
            return null;
        }

        // 2. 计算总权重并校验合法性
        double totalWeight = 0.0;
        for (Student student : students) {
            if (student.getWeight() < 0) {
                throw new IllegalArgumentException("学生权重不能为负数: " + student);
            }
            totalWeight += student.getWeight();
        }
        if (totalWeight <= 0.0) {
            throw new IllegalStateException("所有学生的总权重必须大于 0");
        }

        // 3. 计算每个人的归一化占比并累加为前缀和区间
        double[] prefixWeights = new double[students.size()];
        for (int i = 0; i < students.size(); i++) {
            double ratio = students.get(i).getWeight() / totalWeight;
            if (i == 0) {
                prefixWeights[i] = ratio;
            } else {
                prefixWeights[i] = prefixWeights[i - 1] + ratio;
            }
        }
        // 消除浮点累加误差，确保区间右端点严格为 1.0
        prefixWeights[prefixWeights.length - 1] = 1.0;

        // 4. 在 [0.0, 1.0) 内随机抽取并通过二分查找定位所属区间
        double randomValue = Math.random();
        int searchResult = Arrays.binarySearch(prefixWeights, randomValue);
        int selectedIndex = (searchResult >= 0) ? searchResult : (-searchResult - 1);
        selectedIndex = Math.min(selectedIndex, students.size() - 1);

        Student selected = students.get(selectedIndex);
        System.out.println("本次抽中：" + selected);

        // 5. 被抽中的学生权重减半，降低下次连续命中的概率
        selected.setWeight(selected.getWeight() / 2.0);

        // 6. 将更新后的完整名单写回文件
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(dataFile, StandardCharsets.UTF_8))) {
            for (Student student : students) {
                bw.write(student.toString());
                bw.newLine();
            }
        }

        return selected;
    }
}
