package com.gongchuang.service;

import com.gongchuang.mapper.UserMapper;
import com.gongchuang.pojo.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;

public class UserService {

    /**
     * 查询，根据账号和密码
     * @param username
     * @param password
     * @return
     * @throws IOException
     */
  public User findUserByUsernameAndPassword(String username, String password) throws IOException {
      String resource = "mybatis-config.xml";
      InputStream inputStream = Resources.getResourceAsStream(resource);
      SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
      // 2.获取SqlSession对象，加载sql语句
      SqlSession sqlSession = sqlSessionFactory.openSession();
      UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
      User user = userMapper.login(username, password);
      sqlSession.close();
      return user;
  }


    /**
     * 查询，是否存在,存在返回true,不存在就存在数据库中，并返回false
     * @param user
     * @return
     * @throws IOException
     */
    public boolean findUserWhetherExist(User user) throws IOException {
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 2.获取SqlSession对象，加载sql语句
        SqlSession sqlSession = sqlSessionFactory.openSession();
        UserMapper userMapper = sqlSession.getMapper(UserMapper.class);
        User users = userMapper.findByUsername(user.getUsername());
        if (users != null) {
            // 存在
        }else{
            // 不存在，将账号密码存到数据库
            userMapper.insert(user);
            sqlSession.commit(); // 提交事务
            sqlSession.close();
        }
        return users != null;
    }
}
