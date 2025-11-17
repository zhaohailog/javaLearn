package com.daohe.dao;

import com.daohe.domain.StudentDomain;

import java.util.ArrayList;

// 数据处理
public class OtherStudentDao implements BaseStudentDao {
    // 数据变成私有的静态的。保证所有的对象可以共享数据
//    private static StudentDomain[] students = new StudentDomain[5];

    // 将数组改成集合ArrayList(长度不受约束，有增删改查的对应方法)
    private static ArrayList<StudentDomain> students = new ArrayList<>();


    // 静态代码块中初始化一些数据。保证测试
    static {
        StudentDomain stu1 = new StudentDomain("001", "海龙", 30, "1900-10-11");
        StudentDomain stu2 = new StudentDomain("002", "海龙1", 31, "1901-10-11");
//        students[0] = stu1;
//        students[1] = stu2;
        students.add(stu1);
        students.add(stu2);
    }

    public boolean addStuedent(StudentDomain student) {

        // 添加逻辑：只添加5个，且只在空位置添加，依次
        // 设置一个参数，默认值-1，-1表示添加满了，否则添加成功
//        int index = -1;
//        for (int i = 0; i < students.length; i++) {
//            StudentDomain tem = students[i];
//            if (tem == null) {
//                index = i;
//                break;
//            }
//        }
//        if (index == -1) {
//            return false;
//        } else {
//            students[index] = student;
//            return true;
//        }
        return students.add(student);
    }

    // 返回所有的学生数组数据
    public StudentDomain[] findAllStudent() {

        // 创建新的数组，遍历添加
        StudentDomain[] arr = new StudentDomain[students.size()];
        for (int i = 0; i < arr.length ; i++) {
            arr[i] = students.get(i);
        }
        return arr;
    }

    // 判断数据源数组是否存在数据
    public StudentDomain[] getExistStudent() {
        boolean flag = false;
        for (int i = 0; i < students.size(); i++) {
            StudentDomain tem = students.get(i);
            if (tem != null) {
                flag = true;
                break;
            }
        }
        if (flag) {
            StudentDomain[] arr = new StudentDomain[students.size()];
            for (int i = 0; i < arr.length ; i++) {
                arr[i] = students.get(i);
            }
            return arr;
        } else {
            return null;
        }
    }

    // 根据id删除
    public void deleteStudentById(String id) {
// 获取索引
        int index = getIndexById(id);
        // 用null替换
//        students[index] = null;
        students.remove(index);

    }

    // 根据id获取索引
    public int getIndexById(String id) {
        int index = -1;
        for (int i = 0; i < students.size(); i++) {
            StudentDomain tem = students.get(i);
            if (tem != null && tem.getId().equals(id)) {
                index = i;
                break;

            }

        }
        return index;

    }

    // 删除
    public void updateStudent(String studentId, StudentDomain newSt) {
        int index = getIndexById(studentId);
//        students[index] = newSt; // 替换
        students.set(index, newSt);
    }

}
