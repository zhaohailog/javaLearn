package com.daohe.service;

import com.daohe.dao.BaseStudentDao;
import com.daohe.dao.OtherStudentDao;
import com.daohe.dao.StudentDao;
import com.daohe.domain.StudentDomain;
import com.daohe.factory.StudentDaoFactory;

// 业务逻辑处理
public class StudentService {
    //    private StudentDao studentDao = new StudentDao(); // 数组
//    private OtherStudentDao studentDao = new OtherStudentDao(); // 集合 ArrayList<>
    // 工厂类创建（多态，解耦合）
    private BaseStudentDao studentDao = StudentDaoFactory.getStudentDao(); // 集合 ArrayList<>

    public boolean addStudent(StudentDomain student) {

        return studentDao.addStuedent(student);
    }

    // 判断学生是否重复
    public boolean isExist(String id) {
        // 标记符号
        boolean isExist = false; // 默认不存在
        // 获取数据

        StudentDomain[] students = studentDao.findAllStudent();
        System.out.println("数据源的个数：" + students.length);
        for (int i = 0; i < students.length; i++) {
            StudentDomain student = students[i];
            if (student != null && id.equals(student.getId())) {
                isExist = true;
                break;
            }
        }
        return isExist;
    }

    // 返回存储数据的数据
    public StudentDomain[] getStudents() {

        return studentDao.getExistStudent();

    }

    // 让数据类删除
    public void deleteStudent(String id) {

        studentDao.deleteStudentById(id);
    }

    // 更新
    public void updateStudent(String studentId, StudentDomain newSt) {
        studentDao.updateStudent(studentId, newSt);
    }
}
