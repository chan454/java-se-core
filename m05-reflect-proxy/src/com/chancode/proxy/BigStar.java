package com.chancode.proxy;

/**
 * 明星接口的具体实现类（被代理的目标对象），仅聚焦核心演出业务。
 */
public class BigStar implements Star {

    private String name;

    public BigStar() {
    }

    public BigStar(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String sing(String songName) {
        System.out.println(this.name + " 正在演唱《" + songName + "》");
        return "谢谢大家！";
    }

    @Override
    public void dance() {
        System.out.println(this.name + " 正在跳舞");
    }
}
