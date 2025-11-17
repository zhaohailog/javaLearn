package com.gongchuang;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;



@Mapper
// extends BaseMapper<MyBook> MP核心！！！！
public interface BookDao extends BaseMapper<MyBook> {
}
