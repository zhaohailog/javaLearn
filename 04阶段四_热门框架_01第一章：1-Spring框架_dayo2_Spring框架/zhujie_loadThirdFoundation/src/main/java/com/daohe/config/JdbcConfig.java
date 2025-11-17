package com.daohe.config;

import com.alibaba.druid.pool.DruidDataSource;
import com.daohe.config.com.daohe.BookDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import javax.sql.DataSource;

public class JdbcConfig {
    // 基本类型依赖注入
    @Value("com.mysql.jdbc.Driver")
    private String driverClassName;
    @Value("jdbc:mysql://localhost:3306/db1?useSSL=false&amp;allowPublicKeyRetrieval=true&amp;serverTimezone=UTC")
    private String url;
    @Value("root")
    private String username;
    @Value("1475774058")
    private String password;

    @Bean // 声明Bean的方式
    // 通过形参的形式进行引用类型Bean的依赖注入
    public DataSource dataSource(BookDao bookDao) {
        System.out.println(bookDao);
        DruidDataSource dataSource = new DruidDataSource();
        dataSource.setDriverClassName(driverClassName);
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);
        return dataSource;

    }
}
