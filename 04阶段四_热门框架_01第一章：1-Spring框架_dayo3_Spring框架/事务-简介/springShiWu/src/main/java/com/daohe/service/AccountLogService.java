package com.daohe.service;


import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.io.IOException;

public interface AccountLogService {

    // timeout：事务超时，-1用不超时
    // readonly:是否是只读事务 默认读写
    // rollbackFor: 回滚异常设置。默认只有运行时的两个和error自动回滚。否则要设置
    // propagation：事务配置（枚举），REQUIRES_NEW（新的事务，不跟别的混在一起了）
    @Transactional(timeout = -1, readOnly = false, rollbackFor = {IOException.class} ,propagation = Propagation.REQUIRES_NEW)
    public void insertAccountLog(String info, String createTime);

}
