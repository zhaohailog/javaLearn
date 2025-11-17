package com.daohe.dao;

import com.daohe.domain.StudentDomain;

import java.util.ArrayList;

// 数据处理，如果说抽象类中的方法全部为抽象方法，可以将其变为接口（定义规则，且能扩展）
//public abstract class BaseStudentDao {
    public interface BaseStudentDao {

    public abstract boolean addStuedent(StudentDomain student);

    // 返回所有的学生数组数据
    public abstract StudentDomain[] findAllStudent();

    // 判断数据源数组是否存在数据
    public abstract StudentDomain[] getExistStudent();

    // 根据id删除
    public abstract void deleteStudentById(String id);

    // 根据id获取索引
    public abstract int getIndexById(String id);

    // 删除
    public abstract void updateStudent(String studentId, StudentDomain newSt);

}
