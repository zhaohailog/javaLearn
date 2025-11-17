package com.gongchuang.factory;

import com.gongchuang.service.BookService;
import com.gongchuang.service.impl.BookServiceImpl;
// 工厂方法创建实现类  （解耦合）
public class BookServiceFactory {
    public static BookService getBookService(){
        System.out.println("BookServiceFactory setup -------------");
        return new BookServiceImpl();
    }
}
