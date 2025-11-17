package com.zhl;

import java.util.ArrayList;
import java.util.Scanner;

public class _23_学生管理系统01_StudentManager {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<_23_学生管理系统01_Student> arrayList = new ArrayList<>();

        // 循环：除非关闭否则一直要运行  over: 循环标记
        over:
        while (true) {
            System.out.println("-------学生管理系统-------");
            System.out.println("1、增加学生");
            System.out.println("2、删除学生");
            System.out.println("3、修改学生");
            System.out.println("4、查询学生");
            System.out.println("-------5、关闭系统");
            System.out.println("请输入您的选择：");
            String str = scanner.next();

            switch (str) {
                case "1":
//                    System.out.println("增加学生");
                    addStudent(arrayList);
                    break;
                case "2":
//                    System.out.println("删除学生");
                    deleteStudentBySid(arrayList);
                    break;

                case "3":
//                    System.out.println("修改学生");
                    fixStudentBySid(arrayList);
                    break;
                case "4":
//                    System.out.println("查询学生");
                    queryStudents(arrayList);
                    break;

                case "5":
                    System.out.println("关闭系统");
                    break over; // over 循环标记
            }
        }
    }

    // 添加学生
    public static void addStudent(ArrayList<_23_学生管理系统01_Student> list) {
        Scanner scanner = new Scanner(System.in);
        // 防止录入相同的学号
        // 加个循环，如果存在不相同的，break
        String sid;
        while (true) {
            System.out.println("请输入学生学号：");
            sid = scanner.next();
            int index = getStudentIndex(list, sid);
            if (index == -1) {
                break;
            }
        }
        System.out.println("请输入学生姓名：");
        String name = scanner.next();
        System.out.println("请输入学生年龄：");
        int age = scanner.nextInt();
        System.out.println("请输入学生生日：");
        String birthday = scanner.next();

        _23_学生管理系统01_Student student = new _23_学生管理系统01_Student(sid, name, age, birthday);
        list.add(student);
        System.out.println("学生添加成功！");
    }

    // 查询学生
    public static void queryStudents(ArrayList<_23_学生管理系统01_Student> list) {
        // 1、判断集合数量
        if (list.size() == 0) {
            System.out.println("当前没有学生可查询");
            return;
        }
        // 2、表头 \t：制表符
        System.out.println("学号\t\t\t\t姓名\t\t年龄\t\t\t生日");
        // 3、遍历集合展示
        for (int i = 0; i < list.size(); i++) {
            _23_学生管理系统01_Student student = list.get(i);
            System.out.println(student.getSid() + "\t\t" + student.getName() + "\t\t" + student.getAge() + "\t\t" + student.getBirthday());
        }
    }

    // 获取查询/删除的索引
    public static int getStudentIndex(ArrayList<_23_学生管理系统01_Student> list, String sid) {
        // 默认定义-1.   -1不存在
        int index = -1;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getSid().equals(sid)) {
                index = i;
            }
        }
        return index;
    }

    // 删除学生
    public static void deleteStudentBySid(ArrayList<_23_学生管理系统01_Student> list) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入要删除的学生的学号：");
        String sid = scanner.next();
        int index = getStudentIndex(list, sid);
        if (index != -1) {
            list.remove(index);
            System.out.println("删除成功");
        } else {
            System.out.println("学生不存在");
        }
    }

    // 修改学生
    public static void fixStudentBySid(ArrayList<_23_学生管理系统01_Student> list) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入修改的学生的学号：");
        String sid = scanner.next();
        int index = getStudentIndex(list, sid);
        if (index == -1) {
            System.out.println("此学生不存在");
        } else {
            System.out.println("输入学生的姓名：");
            String name = scanner.next();
            System.out.println("输入学生年龄：");
            int age = scanner.nextInt();
            System.out.println("输入学生的生日：");
            String birthday = scanner.next();

            _23_学生管理系统01_Student student = new _23_学生管理系统01_Student(sid, name, age, birthday);
            list.set(index, student);
            System.out.println("学生修改成功");
        }
    }
}
