package com.daohe.dao;

import com.daohe.domain.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface UserDao {

    // 查（所有数据）
    @Select("select * from table_user")
    List<User> findAll();

    // 查（根据用户名）
    @Select("select * from table_user where username = #{username}")
    User findByUsername(String username);


    // 增
    @Insert("insert into table_user(password,username) values(#{password},#{username}) ")
    void save(User user);


    // 删
    @Delete("delete from table_user where username = #{username}")
    void deleteByUsername(String username);

    // 改
    @Update("update table_user set username = #{username},password = #{password} where username = #{username}")
    void update(User user);
}
