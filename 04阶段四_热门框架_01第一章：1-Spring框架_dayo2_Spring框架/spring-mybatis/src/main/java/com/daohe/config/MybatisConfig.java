package com.daohe.config;

import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.mapper.MapperScannerConfigurer;
import org.springframework.context.annotation.Bean;
import javax.sql.DataSource;

public class MybatisConfig {

    // Mybatis的SqlSessionFactory的Bean配置
    @Bean
    public SqlSessionFactoryBean sqlSessionFactoryBean(DataSource dataSource) {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        sqlSessionFactoryBean.setDataSource(dataSource); // 数据源
        sqlSessionFactoryBean.setTypeAliasesPackage("com.daohe"); // 别名
        return sqlSessionFactoryBean;
    }

    // Mapper映射的Bean配置（注意package为写Sql代码的路径）这个必须对应好，否则报错！！
    @Bean
    public MapperScannerConfigurer mapperScannerConfigurer(){
        MapperScannerConfigurer mapperScannerConfigurer = new MapperScannerConfigurer();
        mapperScannerConfigurer.setBasePackage("com.daohe.dao");
        return mapperScannerConfigurer;
    }
}
