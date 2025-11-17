package com.gongchuang.web;

import com.alibaba.fastjson2.JSON;
import com.gongchuang.pojo.Brand;
import com.gongchuang.service.BrandService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/axios_AddServlet")
public class Axios_AddServlet extends HttpServlet {
   private BrandService brandService = new BrandService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.setCharacterEncoding("utf-8"); // 防止接收的前端的数据中文乱码
        // 允许跨域访问配置
        resp.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        resp.setHeader("Access-Control-Allow-Credentials", "true");
       // 获取前端数据(是一个JSON字符串)
        String s = req.getReader().readLine();
        System.out.println("前端数据" + s);
        // JSON字符串转Brand对象
        Brand brand = JSON.parseObject(s, Brand.class);
        // 调用service，存数据库
        try {
            brandService.add(brand);
            resp.setContentType("text/json;charset=utf-8"); // 防止向后端传的数据乱码（中文乱码）
            // 向前端传数据
            resp.getWriter().write("success");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        this.doGet(req, resp);
    }
    // 跨域处理
    @Override
    protected void doOptions(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
        resp.setHeader("Access-Control-Allow-Credentials", "true");
        resp.setStatus(HttpServletResponse.SC_OK);
    }

}
