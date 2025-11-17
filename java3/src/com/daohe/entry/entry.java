package com.daohe.entry; // 定义包： java文件的可执行的第一行。只有一个

// 分包思想  分类思想：
// 可读性、复用性、可编辑性提高

import com.daohe.controller.StudentController;
import com.daohe.controller.TeacherController;

import java.util.Scanner;

public class entry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("---------请选择信息管理系统-------");
            System.out.println("1.学生管理系统  2.教师管理系统  3.退出系统");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
//                    System.out.println("您选择了学生管理系统");
                    StudentController studentController = new StudentController();
                    studentController.start();
                    break;

                case "2":
//                    System.out.println("您选择了教师管理系统");
                    TeacherController teacherController = new TeacherController();
                    teacherController.start();
                    break;
                case "3":
                    System.out.println("退出系统");
                    System.exit(0); // 退出当前正在运行的JVM虚拟机
                    break;
                default:
                    System.out.println("您的输入有误");
                    break;
            }
        }
    }
}
