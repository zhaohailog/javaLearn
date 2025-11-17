package com.daohe;

import com.daohe.config.SpringConfig;
import com.daohe.dao.BookDao;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        System.out.println("返回值：" + context.getBean(BookDao.class).test(666));
    }
}
