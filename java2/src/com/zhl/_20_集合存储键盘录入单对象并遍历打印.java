package com.zhl;

import java.util.ArrayList;
import java.util.Scanner;

public class _20_集合存储键盘录入单对象并遍历打印 {
    public static void main(String[] args) {

        ArrayList<_15_Student> list = new ArrayList<>();
        _15_Student student1 = getStudent();
        _15_Student student2 = getStudent();
        _15_Student student3 = getStudent();
        list.add(student1);
        list.add(student2);
        list.add(student3);
        for (int i = 0; i < list.size(); i++) {
            _15_Student student = list.get(i);
            System.out.println(student.getName() + "..." + student.getAge());
        }

    }

    public static _15_Student getStudent(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入学生的姓名：");
        String name = sc.next();
        System.out.println("请输入学生的年龄：");
        int age = sc.nextInt();

        return new _15_Student(name, age);
    }
}
