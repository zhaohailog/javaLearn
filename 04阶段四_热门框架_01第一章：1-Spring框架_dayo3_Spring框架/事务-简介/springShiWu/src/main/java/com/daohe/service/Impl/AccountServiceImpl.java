package com.daohe.service.Impl;

import com.daohe.dao.AccoutDao;
import com.daohe.domain.Account;
import com.daohe.service.AccountLogService;
import com.daohe.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {
    @Autowired
    private AccoutDao accoutDao;

    @Autowired
    private AccountLogService accountLogService;

    @Override
    public void transMoney(Account outAccount, Account inAccount, String info, String createTime) {

        try {
            accoutDao.updateAddMoneyAccout(inAccount);
            accoutDao.updateDelteMoneyAccout(outAccount);
        } finally {
            accountLogService.insertAccountLog(info,createTime);
        }
    }
}
