package com.zhl.继承_成员方法的访问特点;

public class 子 extends 父 {
    public void show(){
        System.out.println("子的show");

    }
    public void method(){
        this.show();
        super.show();
    }
}
