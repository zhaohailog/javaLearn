package com.gongchuang.service;

import com.gongchuang.mapper.BrandMapper;
import com.gongchuang.pojo.Brand;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class BrandService {

    /**
     * 数据库查询，产品表所有数据
     * @return 所有产品数据
     *
     */
    public List<Brand> selectAll() throws Exception {
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 2.获取SqlSession对象，加载sql语句
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
        List<Brand> brands = mapper.selectAll(); // 查询数据库
        sqlSession.close();
        return brands;

    }

    /**
     * 添加
     * @param brand
     * @throws Exception
     */
   public void add(Brand brand) throws Exception {
       String resource = "mybatis-config.xml";
       InputStream inputStream = Resources.getResourceAsStream(resource);
       SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
       // 2.获取SqlSession对象，加载sql语句
       SqlSession sqlSession = sqlSessionFactory.openSession();
       BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
       mapper.add(brand); // 添加
       sqlSession.commit(); // 增删改，要提交事务
       sqlSession.close();
   }

    /**
     * 根据id查询产品
     * @return 产品
     *
     */
    public Brand selectById(int id) throws Exception {
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 2.获取SqlSession对象，加载sql语句
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
        Brand brand = mapper.selectById(id);
        sqlSession.close();
        return brand;

    }




    /**
     * 更新
     * @param brand
     * @throws Exception
     */
    public void update(Brand brand) throws Exception {
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        // 2.获取SqlSession对象，加载sql语句
        SqlSession sqlSession = sqlSessionFactory.openSession();
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
        mapper.update(brand); // 更新
        sqlSession.commit(); // 增删改，要提交事务
        sqlSession.close();
    }
}
