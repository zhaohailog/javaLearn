package com.daohe;

import com.daohe.config.SpringConfig;
import com.daohe.dao.BookDao;
import com.daohe.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        // 纯注解方式，获取核心类
        // AnnotationConfigApplicationContext
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        BookDao bookDao = context.getBean("bookDao",BookDao.class);
        System.out.println(bookDao);

        BookService bookService = (BookService)context.getBean("bookService");
        System.out.println(bookService);

        bookService.save();

        context.registerShutdownHook();

    }
}
