package com.daohe.service.impl;

import com.daohe.dao.BookDao;
import com.daohe.domain.Book;
import com.daohe.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
@Service

public class BookServiceImpl implements BookService {
    @Autowired
    private BookDao bookDao;
    @Override
    public boolean addBook(Book book) {
        return bookDao.addBook(book) > 0;
    }

    @Override
    public boolean deleteBookById(int id) {
        return bookDao.deleteBookById(id) > 0;
    }

    @Override
    public boolean updateBook(Book book) {
        return bookDao.updateBook(book) > 0;
    }

    @Override
    public Book getBookById(int id) {
        return bookDao.getBookById(id);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookDao.getAllBooks();
    }
}
