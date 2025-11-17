package com.gongchuang.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gongchuang.domain.Book;
import org.apache.ibatis.annotations.Mapper;


// ... extends BaseMapper<Book>   Mybatis-Plus核心！！
@Mapper
public interface BookDao extends BaseMapper<Book> {
}
