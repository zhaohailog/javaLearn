package com.gongchuang.response;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/resp1")
public class ResponseDemo1 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        /**
         * 重定向：一种资源跳转的方式
         * 重定向特点：
         * 1、url发生变化；
         * 2、服务器内部和外部均可；
         * 3、2次，不能通过request进行数据共享；
         */
        // 状态码为固定的 302
        resp.sendRedirect("https://www.baidu.com");
    }
}
