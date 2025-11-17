package com.gongchuang.dao.impl;

import com.gongchuang.dao.BookDao;

// BookDao实现类
public class BookDaoImpl implements BookDao {
    @Override
    public void save() {
        System.out.println("BookDao save~~~~~~");
    }

    // 通过配置文件，设置Bean的生命周期函数
    // 初始化，属性set后
    public void init() {
        System.out.println("BookDao init~~~~~~");
    }

    // Ioc容器销毁
    public void destroy() {
        System.out.println("BookDao destroy~~~~~~");
    }


}
