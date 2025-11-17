package com.hailong;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class JDBCDemo3_Connect {
    public static void main(String[] args) throws Exception {
        // JDBC(Java DataBase Connectivity): 利用java代码来控制数据库的一套API
        /*Connect 详解
         *  Connect的作用：
         *   1.获取连接对象(createStatement, prepareStatement)
         *   2.管理事务（利用try catch方法来rollback()）
         * */

        // 1.注册驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 2.获取连接
        Connection connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/db1", "root", "1475774058");

        // 4.获取执行sql对象
        Statement statement = connection.createStatement();
        try {
            // 开启事务
            connection.setAutoCommit(false);
            // 3.定义Sql
            String sql = "update account set money = 2000 where id = 1";
            // 5.执行sql
            int i = statement.executeUpdate(sql);
            // 6.处理执行结果
            System.out.println(i);
            // 3.定义Sql
            String sql1 = "update account set money = 2000 where id = 1";
            // 5.执行sql
            int i1 = statement.executeUpdate(sql1);
            // 6.处理执行结果
            System.out.println(i1);
            // 提交事务
            connection.commit();
        } catch (Exception e) {
            // 回滚事务
            connection.rollback();
            throw new RuntimeException(e);
        }
        // 7.释放资源
        statement.close();
        connection.close();
    }
}
