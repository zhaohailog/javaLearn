package com.daohe.service;
import com.daohe.domain.Account;
import org.springframework.transaction.annotation.Transactional;

public interface AccountService {

    /**
     * 转账
     * @param outAccount 转出账户
     * @param inAccount 转入账户
     * @param info 转账记录
     * @param createTime 转账的时间
     */
    @Transactional // 事务管理  同时提交（commit）或者回滚(rollback)
    public void transMoney(Account outAccount, Account inAccount,String info, String createTime);
}
