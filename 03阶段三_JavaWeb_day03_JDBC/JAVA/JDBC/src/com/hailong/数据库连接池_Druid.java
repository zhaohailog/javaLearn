package com.hailong;


import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.FileInputStream;
import java.sql.Connection;
import java.util.Properties;

public class 数据库连接池_Druid {
    public static void main(String[] args) throws Exception {
        // 1.导入数据库连接池的jar包
        // 2.配置文件
        // 3.加载配置文件
        Properties properties = new Properties();
        properties.load(new FileInputStream("./src/druid.properties"));
        // 4.获取数据库连接池的对象
        DataSource dataSource = DruidDataSourceFactory.createDataSource(properties);
        // 5.通过数据库连接池对象获取连接connection
        Connection connection = dataSource.getConnection();
    }
}
