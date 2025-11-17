package com.daohe.dao.impl;

import com.daohe.dao.DataDao;
import org.springframework.stereotype.Repository;

@Repository
public class DataDaoImpl implements DataDao {
    @Override
    public boolean isRealPassword(String password) {
        return password.equals("123456");
    }
}
