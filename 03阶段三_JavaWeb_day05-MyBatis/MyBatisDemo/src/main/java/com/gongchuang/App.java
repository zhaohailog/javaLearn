package com.gongchuang;

import com.gongchuang.mapper.UserMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.InputStream;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws Exception {
        // 1.加载Mybatis核心配置文件，设置mysql驱动和连接
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 2.获取SqlSession对象，加载sql语句
        SqlSession sqlSession = sqlSessionFactory.openSession();
        // 3.获取最终数据库装载数据List
//        List<User> userList = sqlSession.selectList("test.selectUser");
        // mapper代理方式
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        List<User> users = mapper.selectAll();
        System.out.println(users);
        // 4.释放资源
        sqlSession.close();
    }
}
