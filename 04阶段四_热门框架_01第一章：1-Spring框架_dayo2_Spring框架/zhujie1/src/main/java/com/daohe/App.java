package com.daohe;

import com.daohe.dao.BookDao;
import com.daohe.service.BookService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        BookDao bookDao = context.getBean("bookDao", BookDao.class);
        System.out.println(bookDao);

        BookService bookService = context.getBean("bookService", BookService.class);
        System.out.println(bookService);

        bookService.save();

    }
}
