package com.gongchuang;

import com.gongchuang.service.BookService;
import com.gongchuang.service.impl.BookServiceImpl;

public class App {
    public static void main(String[] args) {
        // 普通方式的实现
        BookService bookService = new BookServiceImpl();
        bookService.save();
    }
}
