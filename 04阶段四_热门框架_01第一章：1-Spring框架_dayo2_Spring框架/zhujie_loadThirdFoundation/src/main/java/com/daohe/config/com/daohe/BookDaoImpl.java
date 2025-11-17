package com.daohe.config.com.daohe;

import org.springframework.stereotype.Repository;

@Repository
public class BookDaoImpl implements BookDao {
    @Override
    public void save() {

        System.out.println("bookDao save");
    }
}
