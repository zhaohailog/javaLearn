package com.zhl.继承_构造方法的访问特点;

public class 父 {
    private String name;

    // 无参构造方法
    父(){
        System.out.println("父无参构造方法");
    }

    // 有参构造方法
    父(String name){
        System.out.println("父有参构造方法");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
