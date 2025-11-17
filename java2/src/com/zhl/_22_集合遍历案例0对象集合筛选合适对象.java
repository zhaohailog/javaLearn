package com.zhl;

import java.util.ArrayList;

public class _22_集合遍历案例0对象集合筛选合适对象 {
    public static void main(String[] args) {
        ArrayList<_15_Student> list = new ArrayList<>();
        _15_Student temp = new _15_Student("啊哈哈", 10);
        _15_Student temp1 = new _15_Student("啊哈哈", 18);
        _15_Student temp2 = new _15_Student("啊哈哈", 123);
        list.add(temp);
        list.add(temp1);
        list.add(temp2);
        ArrayList<_15_Student> students = selectStudents(list);
        for (int i = 0; i < students.size(); i++) {
            _15_Student s = students.get(i);
            System.out.println(s.getName() + " " + s.getAge());

        }
    }

    public static ArrayList<_15_Student> selectStudents(ArrayList<_15_Student> students) {
        ArrayList<_15_Student> res = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            _15_Student temp = students.get(i);
            if (temp.getAge() < 18) {
                res.add(temp);
            }
        }
        return res;
    }
}
