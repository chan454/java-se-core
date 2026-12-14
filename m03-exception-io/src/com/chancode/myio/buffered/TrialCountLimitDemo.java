package com.chancode.myio.buffered;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * 字符缓冲流实战：基于本地计数文件实现「免费试用 3 次」限制。
 *
 * <p>核心修复与要点：
 * <ul>
 *   <li>读取上次累计次数后必须先执行 {@code count++} 再判断是否超限并写回，否则计数永远停留在旧值；</li>
 *   <li>若计数文件尚不存在或为空，默认从 {@code 0} 次开始计起；</li>
 *   <li>{@link BufferedWriter#write(int)} 传入 {@code int} 时会按字符编码写出对应字符（如 {@code 1} 并非字符 {@code '1'}），
 *       因此写出数字必须转为字符串 {@code String.valueOf(count)}。</li>
 * </ul>
 */
public class TrialCountLimitDemo {

    private static final int MAX_FREE_TRIALS = 3;

    public static void main(String[] args) {
        System.out.println("TrialCountLimitDemo：仅作缓冲流计数演练，默认不读写磁盘文件。");
        System.out.println("如需运行，请传入临时计数文件路径调用 recordAndCheckUsage(File)。");
    }

    /**
     * 记录一次使用并检查是否超出免费试用上限。
     *
     * @param counterFile 持久化使用次数的文本文件
     * @throws IOException 读写失败时抛出
     */
    public static void recordAndCheckUsage(File counterFile) throws IOException {
        int count = 0;
        if (counterFile.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(counterFile))) {
                String line = br.readLine();
                if (line != null && !line.trim().isEmpty()) {
                    count = Integer.parseInt(line.trim());
                }
            }
        }

        // 本次运行计入使用次数后再校验上限
        count++;
        if (count <= MAX_FREE_TRIALS) {
            System.out.println("欢迎使用！免费试用共 " + MAX_FREE_TRIALS + " 次，当前为第 " + count + " 次。");
        } else {
            System.out.println("免费试用次数已达上限（" + MAX_FREE_TRIALS + " 次），请升级后继续使用。");
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(counterFile))) {
            // 转为字符串写出，避免 write(int) 将整数当作 Unicode 码点写入
            bw.write(String.valueOf(count));
        }
    }
}
