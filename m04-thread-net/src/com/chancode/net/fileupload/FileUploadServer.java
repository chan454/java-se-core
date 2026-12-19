package com.chancode.net.fileupload;

import java.io.File;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * TCP 多线程文件上传示例——服务端。
 * 主线程循环监听并接入客户端连接，将具体的文件读写与回写任务交由自定义线程池并发处理。
 */
public class FileUploadServer {

    private static final int SERVER_PORT = 8888;
    private static final String UPLOAD_DIR_PATH = "m04-thread-net/uploads";

    public static void main(String[] args) throws IOException {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                3,
                6,
                60,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(2),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.AbortPolicy()
        );

        File uploadDir = new File(UPLOAD_DIR_PATH);
        try (ServerSocket serverSocket = new ServerSocket(SERVER_PORT)) {
            while (true) {
                // 主线程只负责接入连接并投递任务，耗时的文件 IO 交由工作线程异步执行
                Socket socket = serverSocket.accept();
                executor.execute(new FileUploadTask(socket, uploadDir));
            }
        } finally {
            executor.shutdown();
        }
    }
}
