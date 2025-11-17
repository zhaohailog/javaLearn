package com.hailong;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class JDBC案例_ResultSet {
    public static void main(String[] args) throws Exception {
        // 案例：
        // 需求： 用jdbc技术，查询数据库中account的账户表的数据，将数据放在java对象中。并存在ArrayList中；

        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/db1", "root", "1475774058");
        String sql = "select * from account";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        // 集合
        List<Account> list = new ArrayList();
        while (resultSet.next()) {
            int id = resultSet.getInt("id");
            String name = resultSet.getString("name");
            double money = resultSet.getDouble("money");
            // java对象，存储数据库中查询的数据
            Account account = new Account();
            account.setId(id);
            account.setName(name);
            account.setMoney(money);

            // 对象存储list中
            list.add(account);
        }
        System.out.println(list);

    }
}


class Account {
    private int id;
    private String name;
    private double money;

    public Account() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", money=" + money +
                '}';
    }
}
