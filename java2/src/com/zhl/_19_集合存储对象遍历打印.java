package com.zhl;

import java.util.ArrayList;

public class _19_集合存储对象遍历打印 {
    public static void main(String[] args) {
        ArrayList<_15_Student> list = new ArrayList<>();
        _15_Student student1 = new _15_Student("张三",19);
        _15_Student student2 = new _15_Student("张三1",19);
        _15_Student student3 = new _15_Student("张三2",19);
        _15_Student student4 = new _15_Student("张三3",19);
        _15_Student student5 = new _15_Student("张三4",19);
        list.add(student1);
        list.add(student2);
        list.add(student3);
        list.add(student4);
        list.add(student5);
        for (int i = 0; i < list.size(); i++) {
            _15_Student temp = list.get(i);
            System.out.println(temp.getName() + " " + temp.getAge());
        }


    }
}
