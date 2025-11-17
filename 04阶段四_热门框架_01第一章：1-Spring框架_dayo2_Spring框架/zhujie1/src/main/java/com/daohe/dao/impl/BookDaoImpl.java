package com.daohe.dao.impl;

import com.daohe.dao.BookDao;
import org.springframework.stereotype.Repository;

// 注解，Repository为dao层设计的注解字段(见名知意)，等同于Component
@Repository("bookDao")
public class BookDaoImpl implements BookDao {
    @Override
    public void save() {
        System.out.println("BookDao save ---");
    }
}
