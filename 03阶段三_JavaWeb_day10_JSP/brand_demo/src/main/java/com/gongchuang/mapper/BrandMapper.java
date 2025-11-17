package com.gongchuang.mapper;


import com.gongchuang.pojo.Brand;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

// mapper的接口  抽象方法为UserMapper.xml的id(唯一标识)
public interface BrandMapper {
    @Select("select * from tb_brand")
    @ResultMap("brandResultMap")
    List<Brand> selectAll(); // 查询所有数据


    @Insert("insert into tb_brand values (null, #{name},#{companyName},#{orderid},#{descrption},#{status})")
    void add(Brand brand); // 从jsp网页添加数据到数据库


    // 根据id查询数据库
    @Select("select * from tb_brand where id = #{id}")
    @ResultMap("brandResultMap")
    Brand selectById(int id);




    // 根据id更新数据库中数据
    @Update("update tb_brand set brand_name = #{name},company_name = #{companyName},ordered = #{orderid},description = #{descrption},status = #{status} where id = #{id}")
    void update(Brand brand);
}
