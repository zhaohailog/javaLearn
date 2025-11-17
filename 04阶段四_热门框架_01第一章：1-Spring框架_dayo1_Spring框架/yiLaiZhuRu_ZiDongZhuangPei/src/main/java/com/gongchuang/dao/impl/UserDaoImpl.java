package com.gongchuang.dao.impl;

import com.gongchuang.dao.UserDao;

public class UserDaoImpl implements UserDao {
    @Override
    public void save() {
        System.out.println("UserDao Save ~~~~~~~~");
    }
}
