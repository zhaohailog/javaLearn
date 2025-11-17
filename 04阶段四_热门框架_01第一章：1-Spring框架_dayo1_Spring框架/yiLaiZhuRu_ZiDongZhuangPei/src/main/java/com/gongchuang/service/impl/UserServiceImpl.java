package com.gongchuang.service.impl;

import com.gongchuang.dao.UserDao;
import com.gongchuang.service.UserService;

public class UserServiceImpl implements UserService {

    // 引用类型
    UserDao userDao;

    // setter方法，给Spring-context的自动装配（autoWrite = byType）使用
    public void setUserDao(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void save() {
        System.out.println("UserService save ~~~~");
        userDao.save();
    }
}
