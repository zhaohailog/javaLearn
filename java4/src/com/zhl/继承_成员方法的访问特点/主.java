package com.zhl.继承_成员方法的访问特点;
// 成员方法的访问就近原则，先从本类中找，再从父类中找，找不到报错
// 如果要调用父类的方法，super关键字。super.成员方法（形参...）
public class 主 {
    public static void main(String[] args) {
        子 zi = new 子();
        zi.show();
        zi.method();
    }
}
