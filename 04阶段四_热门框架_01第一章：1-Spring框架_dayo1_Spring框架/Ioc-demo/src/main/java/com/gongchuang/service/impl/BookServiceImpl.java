package com.gongchuang.service.impl;

import com.gongchuang.dao.BookDao;
import com.gongchuang.dao.UserDao;
import com.gongchuang.dao.impl.BookDaoImpl;
import com.gongchuang.dao.impl.UserDaoImpl;
import com.gongchuang.service.BookService;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class BookServiceImpl implements BookService, InitializingBean, DisposableBean {
    // 解耦合，对象通过xml配置（DI）
private BookDao bookDao;// = new BookDaoImpl();
    private UserDao userDao;
    // Ioc管理的对象，如果不是静态工厂的，就是这种调用默认的无参的构造方法
    // 而且是反射的方式 private也可访问
    public BookServiceImpl() {
    }

    // 依赖注入 -> 构造方法 -> 引用类型 （Spring建议的方式）
    public BookServiceImpl(UserDaoImpl userDao) {
        this.userDao = userDao;
    }

    @Override
    public void save() {
        System.out.println("BookService save----");
        bookDao.save();
        userDao.save();
    }
    // set方法，dao对象，通过配置传入（DI）
    public void setBookDao(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    public void setUserDao(UserDao userDao) {
                this.userDao = userDao;
    }

    //    set后的Bean生命周期方法
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("BookService afterPropertiesSet----");
    }
    // Ioc容器销毁前的方法
    @Override
    public void destroy() throws Exception {
        System.out.println("BookService destroy----");
    }
}
