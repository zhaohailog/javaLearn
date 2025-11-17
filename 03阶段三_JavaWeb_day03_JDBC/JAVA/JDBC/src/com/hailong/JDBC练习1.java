package com.hailong;

import com.alibaba.druid.pool.DruidDataSourceFactory;
import org.junit.Test;

import javax.sql.DataSource;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class JDBC练习1 {
    public static void main(String[] args) throws Exception {

//        // 1.查询
//        Properties properties = new Properties();
//        properties.load(new FileInputStream("JDBC/src/druid.properties"));
//        DataSource dataSource = DruidDataSourceFactory.createDataSource(properties);
//        Connection connection = dataSource.getConnection();
//        String sql = "select * from tb_brand;";
//        PreparedStatement preparedStatement = connection.prepareStatement(sql);
//        ResultSet resultSet = preparedStatement.executeQuery();
//        List<Brand> list = new ArrayList<>();
//        Brand brand = null;
//        while (resultSet.next()) {
//            Integer id = resultSet.getInt("id");
//            String brandName = resultSet.getString("brand_name");
//            String companyName = resultSet.getString("company_name");
//            Integer ordered = resultSet.getInt("ordered");
//            String description = resultSet.getString("description");
//            Integer status = resultSet.getInt("status");
//
//            brand = new Brand();
//            brand.setId(id);
//            brand.setBrandName(brandName);
//            brand.setCompanyName(companyName);
//            brand.setOrdered(ordered);
//            brand.setDescription(description);
//            brand.setStatus(status);
//            list.add(brand);
//        }
//        System.out.println(list);
//
//        resultSet.close();
//        preparedStatement.close();
//        connection.close();
//        addJDBC();
//        updateJDBC();
        deleteJDBC();
    }


    // jdbc给数据库中添加数据
    // 单元测试，出现资源找不到的问题
    @Test
    public   void addJDBC() throws Exception {
        // 数据库中添加的数据
        String brandName = "海尔空调";
        String companyName = "海尔";
        int ordered = 4;
        String description = "海尔电器，天下无敌";
        int status = 1;
        // JDBC连接数据库
        Properties properties = new Properties();
        properties.load(new FileInputStream("JDBC/src/druid.properties"));
        DataSource dataSource = DruidDataSourceFactory.createDataSource(properties);
        // 获取连接对象
        Connection connection = dataSource.getConnection();
        // sql语句
        String sql = "insert into tb_brand(brand_name,company_name,ordered,description,status) values(?,?,?,?,?);";
        // 执行sql
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        // sql设置值
        preparedStatement.setString(1, brandName);
        preparedStatement.setString(2, companyName);
        preparedStatement.setInt(3, ordered);
        preparedStatement.setString(4, description);
        preparedStatement.setInt(5, status);
        // 提交
        int i = preparedStatement.executeUpdate();
        if (i > 0) {
            // 提交成功
            System.out.println("数据成功添加到数据库~");
        } else {
            System.out.println("数据添加到数据库失败");
        }
        // 释放资源
        preparedStatement.close();
        connection.close();

    }

    // jdbc修改数据库数据
    public  static  void  updateJDBC() throws Exception {

        int id = 3;
        String brandName = "小米手机";
        String companyName = "小米公司";
        int ordered = 1000;
        String description= "剥削剽窃";
        int status = 1;

        Properties properties = new Properties();
        properties.load(new FileInputStream("JDBC/src/druid.properties"));
        DataSource dataSource = DruidDataSourceFactory.createDataSource(properties);
        Connection connection = dataSource.getConnection();
        String sql = "update tb_brand set brand_name=?,company_name=?,ordered=?,description=?,status=? where id=?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, brandName);
        preparedStatement.setString(2, companyName);
        preparedStatement.setInt(3, ordered);
        preparedStatement.setString(4, description);
        preparedStatement.setInt(5, status);
        preparedStatement.setInt(6, id);
        int i = preparedStatement.executeUpdate();
        if (i > 0) {
            System.out.println("数据库修改成功");
        }else{
            System.out.println("数据库修改失败");
        }
    }

    // jdbc删除数据库表数据
    public  static  void  deleteJDBC() throws Exception {
        int id = 3;
        Properties properties = new Properties();
        properties.load(new FileInputStream("JDBC/src/druid.properties"));

        DataSource dataSource = DruidDataSourceFactory.createDataSource(properties);
        Connection connection = dataSource.getConnection();
        String sql = "delete from tb_brand where id=?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        int i = preparedStatement.executeUpdate();
        if (i > 0) {
            System.out.println("删除成功");
        }else{
            System.out.println("删除失败");

        }

    }
}


// 实体类Brand创建
class Brand {

    // 主键
    private Integer id;
    // 品牌名称
    private String brandName;
    // 品牌企业名称
    private String companyName;
    // 排序
    private Integer ordered;
    // 描述
    private String description;
    // 状态 0：禁用  1：启用
    private Integer status;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Integer getOrdered() {
        return ordered;
    }

    public void setOrdered(Integer ordered) {
        this.ordered = ordered;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Brand{" +
                "id=" + id +
                ", brandName='" + brandName + '\'' +
                ", companyName='" + companyName + '\'' +
                ", ordered=" + ordered +
                ", description='" + description + '\'' +
                ", status=" + status +
                '}';
    }
}
