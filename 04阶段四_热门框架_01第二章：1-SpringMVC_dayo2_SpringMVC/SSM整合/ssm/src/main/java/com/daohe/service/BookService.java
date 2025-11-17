package com.daohe.service;

import com.daohe.domain.Book;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;
@Transactional(rollbackFor = { IOException.class},propagation = Propagation.REQUIRES_NEW)
public interface BookService {
    // 增
    public boolean addBook(Book book);
    // 删
    public boolean deleteBookById(int id);
    // 改
    public boolean updateBook(Book book);


    // 查
    public Book getBookById(int id);
    public List<Book> getAllBooks();
}
