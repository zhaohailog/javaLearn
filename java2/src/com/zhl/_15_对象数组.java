package com.zhl;

public class _15_对象数组 {
    public static void main(String[] args) {
        // 数组除了可以存储基本数据类型，还可存储对象类型
        // 1、定义一个对象数组
        _15_Student[] students = new _15_Student[3];
        // 2、创建对象实例
        _15_Student s1 = new _15_Student("张三", 20);
        _15_Student s2 = new _15_Student("张三1", 200);
        _15_Student s3 = new _15_Student("张三2", 2000);
        // 3、存储对象于数组中
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;
        // 4、遍历
        for (int i = 0; i < students.length; i++) {
            _15_Student tem = students[i];
            System.out.println(tem.getName() + " " + tem.getAge());
        }
    }
}
