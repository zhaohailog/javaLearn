package com.gongchuang.dao;



import com.gongchuang.domain.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;




@Mapper  // 数据层dao的映射关系
public interface BookDao {
    @Select("select * from ssm_book where id = #{id}")
    public Book getBookById(@Param("id") Integer id);
}
