package com.daohe.controller;

import com.daohe.domain.StudentDomain;
import com.daohe.service.StudentService;

import java.util.Scanner;

// 和客服沟通
public class StudentController extends BaseStudentController {
    private StudentService studentService = new StudentService();
    private Scanner scanner = new Scanner(System.in);


    // 获取输入的学生类
    @Override
    public StudentDomain inputStudent(String id) {
        System.out.println("请输入学生姓名：");
        String name = scanner.next();
        System.out.println("请输入学生年龄：");
        int age = scanner.nextInt();
        System.out.println("请输入学生生日：");
        String birthDay = scanner.next();
        // 数据保存
        StudentDomain student = new StudentDomain(id, name, age, birthDay);
        return student;
    }
}
