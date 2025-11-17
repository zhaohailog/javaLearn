package com.zhl.继承_方法重写;

/*
方法重写：在继承体系中，子父类中存在相同的方法生命，方法名，参数列表，返回值类型
方法重载：在相同类中，方法的名称相同，参数列表不同，返回值类型无关
* */

public class Test {
    public static void main(String[] args) {
        Phone1 phone1 = new Phone1();
        phone1.sendMessage();
    }
}
