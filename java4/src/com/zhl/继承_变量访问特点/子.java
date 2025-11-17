package com.zhl.继承_变量访问特点;

public class 子 extends 父 {
    int a = 20;

    void method() {
        int a = 30;
        System.out.println(a); // 30
        // 需求1： 打印20
        System.out.println(this.a); // 使用this关键字，访问本类的成员变量
        // 需求2： 打印10
        System.out.println(super.a); // 使用super关键字，访问父类的成员变量
    }
}
