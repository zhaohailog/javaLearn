package com.daohe;

import com.daohe.config.SpringConfig;
import com.daohe.domain.Book;
import com.daohe.service.BookService;
import com.daohe.service.impl.BookServiceImpl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;

// 业务层测试类 【测试有问题】
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = SpringConfig.class)
public class BookServiceTest {
    @Autowired
    private BookServiceImpl bookService;
    @Test
    public void findAll() {
        List<Book> allBooks = bookService.getAllBooks();
        System.out.println(allBooks);
    }
}
