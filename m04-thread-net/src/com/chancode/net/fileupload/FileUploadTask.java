package com.chancode.net.fileupload;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/**
 * TCP 文件上传服务端任务。
 * 负责处理单个客户端连接的文件接收、持久化保存（使用 UUID 避免并发重名覆盖）与结果回写。
 */
public class FileUploadTask implements Runnable {

    private final Socket socket;
    private final File uploadDir;

    public FileUploadTask(Socket socket, File uploadDir) {
        this.socket = socket;
        this.uploadDir = uploadDir;
    }

    @Override
    public void run() {
        try {
            if (!uploadDir.exists() && !uploadDir.mkdirs()) {
                throw new IOException("无法创建上传目录：" + uploadDir.getAbsolutePath());
            }

            // 使用 UUID 生成唯一文件名，防止多线程并发上传时互相覆盖
            String fileName = UUID.randomUUID().toString().replace("-", "") + ".dat";
            File targetFile = new File(uploadDir, fileName);

            BufferedInputStream bis = new BufferedInputStream(socket.getInputStream());
            try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(targetFile))) {
                byte[] buffer = new byte[1024];
                int len;
                while ((len = bis.read(buffer)) != -1) {
                    bos.write(buffer, 0, len);
                }
                bos.flush();
            }

            // 回写确认信息；配合客户端 BufferedReader.readLine() 需写入换行符并刷新缓冲
            BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
            bw.write("上传成功，保存为：" + fileName);
            bw.newLine();
            bw.flush();
        } catch (IOException e) {
            System.err.println("处理客户端文件上传失败：" + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("关闭客户端 Socket 失败：" + e.getMessage());
            }
        }
    }
}
