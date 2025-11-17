package com.daohe.controller;

import com.daohe.domain.StudentDomain;

import java.util.Scanner;
// 客服
public class OtherStudentController extends BaseStudentController {
    private Scanner scanner = new Scanner(System.in);

    @Override
    public StudentDomain inputStudent(String id) {

        System.out.println("请输入学生姓名：");
        String name = scanner.next();
        System.out.println("请输入学生年龄：");
        int age = scanner.nextInt();
        System.out.println("请输入学生生日：");
        String birthDay = scanner.next();
        // 数据保存
        StudentDomain student = new StudentDomain();
        student.setId(id);
        student.setName(name);
        student.setAge(age);
        student.setBirthday(birthDay);
        return student;
    }
}
