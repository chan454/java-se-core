package com.chancode.net.tcpreply;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * TCP 发送并接收回写响应示例——服务端。
 * 读取客户端发来的完整数据后，向客户端回写确认响应。
 */
public class TcpReplyServer {

    private static final int SERVER_PORT = 8888;

    public static void main(String[] args) throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(SERVER_PORT);
             Socket socket = serverSocket.accept()) {
            // 1. 读取客户端发送的数据，直到收到客户端 shutdownOutput() 发出的结束标记（-1）
            InputStreamReader isr = new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8);
            int ch;
            while ((ch = isr.read()) != -1) {
                System.out.print((char) ch);
            }
            System.out.println();

            // 2. 使用 UTF-8 缓冲字符流回写响应；退出 try-with-resources 关闭 Socket 时自动通知流结束
            BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
            bw.write("hey");
            bw.newLine();
            bw.flush();
        }
    }
}
