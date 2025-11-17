package com.daohe.service.impl;

import com.daohe.dao.UserDao;
import com.daohe.domain.User;
import com.daohe.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service("userService")
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDao userDao;

    // 查！（根据用户名）
    @Override
    public User findByUsername(String username) {
        return userDao.findByUsername(username);
    }
    // 增！
    @Override
    public void save(User user) {
        userDao.insert(user);

    }

    // 删！
    @Override
    public void deleteByUsername(String username) {
        userDao.deleteByUsername(username);
    }

    // 改！
    @Override
    public void update(User user) {
        userDao.updateByUser(user);
    }

    // 查！（所有）
    @Override
    public List<User> findAll() {
        return userDao.findAll();
    }


}
