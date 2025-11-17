package com.hailong;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBCDemo2_DriverManager {
    public static void main(String[] args) throws Exception {
        // JDBC(Java DataBase Connectivity): 利用java代码来控制数据库的一套API

        // 1.注册驱动  5.18以上可以省略注册驱动 jar包中自动加载DriverManager类，类中有static{}自动注册
//        Class.forName("com.mysql.cj.jdbc.Driver");
        // 2.获取连接
//        Connection connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/db1", "root", "1475774058");
        // 如果是本机，端口号是3306，可以省略写法 ///
        // jdbc:mysql 协议
        Connection connection = DriverManager.getConnection("jdbc:mysql:///db1", "root", "1475774058");

        // 3.定义Sql
        String sql = "update account set money = 2000 where id = 1";
        // 4.获取执行sql对象
        Statement statement = connection.createStatement();
        // 5.执行sql
        int i = statement.executeUpdate(sql);
        // 6.处理执行结果
        System.out.println(i);
        // 7.释放资源
        statement.close();
        connection.close();
    }
}
