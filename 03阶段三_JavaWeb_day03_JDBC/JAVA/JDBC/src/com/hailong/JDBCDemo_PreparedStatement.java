package com.hailong;

import java.sql.*;

public class JDBCDemo_PreparedStatement {
    public static void main(String[] args) throws Exception {
        // PreparedStatement:
        // 预编译SQL，执行SQL(设置值的时候，进行了转义操作，防止sql注入)
        // useServerPrepStmts=true 预编译sql开启，提高效率
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/db1?useServerPrepStmts=true", "root", "1475774058");
        String sql = "select * from tb_user where username = ? and password = ?";
        // 1.获取preparedStatement对象
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        // 2.设置值
        preparedStatement.setString(1, "zhangsan");
        preparedStatement.setString(2, "' or '1' = '1"); // sql疑惑
        // 3.执行sql
        ResultSet resultSet = null;

        resultSet= preparedStatement.executeQuery();


        // 22.设置值
        preparedStatement.setString(1, "zhangsan");
        preparedStatement.setString(2, "' or '1' = '1"); // sql疑惑
        // 33.执行sql
         resultSet = preparedStatement.executeQuery();
        if (resultSet.next()) {
            System.out.println("登录成功");
        } else {
            System.out.println("登录失败");
        }
    }
}
