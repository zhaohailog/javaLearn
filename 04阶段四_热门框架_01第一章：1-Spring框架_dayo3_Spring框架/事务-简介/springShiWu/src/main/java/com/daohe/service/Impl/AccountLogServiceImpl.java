package com.daohe.service.Impl;

import com.daohe.dao.AccountLog;
import com.daohe.service.AccountLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountLogServiceImpl implements AccountLogService {

    @Autowired
    private AccountLog accountLog;
    @Override
    public void insertAccountLog(String info, String createTime) {
        accountLog.insertAccountLog(info,createTime);
    }
}
