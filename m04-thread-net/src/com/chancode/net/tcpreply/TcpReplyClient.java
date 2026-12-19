package com.chancode.net.tcpreply;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * TCP 发送并接收回写响应示例——客户端。
 * 发送数据后通过 {@link Socket#shutdownOutput()} 发送结束标记，再读取服务端响应。
 */
public class TcpReplyClient {

    private static final String SERVER_HOST = "127.0.0.1";
    private static final int SERVER_PORT = 8888;

    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT)) {
            // 1. 使用 UTF-8 缓冲字符流发送文本请求（不提前 close，避免连带关闭 Socket）
            BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
            bw.write("hello");
            bw.flush();

            // 2. 仅关闭输出流（发送 TCP FIN 结束标记），保留输入流以接收服务端回写，避免双方阻塞死锁
            socket.shutdownOutput();

            // 3. 使用 UTF-8 字符流读取服务端回写数据，避免直接按字节强转导致中文乱码
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
