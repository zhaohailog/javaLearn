package com.daohe.factory;

import com.daohe.dao.BaseStudentDao;
import com.daohe.dao.OtherStudentDao;
import com.daohe.dao.StudentDao;

// 工厂类，创建StudentDao对象
public class StudentDaoFactory {
    public static BaseStudentDao getStudentDao() {
        return new OtherStudentDao();
    }
}
