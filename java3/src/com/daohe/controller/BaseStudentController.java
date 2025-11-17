package com.daohe.controller;

import com.daohe.domain.StudentDomain;
import com.daohe.service.StudentService;

import java.util.Scanner;

public abstract class BaseStudentController {

    private StudentService studentService = new StudentService();
    private Scanner scanner = new Scanner(System.in);

    // 开启学生信息管理系统
    public final void start() {

        startLoop:
        while (true) {
            System.out.println("--------- 学生管理系统 --------");
            System.out.println("1.增加学生 2.删除学生 3.修改学生 4.查找学生 5.退出");
            String choice = scanner.next();
            switch (choice) {
                case "1":
//                    System.out.println("增加学生");
                    addStudent();
                    break;
                case "2":
//                    System.out.println("删除学生");

                    deleteStudent();
                    break;
                case "3":
//                    System.out.println("修改学生");
                    updateStudent();
                    break;
                case "4":
//                    System.out.println("查找学生");
                    findExistStudents();
                    break;

                case "5":
                    System.out.println("退出");
                    break startLoop;
                default:
                    System.out.println("输入有误，请重新输入");
                    break;
            }

        }

    }

    // 修改学生
    public final void updateStudent() {
        String studentId = inputStudentId();
        StudentDomain student = inputStudent(studentId);
        studentService.updateStudent(studentId, student);
    }

    // 删除学生
    public final void deleteStudent() {

        String studentId = inputStudentId();


        // 存在，删除
        studentService.deleteStudent(studentId);
        System.out.println("删除成功！");
    }

    // 查找学生
    public final void findExistStudents() {

        StudentDomain[] students = studentService.getStudents();
        if (students == null || students.length == 0) {
            System.out.println("当前没有学生，请添加后再操作！");
            return;
        }
        // 表头
        System.out.println("学号\t\t姓名\t年龄\t生日");
        for (int i = 0; i < students.length; i++) {
            StudentDomain student = students[i];
            if (student != null) {
                System.out.println(student.getId() + "\t" + student.getName() + "\t" + student.getAge() + "\t\t" + student.getBirthday());
            }
        }
    }

    // 添加学生
    private final void addStudent() {

        // 学号重复判断，用循环判断
        String id;
        while (true) {
            System.out.println("请输入学生学号：");
            id = scanner.next();
            StudentService studentService = new StudentService();
            boolean isExist = studentService.isExist(id); // 是否重复检查
            System.out.println("是否存在：" + isExist);
            if (!isExist) {
                break;
            } else {
                System.out.println("您输入的学号已经存在，请重新输入");
            }
        }
        StudentDomain student = inputStudent(id);
        // 业务处理
        StudentService studentService = new StudentService();
        boolean isSuccess = studentService.addStudent(student);
        // 结果
        if (isSuccess) {
            System.out.println("学生添加成功！");
        } else {
            System.out.println("学生添加失败！");
        }

    }

    // 获取无重复的输入的id
    public final String inputStudentId() {
        String studentId;
        while (true) {
            System.out.println("请输入学生的学号：");
            studentId = scanner.next();
            boolean exist = studentService.isExist(studentId);
            if (!exist) {
                System.out.println("您想要的学生不存在，请重新输入");

            } else {

                break;
            }
        }
        return studentId;
    }

    // 获取输入的学生类
    public abstract StudentDomain inputStudent(String id) ;
}
