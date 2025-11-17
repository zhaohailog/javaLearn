package com.gongchuang.dao.impl;

import com.gongchuang.dao.UserDao;

public class UserDaoImpl implements UserDao {
    // 依赖注入，setter,普通类型
    private Integer connnectionCount;
    private String connnectionUrl;

    public UserDaoImpl(String connnectionUrl) {
    }

    @Override
    public void save() {
        System.out.println("UserDao save" + connnectionUrl + connnectionCount);
    }

    public void setConnnectionCount(String connnectionCount) {
    }
}
