package com.gongchuang.mapper;

import com.gongchuang.User;
import com.gongchuang.pojo.Brand;

import java.util.List;
// mapper的接口  抽象方法为UserMapper.xml的id(唯一标识)
public interface UserMapper {
    List<User> selectAll(); // 方法名，参数类型，返回值类型，必须和数据库的查询对应
    Brand selectById(int id);
}
