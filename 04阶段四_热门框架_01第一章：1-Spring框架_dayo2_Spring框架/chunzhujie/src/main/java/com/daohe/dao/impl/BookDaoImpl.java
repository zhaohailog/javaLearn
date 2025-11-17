package com.daohe.dao.impl;

import com.daohe.dao.BookDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

// 注解，Repository为dao层[数据层层]设计的注解字段(见名知意)，等同于Component
// Controller : 表现层


// Bean设置作用范围：
// 使用@Scope注解

// 设置Bean的生命周期：
// @PostConstruct : 初始化后
// @PreDestroy : Ioc容器销毁前

@Repository("bookDao")
@Scope("singleton") // 作用范围；singleton 单例模式; prototype 非单例
public class BookDaoImpl implements BookDao {
    @Value("山东") // 基本额数据（值类型）的依赖注入方式
    private String addre;
    @Value("${name}")  // 读取properties文件中的数据(依赖注入)
    private String name;
    @Override
    public void save() {
        System.out.println("BookDao save ---");
    }
    @PostConstruct
    public void init(){
        System.out.println("BookDao init ---");
    }
    @PreDestroy
    public void destroy(){
        System.out.println("BookDao destroy ---" + addre + name);
    }
}
