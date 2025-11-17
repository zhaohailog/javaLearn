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

  // 查询所有品牌
  public List<Brand> findAll() throws IOException {
      String resource = "mybatis-config.xml";
      InputStream inputStream = Resources.getResourceAsStream(resource);
      SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
      // 2.获取SqlSession对象，加载sql语句
      SqlSession sqlSession = sqlSessionFactory.openSession();
      BrandMapper brandMapper = sqlSession.getMapper(BrandMapper.class);
      List<Brand> brands = brandMapper.selectAll();
      sqlSession.close();
      return brands;
  }
}
