package com.daohe.service.impl;

import com.daohe.dao.DataDao;
import com.daohe.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DataServiceImpl implements DataService {
    @Autowired
    private DataDao dataDao;
    @Override
    public boolean isRealPassword(String password) {
        return dataDao.isRealPassword(password);
    }
}
