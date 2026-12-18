package com.chancode.mythread.threadpool;

/**
 * 线程池基础演示任务：输出执行当前任务的工作线程名称与任务编号。
 */
public class PrintTask implements Runnable {

    private final int taskId;

    public PrintTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " 正在执行任务 #" + taskId);
    }
}
