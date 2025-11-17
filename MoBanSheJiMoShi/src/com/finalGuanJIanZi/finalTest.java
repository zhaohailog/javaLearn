package com.finalGuanJIanZi;

public class finalTest {
    /*
     * final:
     * 1.修饰的类不能被继承
     * 2.修饰的变量为常量
     * 3.修饰的方法不能被重写
     *
     * 注意：
     * final修饰的基本类型常量大写，用_进行分割（多个单词）
     * final修饰的引用类型，不可以重新赋值，但是其属性可以被重新修改
     * */

    public static void main(String[] args) {
        final int a = 10;
        final int MAX_VALUE = 20;
// final修饰的引用类型，不可以重新赋值，但是其属性可以被重新修改
        final Student student = new Student();
        student.setName("张三");
        student.setName("李四");

//        student  = new Student();
    }

}

class Student {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

//final class Fu{
//
//
//}
//class Zi extends Fu{
//
//}
