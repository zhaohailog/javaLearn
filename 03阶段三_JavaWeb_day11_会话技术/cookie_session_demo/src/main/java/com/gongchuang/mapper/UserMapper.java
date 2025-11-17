package com.gongchuang.mapper;

import com.gongchuang.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface UserMapper {
    // 查询，根据姓名和密码，从数据库查询
    @Select("select * from table_user where username = #{ username } and password = #{ password }")
    User login(@Param("username") String username,@Param("password") String password);


    // 查询，根据用户名
    @Select("select * from table_user where username = #{ username }")
    User findByUsername(@Param("username") String username);


    // 添加,mybatis会进行解构  传一个model对象即可
    @Insert("insert into table_user (username,password) values (#{username},#{password})")
    void insert(User user);

}
