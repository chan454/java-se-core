package com.chancode.net.fileupload;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * TCP 文件上传示例——客户端。
 * 读取本地文件并通过 Socket 上传至服务端，发送结束标记后等待服务端回写上传结果。
 */
public class FileUploadClient {

    private static final String SERVER_HOST = "127.0.0.1";
    private static final int SERVER_PORT = 8888;
    /** 待上传的本地文件路径（运行前请替换为实际存在的文件路径） */
    private static final String SOURCE_FILE_PATH = "m04-thread-net/upload-sample.txt";

    public static void main(String[] args) throws IOException {
        File sourceFile = new File(SOURCE_FILE_PATH);
        if (!sourceFile.isFile()) {
            System.err.println("待上传文件不存在，请先创建或修改路径：" + sourceFile.getAbsolutePath());
            return;
        }

        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             BufferedInputStream bis = new BufferedInputStream(new FileInputStream(sourceFile));
             BufferedReader br = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {
            // 注意：不要对 Socket 输出流直接 close()，否则会导致整个 Socket 提前关闭，无法读取回写
            BufferedOutputStream bos = new BufferedOutputStream(socket.getOutputStream());
            byte[] buffer = new byte[1024];
            int len;
            while ((len = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, len);
            }
            bos.flush();

            // 通知服务端文件数据已发送完毕，同时保留输入流等待回写确认
            socket.shutdownOutput();

            String response;
            while ((response = br.readLine()) != null) {
                System.out.println("服务端响应：" + response);
            }
        }
    }
}
