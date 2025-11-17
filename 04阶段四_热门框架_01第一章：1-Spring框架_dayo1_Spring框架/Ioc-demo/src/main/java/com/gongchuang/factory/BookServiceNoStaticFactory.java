package com.gongchuang.factory;

import com.gongchuang.service.BookService;
import com.gongchuang.service.impl.BookServiceImpl;

public class BookServiceNoStaticFactory {
    // 实例工厂
    public  BookService getBookService() {
        return new BookServiceImpl();
    }
}
