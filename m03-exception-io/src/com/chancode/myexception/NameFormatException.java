package com.chancode.myexception;

/**
 * 自定义运行时异常：表示姓名不符合长度或非空格式要求。
 *
 * <p>继承 {@link RuntimeException} 使其成为非受检异常（Unchecked Exception），
 * 适用于参数校验失败场景，避免在方法签名上层层向上强制声明 {@code throws}。
 */
public class NameFormatException extends RuntimeException {

    public NameFormatException() {
    }

    public NameFormatException(String message) {
        super(message);
    }
}
