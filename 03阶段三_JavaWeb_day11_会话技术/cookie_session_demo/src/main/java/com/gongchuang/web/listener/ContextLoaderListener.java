package com.gongchuang.web.listener;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

/**
 *
 * Listener: JavaWeb中三大组件之一（Servlet,Filter,Listener）；
 * 监听： Application,Session,Request三个创建、销毁，以及属性的增删改；
 * 一般来说，通常是Application的常用，在Spring框架中在App创建后，进行初始化（ContextLoaderListener）
 */
@WebListener
public class ContextLoaderListener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("ContextLoaderListener contextInitialized---------");
    }
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("ContextLoaderListener contextDestroyed---------");
    }
}
