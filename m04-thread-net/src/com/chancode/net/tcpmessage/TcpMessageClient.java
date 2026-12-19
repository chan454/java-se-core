package com.chancode.net.tcpmessage;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * TCP 多发多收示例——客户端。
 * 循环读取控制台输入并按行发送至服务端，输入 {@code exit} 退出并关闭连接。
 */
public class TcpMessageClient {

    private static final String SERVER_HOST = "127.0.0.1";
    private static final int SERVER_PORT = 10000;
    private static final String EXIT_COMMAND = "exit";

    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
             BufferedWriter bw = new BufferedWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8))) {
            while (true) {
                System.out.println("请输入要发送的内容（输入 exit 退出）：");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String line = scanner.nextLine();
                if (EXIT_COMMAND.equals(line)) {
                    break;
                }
                // 使用 newLine() + flush() 按行写出，与服务端 BufferedReader.readLine() 对称
                bw.write(line);
                bw.newLine();
                bw.flush();
            }
        }
    }
}
