package com.gongchuang.request;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/req4")
public class RequestDemo4 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        /**
         * 资源转发（forward）： 一种在服务器内部的资源跳转方式；
         *
         * 资源转发的特点：
         *  1、资源跳转后，浏览器的链接没有发生变化；
         *  2、资源转发范围在服务器内部；
         *  3、通过request对象进行资源的共享
         *
         *  资源转发数据共享方式：
         *  1、setAttribute ： 增加数据（键值对的方式）
         *  2、getAttribute : 根据key获取数据
         *  3、removeAttribute : 根据key删除数据
         */

        // 资源转发
        req.getRequestDispatcher("/req5").forward(req, resp);
        // 资源数据创建
        req.setAttribute("attr1","洗吧");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
