package com.daohe.dao;

import com.daohe.domain.Account;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

@Repository
public interface AccoutDao {
    @Update("update springAccount set money = money - #{money} where name = #{name}")
    public void updateDelteMoneyAccout(Account account);


    @Update("update springAccount set money = money + #{money} where name = #{name}")
    public void updateAddMoneyAccout(Account account);
}
