package com.gongchuang;

import com.gongchuang.factory.BookServiceNoStaticFactory;
import com.gongchuang.service.BookService;
import com.gongchuang.service.impl.BookServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App2 {
    public static void main(String[] args) {
// 实例工厂
//        BookServiceNoStaticFactory bookServiceNoStaticFactory = new BookServiceNoStaticFactory();
//        BookService bookService1 = bookServiceNoStaticFactory.getBookService();
//        bookService1.save();


        // 通过Spring的Ioc,进行解耦配置
        // 创建对象
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        // 注册销毁钩子(可以监听到Ioc容器销毁)，一般的来说，用close比较暴力
//        context.registerShutdownHook();


        // 获取对应的Bean对象[通过配置文件中的id属性]（强转）
//        BookServiceImpl bookService = (BookServiceImpl) context.getBean("bookService");
//        工厂方式创建的Bean对象
//        BookServiceImpl bookService = (BookServiceImpl) context.getBean("bookService1");
//        Spring方式，实例工厂
        BookService bookService = (BookService) context.getBean("bookServiceFactoryBean");

        // 实现类的接口的方法进行实现
        bookService.save();


        // 暴力停止Ioc容器
        context.close();
    }
}
