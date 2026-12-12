package com.chancode.myexception;

/**
 * 自定义运行时异常：表示年龄数值超出合法业务范围。
 *
 * <p>与 {@link NumberFormatException}（非数字字符串格式错误）职责分离，
 * 让调用方可以明确区分「输入格式错」与「业务范围越界」。
 */
public class AgeOutOfBoundsException extends RuntimeException {

    public AgeOutOfBoundsException() {
    }

    public AgeOutOfBoundsException(String message) {
        super(message);
    }
}
