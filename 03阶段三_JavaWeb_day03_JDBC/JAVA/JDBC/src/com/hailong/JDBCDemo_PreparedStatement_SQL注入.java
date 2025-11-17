package com.hailong;

import java.sql.*;

public class JDBCDemo_PreparedStatement_SQL注入 {
    public static void main(String[] args) throws Exception {
        /*
        * 实现SQL注入
        *
        * */

        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/db1", "root", "1475774058");

        // 模拟用户登录
        // 正常用户数据
//        String username = "zhangsan";
//        String password = "123";
        // sql注入的数据
        String username = "zhangsdfssan";
        String password = "' or '1' = '1"; // x问题出处 select * from tb_user where username = 'zhangsdfssan' and password = '' or '1' = '1'

        String sql = "select * from tb_user where username = '"+username+"' and password = '"+password+"'";
        System.out.println("sql:"+sql);
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        if(resultSet.next()){
            System.out.println("登录成功~");
        }else{
            System.out.println("登录失败~");
        }
    }
}
