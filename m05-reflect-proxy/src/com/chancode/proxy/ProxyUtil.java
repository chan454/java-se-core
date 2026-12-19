package com.chancode.proxy;

import java.lang.reflect.Proxy;

/**
 * JDK 动态代理工具类，用于为 {@link Star} 实现类生成带前置增强逻辑的代理对象。
 */
public final class ProxyUtil {

    private ProxyUtil() {
    }

    /**
     * 为指定目标对象创建 {@link Star} 代理实例。
     * JDK 动态代理会在运行时生成实现 {@link Star} 接口的代理类，
     * 返回接口类型体现面向接口编程与多态。
     *
     * @param target 被代理的目标明星对象（不可为 null）
     * @return 实现 {@link Star} 接口的动态代理对象
     */
    public static Star createProxy(Star target) {
        if (target == null) {
            throw new IllegalArgumentException("被代理对象不能为 null");
        }

        return (Star) Proxy.newProxyInstance(
                ProxyUtil.class.getClassLoader(),
                new Class<?>[]{Star.class},
                (proxy, method, args) -> {
                    // 方法名互斥，使用 else if 命中后短路，避免无效判断
                    if ("sing".equals(method.getName())) {
                        System.out.println("代理：准备话筒，收演出费...");
                    } else if ("dance".equals(method.getName())) {
                        System.out.println("代理：准备场地，收演出费...");
                    }
                    // 将实际调用转发给被代理的目标对象，并返回原方法的执行结果
                    return method.invoke(target, args);
                }
        );
    }
}
