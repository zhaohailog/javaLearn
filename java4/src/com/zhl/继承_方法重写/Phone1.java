package com.zhl.继承_方法重写;

public class Phone1 extends Phone {

    public void sendMessage() {
        super.sendMessage(); // super.父方法  能拥有父类的方法的功能
        System.out.println("Chinese....."); // 扩展子类的新功能，一般来说是要继承父类的方法的功能和拓展新功能的情况
    }
}
