package com.hailong;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;


// DDL: create(增) drop(删) alter(改) ---数据库 表
// DML: insert into(增) delete form(删) update(改) ---  表中
// DQL: select(查)  --- 表中
// DCL: 数据的权限和安全配置
public class JDBCDemo4_Statement {

    // Statement详解
    // executeUpdate():DDL、DML的数据操作
    public static void main(String[] args) throws Exception {
        ddlStatement();
    }

    // DDL
    public static void ddlStatement() throws Exception {
        // JDBC(Java DataBase Connectivity): 利用java代码来控制数据库的一套API

        // 1.注册驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 2.获取连接 在删除和创建数据库的时候，注意端口号后面不要添加数据库名称
        Connection connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306", "root", "1475774058");
        // 3.定义Sql
        // 创建数据库
        String sql = "create database if not exists db2";
        // 删除数据库
//        String sql = "drop database if  exists db2";

        // 4.获取执行sql对象
        Statement statement = connection.createStatement();
        // 5.执行sql
        int i = statement.executeUpdate(sql);
        // ddl不能根据i的值来判断是否成功。如果是0也可能成功
        if (i > 0) {
            System.out.println("修改成功~");

        } else {
            System.out.println("修改失败~");
        }
        // 6.处理执行结果
        System.out.println(i);
        // 7.释放资源
        statement.close();
        connection.close();
    }

    // DML
    public static void dmlStatement() throws Exception {
        // JDBC(Java DataBase Connectivity): 利用java代码来控制数据库的一套API

        // 1.注册驱动
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 2.获取连接
        Connection connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/db1", "root", "1475774058");
        // 3.定义Sql
        String sql = "update account set money = 2000 where id = 1";
        // 4.获取执行sql对象
        Statement statement = connection.createStatement();
        // 5.执行sql
        int i = statement.executeUpdate(sql);
        if (i > 0) {
            System.out.println("修改成功~");

        } else {
            System.out.println("修改失败~");
        }
        // 6.处理执行结果
        System.out.println(i);
        // 7.释放资源
        statement.close();
        connection.close();
    }
}
