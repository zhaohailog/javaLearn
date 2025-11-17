package com.gongchuang.factory;

import com.gongchuang.dao.BookDao;
import com.gongchuang.service.BookService;
import com.gongchuang.service.impl.BookServiceImpl;
import org.springframework.beans.factory.FactoryBean;

// Spring提供的实例工厂方法
// 实现Spring的一个接口
public class BookServiceFactoryBean implements FactoryBean<BookService> {
    private BookDao bookDao;

    public void setBookDao(BookDao bookDao) {
            this.bookDao = bookDao;
    }

    //    返回的是实例对象
    @Override
    public BookService getObject() throws Exception {
        BookServiceImpl bookService = new BookServiceImpl();
        bookService.setBookDao(bookDao);
        return bookService;
    }
//    实例对象字节码文件
    @Override
    public Class<?> getObjectType() {
        return BookService.class;
    }
//  是否是单例，true是。false不是  一般是
    @Override
    public boolean isSingleton() {
        return true;
    }
}
