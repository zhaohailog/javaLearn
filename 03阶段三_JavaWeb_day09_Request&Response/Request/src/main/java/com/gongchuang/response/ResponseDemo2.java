package com.gongchuang.response;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/resp2")
public class ResponseDemo2 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        /**
         * 响应字符数据
         */

        // 响应字符数据乱码,解析方式可以识别html标签
        resp.setContentType("text/html;charset=utf-8");
        // 获取相应字符输出流
        PrintWriter writer = resp.getWriter();
        // 设置响应数据
        writer.write("<h1>啊哈哈</h1>");
    }
}
