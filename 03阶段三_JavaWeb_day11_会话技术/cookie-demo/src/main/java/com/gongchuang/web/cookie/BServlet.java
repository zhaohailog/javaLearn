package com.gongchuang.web.cookie;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLDecoder;

// Cookie的基本使用
// 接收客户端发送的Cookies

@WebServlet("/bServlet")
public class BServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        // 1.接收
        Cookie[] cookies = req.getCookies();
        // 2.循环
        for (Cookie cookie : cookies) {
//            if (cookie.getName().equals("username")) {
//                String value = cookie.getValue(); // 获取key为username的cookie对应的值
//                System.out.println(value);
//                break; // 跳出循环
//            }




            String value = cookie.getValue(); // 获取key为username的cookie对应的值
            // URL解码
            value = URLDecoder.decode(value, "UTF-8");
            System.out.println(value);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req, resp);
    }
}
