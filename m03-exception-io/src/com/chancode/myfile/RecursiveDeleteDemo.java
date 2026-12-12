package com.chancode.myfile;

import java.io.File;

/**
 * {@link File} 递归删除目录演练：演示「先清空子项，再删空目录」的后序递归删除逻辑。
 *
 * <p>{@link File#delete()} 只能直接删除文件或<strong>空目录</strong>，因此删除非空目录时必须先递归删除其内部
 * 所有文件与子目录；且 {@code File#delete()} 不会走回收站、也不抛出 {@code IOException}，
 * 仅通过返回值 {@code boolean} 反馈成功与否。
 *
 * <p>安全提示：本类仅保留核心方法实现，{@code main} 不执行任何真实磁盘删除操作，避免误删。
 */
public class RecursiveDeleteDemo {

    public static void main(String[] args) {
        System.out.println("RecursiveDeleteDemo：出于安全考虑，默认不执行任何磁盘删除操作。");
        System.out.println("如需测试，请在隔离的临时目录上显式调用 deleteRecursively(File)。");
    }

    /**
     * 递归删除指定文件或非空目录。
     *
     * @param target 待删除的文件或目录
     * @return 全部删除成功返回 {@code true}，若目标不存在或任一步骤删除失败返回 {@code false}
     */
    public static boolean deleteRecursively(File target) {
        if (target == null || !target.exists()) {
            return false;
        }
        if (target.isDirectory()) {
            File[] children = target.listFiles();
            // 无读取权限时 listFiles() 返回 null，避免空指针并直接返回失败
            if (children == null) {
                return false;
            }
            for (File child : children) {
                if (!deleteRecursively(child)) {
                    return false;
                }
            }
        }
        return target.delete();
    }
}
