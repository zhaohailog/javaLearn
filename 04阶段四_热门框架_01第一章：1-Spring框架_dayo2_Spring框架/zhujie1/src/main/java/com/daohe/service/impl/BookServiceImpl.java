package com.daohe.service.impl;

import com.daohe.dao.BookDao;
import com.daohe.service.BookService;
import org.springframework.stereotype.Service;
// 注解，Service为业务层设计的注解字段(见名知意)，等同于Component
@Service("bookService")
public class BookServiceImpl implements BookService {
    private BookDao bookDao;

    public void setBookDao(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    @Override
    public void save() {
        System.out.println("BookService save ---");
        bookDao.save();
    }
}
