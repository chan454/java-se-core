package com.chancode.myio.practice;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * IO 综合练习：网络爬取姓氏/名字并通过正则清洗、随机拼接后写出模拟学生数据。
 *
 * <p>核心要点：
 * <ul>
 *   <li>分别抓取姓氏、男生名、女生名数据源，按对应正则提取并去重；</li>
 *   <li>生成前校验最大可组合数量，使用 {@link Set} 保证男女姓名唯一；</li>
 *   <li>逐条生成随机年龄（男生 18~27 岁、女生 18~25 岁），统一按 {@code 姓名-性别-年龄-权重} 换行写出；</li>
 *   <li>网络流与文件流统一使用 {@code try-with-resources} 与 UTF-8 编码管理。</li>
 * </ul>
 */
public class WebCrawlerFakeDataDemo {

    private static final double DEFAULT_WEIGHT = 1.0;

    public static void main(String[] args) {
        System.out.println("WebCrawlerFakeDataDemo：仅作网络爬取与 IO 写出逻辑演练，默认不请求外网也不读写磁盘文件。");
        System.out.println("如需运行，请传入有效数据源 URL 与目标文件调用 generateAndWrite(...)。");
    }

    /**
     * 爬取姓氏与男女名字数据源，生成随机学生记录并写入目标文件。
     *
     * @param familyNameUrl 姓氏数据源 URL
     * @param boyNameUrl    男生名字数据源 URL
     * @param girlNameUrl   女生名字数据源 URL
     * @param outputFile    输出文本文件
     * @param boyCount      生成男生人数
     * @param girlCount     生成女生人数
     * @throws IOException 网络读取或文件写出失败时抛出
     */
    public static void generateAndWrite(
            String familyNameUrl,
            String boyNameUrl,
            String girlNameUrl,
            File outputFile,
            int boyCount,
            int girlCount) throws IOException {

        // 1. 分别爬取三类原始网页文本
        String familyNameHtml = webCrawler(familyNameUrl);
        String boyNameHtml = webCrawler(boyNameUrl);
        String girlNameHtml = webCrawler(girlNameUrl);

        // 2. 通过正则筛选原始片段
        List<String> familyNameTempList = extractByRegex(familyNameHtml, "([\\u4e00-\\u9fa5]{4})[，。]", 1);
        List<String> boyNameTempList = extractByRegex(boyNameHtml, "([\\u4e00-\\u9fa5]{2})[、。]", 1);
        List<String> girlNameTempList = extractByRegex(girlNameHtml, "(.. ){4}..", 0);

        // 3. 清洗并去重
        Set<String> familyNameSet = new LinkedHashSet<>();
        for (String group : familyNameTempList) {
            for (int i = 0; i < group.length(); i++) {
                familyNameSet.add(String.valueOf(group.charAt(i)));
            }
        }
        List<String> familyNameList = new ArrayList<>(familyNameSet);

        List<String> boyNameList = new ArrayList<>(new LinkedHashSet<>(boyNameTempList));

        Set<String> girlNameSet = new LinkedHashSet<>();
        for (String group : girlNameTempList) {
            for (String name : group.split(" ")) {
                if (!name.isEmpty()) {
                    girlNameSet.add(name);
                }
            }
        }
        List<String> girlNameList = new ArrayList<>(girlNameSet);

        // 4. 随机拼接学生信息并打乱顺序
        List<String> records = buildStudentRecords(familyNameList, boyNameList, girlNameList, boyCount, girlCount);
        Collections.shuffle(records);

        // 5. 按行写出到本地文件
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile, StandardCharsets.UTF_8))) {
            for (String record : records) {
                bw.write(record);
                bw.newLine();
            }
        }
    }

    /**
     * 按指定数量随机拼接不重复的男女学生信息，格式为 {@code 姓名-性别-年龄-默认权重}。
     *
     * @param familyNameList 姓氏列表
     * @param boyNameList    男生名列表
     * @param girlNameList   女生名列表
     * @param boyCount       男生人数
     * @param girlCount      女生人数
     * @return 学生信息记录列表
     */
    public static List<String> buildStudentRecords(
            List<String> familyNameList,
            List<String> boyNameList,
            List<String> girlNameList,
            int boyCount,
            int girlCount) {

        if (boyCount < 0 || girlCount < 0) {
            throw new IllegalArgumentException("生成人数不能为负数");
        }
        if ((long) familyNameList.size() * boyNameList.size() < boyCount) {
            throw new IllegalArgumentException("可用姓氏与男生名组合不足，无法生成 " + boyCount + " 个不重复姓名");
        }
        if ((long) familyNameList.size() * girlNameList.size() < girlCount) {
            throw new IllegalArgumentException("可用姓氏与女生名组合不足，无法生成 " + girlCount + " 个不重复姓名");
        }

        // 复制列表再抽取，避免影响调用方传入的原始集合
        List<String> families = new ArrayList<>(familyNameList);
        List<String> boyNames = new ArrayList<>(boyNameList);
        List<String> girlNames = new ArrayList<>(girlNameList);

        Random random = new Random();

        Set<String> uniqueBoyNames = new HashSet<>();
        while (uniqueBoyNames.size() < boyCount) {
            String family = families.get(random.nextInt(families.size()));
            String given = boyNames.get(random.nextInt(boyNames.size()));
            uniqueBoyNames.add(family + given);
        }

        Set<String> uniqueGirlNames = new HashSet<>();
        while (uniqueGirlNames.size() < girlCount) {
            String family = families.get(random.nextInt(families.size()));
            String given = girlNames.get(random.nextInt(girlNames.size()));
            uniqueGirlNames.add(family + given);
        }

        List<String> result = new ArrayList<>(boyCount + girlCount);
        for (String name : uniqueBoyNames) {
            int boyAge = random.nextInt(18, 28); // [18, 27]
            result.add(name + "-男-" + boyAge + "-" + DEFAULT_WEIGHT);
        }
        for (String name : uniqueGirlNames) {
            int girlAge = random.nextInt(18, 26); // [18, 25]
            result.add(name + "-女-" + girlAge + "-" + DEFAULT_WEIGHT);
        }

        return result;
    }

    /**
     * 使用正则表达式从文本中提取指定捕获组的所有匹配项。
     *
     * @param content    待匹配文本
     * @param regex      正则表达式
     * @param groupIndex 捕获组编号
     * @return 匹配结果列表
     */
    public static List<String> extractByRegex(String content, String regex, int groupIndex) {
        List<String> list = new ArrayList<>();
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(content);
        while (matcher.find()) {
            list.add(matcher.group(groupIndex));
        }
        return list;
    }

    /**
     * 通过字符转换流读取指定 URL 的网页内容。
     *
     * @param urlString 目标网页地址
     * @return 网页文本内容
     * @throws IOException 连接或读取失败时抛出
     */
    public static String webCrawler(String urlString) throws IOException {
        StringBuilder sb = new StringBuilder();
        URL url = URI.create(urlString).toURL();
        URLConnection conn = url.openConnection();
        try (InputStreamReader isr = new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8)) {
            char[] buffer = new char[4096];
            int len;
            while ((len = isr.read(buffer)) != -1) {
                sb.append(buffer, 0, len);
            }
        }
        return sb.toString();
    }
}
