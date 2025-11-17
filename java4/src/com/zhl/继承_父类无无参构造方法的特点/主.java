package com.zhl.继承_父类无无参构造方法的特点;

// 如果说，父类无无参构造方法，子类的构造方法可以手动调用父类有参构造方法；
// 也可以调用自己的构造方法，但是被调用的自己的构造方法要调用父类的有参构造方法
// 注意： this(...)和super(...)不能同时出现在一个构造方法内
public class 主 {
    public static void main(String[] args) {
        Z z = new Z();
        Z z1 = new Z(20);
    }
}

class F {
    int age;
    F(int age) {
        this.age = age;
        System.out.println("父有参构造方法" + age);
    }
}

class Z extends F {
    Z(){
        this(10);
    }

    Z(int age) {
        super(age);
    }
}