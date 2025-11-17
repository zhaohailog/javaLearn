package com.gongchuang;

import com.gongchuang.mapper.BrandMapper;
import com.gongchuang.pojo.Brand;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.InputStream;
import java.util.List;

public class MyBatisTest {
    // 查询所有表数据
    @Test
    public void mybatisTest() throws Exception {

        // 1.获取SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 3.获取mapper
        BrandMapper sqlSessionMapper = (BrandMapper) sqlSession.getMapper(BrandMapper.class);
        // 4.执行mapper接口方法
        List<Brand> brands = sqlSessionMapper.selectAll();
        System.out.println(brands);
        // 5.释放资源
        sqlSession.close();
    }



    // 根据id查询某条数据
    @Test
    public void mybatisselectById() throws Exception {

        // 前端应用传来的id
        int id = 2;

        // 1.获取SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 3.获取mapper
        BrandMapper sqlSessionMapper = (BrandMapper) sqlSession.getMapper(BrandMapper.class);
        // 4.执行mapper接口方法
        Brand brand = sqlSessionMapper.selectById(id);
        System.out.println(brand);
        // 5.释放资源
        sqlSession.close();
    }


    // 多条件查询
    @Test
    public void mybatisTestSelectByCondition() throws Exception {

        // 前端应用传来的
        int status = 1;
        String name = "华为";
        String companyName = "华为";
        // 模糊查询，处理
        name = "%" + name + "%";

        companyName = "%" + companyName + "%";
        Brand brand = new Brand();
        brand.setStatus(status);
//        brand.setName(name);
        brand.setCompanyName(companyName);

        // 1.获取SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 3.获取mapper
        BrandMapper sqlSessionMapper = (BrandMapper) sqlSession.getMapper(BrandMapper.class);
        // 4.执行mapper接口方法
        List<Brand> brands = sqlSessionMapper.selectByCondition(brand);
        System.out.println(brands);
        // 5.释放资源
        sqlSession.close();
    }



    // 单条件 - 动态查询
    @Test
    public void mybatisTestSelectByConditionSingle() throws Exception {

        // 前端应用传来的
        int status = 1;
        String name = "华为";
        String companyName = "华为";
        // 模糊查询，处理
        name = "%" + name + "%";

        companyName = "%" + companyName + "%";
        Brand brand = new Brand();
//        brand.setStatus(status);
//        brand.setName(name);
        brand.setCompanyName(companyName);

        // 1.获取SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession();

        // 3.获取mapper
        BrandMapper sqlSessionMapper = (BrandMapper) sqlSession.getMapper(BrandMapper.class);
        // 4.执行mapper接口方法
        List<Brand> brands = sqlSessionMapper.selectByConditionSingle(brand);
        System.out.println(brands);
        // 5.释放资源
        sqlSession.close();
    }



    // 增加数据
    @Test
    public void mybatisTestadd() throws Exception {

        // 前端应用传来的
        int status = 1;
        int orderid = 3;

        String name = "菠萝手机";
        String companyName = "菠萝公司";
        String description = "美国有苹果，中国有菠萝";
        // 模糊查询，处理
      //  name = "%" + name + "%";
      //  companyName = "%" + companyName + "%";

        Brand brand = new Brand();
        brand.setStatus(status);
        brand.setName(name);
        brand.setCompanyName(companyName);
        brand.setDescrption(description);
        brand.setOrderid(orderid);

        // 1.获取SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        // 3.获取mapper
        BrandMapper sqlSessionMapper = (BrandMapper) sqlSession.getMapper(BrandMapper.class);
        // 4.执行mapper接口方法
       sqlSessionMapper.addBrand(brand); // 添加数据
        // 5.释放资源
        sqlSession.close();
    }




    // 增加数据, 主键返回
    @Test
    public void mybatisTestaddAndGetKey() throws Exception {

        // 前端应用传来的
        int status = 1;
        int orderid = 3;

        String name = "菠萝手机";
        String companyName = "菠萝公司";
        String description = "美国有苹果，中国有菠萝";
        // 模糊查询，处理
        //  name = "%" + name + "%";
        //  companyName = "%" + companyName + "%";

        Brand brand = new Brand();
        brand.setStatus(status);
        brand.setName(name);
        brand.setCompanyName(companyName);
        brand.setDescrption(description);
        brand.setOrderid(orderid);

        // 1.获取SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        // 3.获取mapper
        BrandMapper sqlSessionMapper = (BrandMapper) sqlSession.getMapper(BrandMapper.class);
        // 4.执行mapper接口方法
        sqlSessionMapper.addBrand(brand); // 添加数据
        Integer id = brand.getId(); // 获取主键
        System.out.println("主键id:" + id);
        // 5.释放资源
        sqlSession.close();
    }


    // 改，修改所有数据，根据id
    @Test
    public void mybatisTestUpdate() throws Exception {

        // 前端应用传来的
        int status = 1;
        int orderid = 3;
        int id = 5;

        String name = "菠萝手机";
        String companyName = "菠萝公司";
        String description = "美国有苹果，中国有菠萝,啊哈哈";
        // 模糊查询，处理
        //  name = "%" + name + "%";
        //  companyName = "%" + companyName + "%";

        Brand brand = new Brand();
        brand.setStatus(status);
        brand.setName(name);
        brand.setCompanyName(companyName);
        brand.setDescrption(description);
        brand.setOrderid(orderid);
        brand.setId(id);
        // 1.获取SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        // 3.获取mapper
        BrandMapper sqlSessionMapper = (BrandMapper) sqlSession.getMapper(BrandMapper.class);
        // 4.执行mapper接口方法
        int i = sqlSessionMapper.updateBrand(brand);
        System.out.println(i);
        // 5.释放资源
        sqlSession.close();
    }

    // 删，删除一个，根据id
    @Test
    public void mybatisTestDeleteOne() throws Exception {

        // 前端应用传来
        int id = 4;


        // 1.获取SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        // 3.获取mapper
        BrandMapper sqlSessionMapper = (BrandMapper) sqlSession.getMapper(BrandMapper.class);
        // 4.执行mapper接口方法
        // 删除一个
        sqlSessionMapper.deleteBrand(id);
        // 5.释放资源
        sqlSession.close();
    }

    // 删，删除多个个，根据ids
    @Test
    public void mybatisTestDeleteMore() throws Exception {

        // 前端应用传来
        int[] ids = {2,3};


        // 1.获取SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);

        // 2.获取SqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession(true);

        // 3.获取mapper
        BrandMapper sqlSessionMapper = (BrandMapper) sqlSession.getMapper(BrandMapper.class);
        // 4.执行mapper接口方法
        // 删除多个
        sqlSessionMapper.deleteByIds(ids);
        // 5.释放资源
        sqlSession.close();

    }
}
