package com.chancode.proxy;

/**
 * 明星行为契约接口，定义需要被动态代理增强的核心方法。
 */
public interface Star {

    /**
     * 演唱指定曲目。
     *
     * @param songName 歌曲名称
     * @return 演出结束后的致谢语
     */
    String sing(String songName);

    /**
     * 进行舞蹈表演。
     */
    void dance();
}
