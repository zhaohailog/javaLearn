package com.gongchuang;

import com.gongchuang.dao.BookDao;
import com.gongchuang.domain.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class MybatisPlusDemo1ApplicationTests {

    @Autowired
    private BookDao bookDao;

    @Test
    void testSave(){
        Book book = new Book();
        book.setName("Java实战");
        book.setType("java");
        book.setDesription("啊哈哈");
        bookDao.insert(book);
    }

    @Test
    void testGetAll() {

        List<Book> books = bookDao.selectList(null);
        System.out.println(books);

    }

}
