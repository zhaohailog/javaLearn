package com.zhl.继承_构造方法的访问特点;

// 子类的构造方法中，都会默认调用父类的无参构造方法
// 子类如果使用父类的数据，就必须保证父类先初始化

public class 主 {
    public static void main(String[] args) {
        子 z = new 子();
        子 z1 = new 子(10);

    }
}
