package com.gongchuang.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.gongchuang.pojo.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author 赵海龙
 * @since 2025-08-06
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

}
