package com.gongchuang.web;

import com.alibaba.fastjson.JSON;
import com.gongchuang.pojo.Brand;
import com.gongchuang.service.BrandService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
// axios的网络请求，后台，给我Vue项目使用
@WebServlet("/axiosBrand")
public class Axios_BrandServlet extends HttpServlet {
    private BrandService brandService = new BrandService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        /*
        *
        * Access-Control-Allow-Origin 指定允许访问的前端地址，开发时写成 http://localhost:5173，生产环境改成你的前端域名。
          Access-Control-Allow-Methods 允许的请求方法。
          Access-Control-Allow-Headers 允许的请求头。
          Access-Control-Allow-Credentials 如果需要携带 cookie，设置为 true。
        *
        * */
        // 允许跨域访问配置
        resp.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        resp.setHeader("Access-Control-Allow-Headers", "Content-Type");
        resp.setHeader("Access-Control-Allow-Credentials", "true");
        resp.setStatus(HttpServletResponse.SC_OK);

        try {
            List<Brand> brands = brandService.selectAll();
            // java对象转json字符串
            String jsonString = JSON.toJSONString(brands, true);
            resp.setContentType("text/json;charset=utf-8"); // 编码格式设置
            resp.getWriter().write(jsonString); // 传输数据到前台
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req, resp);
    }
}
