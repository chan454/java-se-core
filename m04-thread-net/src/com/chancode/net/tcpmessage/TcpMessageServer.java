package com.chancode.net.tcpmessage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * TCP 多发多收示例——服务端。
 * 监听本地端口，接收单个客户端连接后持续按行读取并打印消息。
 */
public class TcpMessageServer {

    private static final int SERVER_PORT = 10000;

    public static void main(String[] args) throws IOException {
        // ServerSocket 负责在本地监听端口，accept() 阻塞等待客户端接入并返回专属通信 Socket
        try (ServerSocket serverSocket = new ServerSocket(SERVER_PORT);
             Socket socket = serverSocket.accept();
             BufferedReader br = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
