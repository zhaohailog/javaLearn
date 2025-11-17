package com.daohe.service.impl;

import com.daohe.dao.BookDao;
import com.daohe.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
// 注解，Service为业务层设计的注解字段(见名知意)，等同于Component
@Service("bookService")
public class BookServiceImpl implements BookService {
    @Autowired  // 依赖注入，自动装配，暴力反射（private也能）,因为暴力反射，入口（setter方法可以不用）
    @Qualifier("bookDao") // 等价于xml中的<Bean id="bookDao" ..... /> 中的id
    private BookDao bookDao;

   // 将BookDao对象注入到BookServiceImpl的属性bookDao上（new一个新对象）
//    public void setBookDao(BookDao bookDao) {
//        this.bookDao = bookDao;
//    }

    @Override
    public void save() {
        System.out.println("BookService save ---");
        bookDao.save();
    }
}
