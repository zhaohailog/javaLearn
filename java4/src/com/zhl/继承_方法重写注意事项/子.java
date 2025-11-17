package com.zhl.继承_方法重写注意事项;

public class 子 extends 父 {
    @Override  // 注解： 检测当前的方法是否为重写方法
    void show() {
        super.show();
        System.out.println("zi ....");
    }
    static void method() {
        System.out.println("子类静态方法...");
    }
}
