package com.gongchuang.web;

import com.gongchuang.pojo.Brand;
import com.gongchuang.service.BrandService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/addServlet")
public class AddServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8"); // 编码，防止乱码（post）
        // 获取post请求的请求体的参数数据
        String name = req.getParameter("name");
        String name1 = req.getParameter("companyName");
        String orderId = req.getParameter("orderId");
        String description = req.getParameter("description");
        String status = req.getParameter("status");

        // 组装数据为model
        Brand brand = new Brand();
        brand.setName(name);
        brand.setCompanyName(name1);
        brand.setId(Integer.parseInt(orderId));
        brand.setStatus(Integer.parseInt(status));
        brand.setDescrption(description);

        BrandService brandService = new BrandService();
        try {
            // 数据存储到数据库
            brandService.add(brand);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // 转发到获取所有的servlet
        req.getRequestDispatcher("/brand").forward(req, resp);


    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        this.doGet(req, resp);
    }
}
