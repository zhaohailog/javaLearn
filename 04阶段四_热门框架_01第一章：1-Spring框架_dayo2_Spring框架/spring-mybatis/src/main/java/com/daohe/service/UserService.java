package com.daohe.service;

import com.daohe.domain.User;

import java.util.List;

public interface UserService {

    public User findByUsername(String username); // 查
    public void save(User user); // 增
    public void deleteByUsername(String username); // 删
    public void update(User user); // 改
    public List<User> findAll(); // 查，所有的
}
