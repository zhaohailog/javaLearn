package com.daohe.controller;

import java.util.Scanner;

public class TeacherController {
    private Scanner scanner = new Scanner(System.in);
    public void start() {
        teacherLoop:
        while (true) {
            System.out.println("----- 欢迎来到学生管理系统 -----");
            System.out.println("1.增加老师 2.删除老师 3.修改老师 4.查找老师 5.退出系统");
            String selectString = scanner.next();

            switch (selectString) {
                case "1":
                    System.out.println("增加老师");
                    break;
                case "2":
                    System.out.println("删除老师");
                    break;
                case "3":
                    System.out.println("修改老师");
                    break;
                case "4":
                    System.out.println("查找老师");
                    break;
                case "5":
                    System.out.println("退出系统");
                    break teacherLoop;
                default:
                    System.out.println("增加老师");

                    break;

            }
        }
    }
}
