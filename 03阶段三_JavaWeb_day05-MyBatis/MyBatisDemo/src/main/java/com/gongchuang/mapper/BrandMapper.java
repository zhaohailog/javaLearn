package com.gongchuang.mapper;


import com.gongchuang.pojo.Brand;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

// mapper的接口  抽象方法为UserMapper.xml的id(唯一标识)
public interface BrandMapper {
    List<Brand> selectAll(); // 查询所有数据

    // 注解写sql(简单的sql方式，如果是复杂的，还是用xml方式)
    @Select("select * from where id = #{id};")
    Brand selectById(int id); // 根据id查询某条数据

    // 多条件查询，参数方式
    // 1.注解方式
    //List<Brand> selectByCondition(@Param("status") int status, @Param("name") String name, @Param("companyName") String companyName);
    // 2。Map集合方式
    // List<Brand> selectByCondition(Map map); // 多条件查询
    // 3。实体类方式（实际开发用这个方式）
    List<Brand> selectByCondition(Brand brand); // 多条件查询


    // 单条件-动态查询
    List<Brand> selectByConditionSingle(Brand brand);

    // 添加数据 增
    void addBrand(Brand brand);


    // 改，修改数据
    int updateBrand(Brand brand);

    // 删，删一个
    void deleteBrand(int id);

    // 删，批量删除(数组)
    void deleteByIds(int[] ids);
}
