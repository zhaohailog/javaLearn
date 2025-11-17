package com.zhl.继承_构造方法的访问特点;



public class 子 extends 父 {
    private int score;
    子(){
        System.out.println("子无参构造方法");
    }
    子(int score){
        this.score = score;
        System.out.println("子有参构造方法");
    }
}
