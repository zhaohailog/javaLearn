package com.daohe.dao;

import com.daohe.domain.Book;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookDao {

    // 增
    @Insert("insert into ssm_book(type,name,desription) values (#{type},#{name},#{desription})")
    public int addBook(Book book);
    // 删
    @Delete("delete from ssm_book where id = #{ id }")
    public int deleteBookById(int id);
    // 改
    @Update("update ssm_book set type = #{type},name = #{name},desription = #{desription} where id = #{id}")
    public int updateBook(Book book);


    // 查
    @Select("select * from ssm_book where id = #{id}")
    public Book getBookById(@Param("id") int id);
    @Select("select * from ssm_book")
    public List<Book> getAllBooks();
}
