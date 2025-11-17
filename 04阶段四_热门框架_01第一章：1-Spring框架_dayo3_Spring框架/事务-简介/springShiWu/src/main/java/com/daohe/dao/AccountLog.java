package com.daohe.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
// 记录转账日志的，无论成功还是失败，必须记录
@Repository
public interface AccountLog {

@Insert("insert into accountLog(info,createTime) values(#{info},#{createTime})")
public void insertAccountLog(@Param("info") String info,@Param("createTime") String createTime);
}
