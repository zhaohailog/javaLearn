package com.daohe.service;

import com.daohe.domain.User;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserService {

    List<User> findAll();
    User findByUsername(String username);
    void save(User user);
    void update(User user);
    void deleteByUsername(String username);
}
