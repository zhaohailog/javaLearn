package com.gongchuang.service.impl;

import com.gongchuang.pojo.User;
import com.gongchuang.dao.UserMapper;
import com.gongchuang.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 赵海龙
 * @since 2025-08-07
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

}
