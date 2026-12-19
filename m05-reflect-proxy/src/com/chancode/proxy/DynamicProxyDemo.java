package com.chancode.proxy;

/**
 * JDK 动态代理演示入口。
 * 演示在不修改 {@link BigStar} 源码的前提下，通过动态代理在演出前织入准备工作。
 */
public class DynamicProxyDemo {

    public static void main(String[] args) {
        // 1. 创建被代理的目标对象
        BigStar bigStar = new BigStar("周杰伦");

        // 2. 获取动态生成的 Star 接口代理实例
        Star proxy = ProxyUtil.createProxy(bigStar);

        // 3. 通过代理对象调用接口方法，JVM 会统一转发至 InvocationHandler 执行增强逻辑
        proxy.dance();
        String result = proxy.sing("稻香");
        System.out.println("返回值: " + result);
    }
}
