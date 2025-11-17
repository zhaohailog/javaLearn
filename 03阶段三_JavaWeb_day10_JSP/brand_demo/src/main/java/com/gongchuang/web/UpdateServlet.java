package com.gongchuang.web;

import com.gongchuang.pojo.Brand;
import com.gongchuang.service.BrandService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/updateServlet")
public class UpdateServlet extends HttpServlet {

    BrandService brandService = new BrandService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 处理乱码问题
        req.setCharacterEncoding("UTF-8");

        // 获取前端传来的参数
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String companyName = req.getParameter("companyName");
        String orderId = req.getParameter("orderId");
        String description = req.getParameter("description");
        String status = req.getParameter("status");

        // 组装数据
        Brand brand = new Brand();
        brand.setId(Integer.parseInt(id));
        brand.setName(name);
        brand.setCompanyName(companyName);
        brand.setOrderid(Integer.parseInt(orderId));
        brand.setStatus(Integer.parseInt(status));
        brand.setDescrption(description);

        // 将数据存储到数据库
        try {
            brandService.update(brand);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // 转发
        req.getRequestDispatcher("/brand").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req, resp);
    }
}
