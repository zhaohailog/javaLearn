package com.daohe.dao.impl;

import com.daohe.dao.BookDao;
import org.springframework.stereotype.Repository;

@Repository
public class BookDaoImpl implements BookDao {
    @Override
    public String test(int id) {
        System.out.println("参数：" + id);
        return "啊哈哈";
    }
}
