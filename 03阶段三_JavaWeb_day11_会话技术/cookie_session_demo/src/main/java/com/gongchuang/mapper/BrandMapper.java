package com.gongchuang.mapper;

import com.gongchuang.pojo.Brand;
import org.apache.ibatis.annotations.*;
import java.util.List;

public interface BrandMapper {
// 查询所有
@Select("select  * from tb_brand")
    @ResultMap("brandResultMap")
    List<Brand> selectAll();

}
