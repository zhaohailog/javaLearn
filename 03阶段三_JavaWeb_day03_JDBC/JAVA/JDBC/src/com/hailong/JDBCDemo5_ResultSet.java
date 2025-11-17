package com.hailong;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

// ResultSet 结果集对象
public class JDBCDemo5_ResultSet {
    public static void main(String[] args) throws Exception {
        // JDBC(Java DataBase Connectivity): 利用java代码来控制数据库的一套API

        // 1.注册驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 2.获取连接
        Connection connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/db1", "root", "1475774058");
        // 3.定义sql
        String sql = "select * from account";
        // 4.获取执行sql对象
        Statement statement = connection.createStatement();
        // 5.执行sql
        ResultSet resultSet = statement.executeQuery(sql);
        // 6.while循环获取查询数据
        // next() : 返回bool，是否有效。
        while (resultSet.next()) {
//            int id = resultSet.getInt("id"); // 根据列名获取当前行数据
            int id = resultSet.getInt(1); // 根据索引获取（索引从1开始）
//            String name = resultSet.getString("name");
            String name = resultSet.getString(2);

//            double money = resultSet.getDouble("money");
            double money = resultSet.getDouble(3);

            System.out.println(id + "\t" + name + "\t" + money);
            System.out.println("-------------------");
        }
    }
}
