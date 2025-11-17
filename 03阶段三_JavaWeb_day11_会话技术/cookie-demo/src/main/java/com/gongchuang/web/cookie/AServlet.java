package com.gongchuang.web.cookie;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;


/**
 * cookie和session都是会话跟踪技术，那么区别是什么？在业务场景中，又如何选择呢？？
 *
 * 区别：
 * 1.存储位置： cookie存在客户端，session存储在服务端；
 * 2.存储时间： cookie存储的时间长，session默认30分钟；
 * 3.安全性： cookie不安全，session安全；
 * 4.存储数据大小： cookie只有3KB， session无限制；
 * 5.服务器消耗： cookie在客户端，对服务器没有消耗，session对服务器有消耗；
 *
 * 一般来说，登录前的数据存储在cookie中，登录成功后，数据存储在session中；
 * 如：用户数据，存在session中，注册时，生成的码，存在session中。购物车的数据，存在cookie中；等等......  具体业务，具体分析
 */







/**
 * Cookie的基本使用
 */

@WebServlet("/aServlet")
public class AServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 发送cookie给客户端
        // 1.创建Cookie对象
//        Cookie cookie = new Cookie("username", "zs");
        String value = "张三";
        value = URLEncoder.encode(value, "UTF-8"); // URL编码


        Cookie cookie = new Cookie("username", value);


        // Cookie的实现是基于http协议的
        // 1.响应头： set-cookie
        // 2.请求头： cookie

        // Cookie默认是存在浏览器的内存中的，如果浏览器关闭，浏览器内存释放，cookie清除
        // Cookie的持久化：
        // setMaxAge(int seconds);
        // seconds值：
        // 正数：设置超时时间，保存其浏览器所在计算机的硬盘上，时间到了，自然清除
        // 负数：默认
        // 0: 清除Cookie




        // Cookie传输中文：
        // cookie不支持中文，得URL编码

        // 7天
        cookie.setMaxAge(7 * 24 * 60 * 60);




        // 2.像客户端发送Cookie
        resp.addCookie(cookie);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req, resp);
        // 接收客户端发送的cookie
        // 1.获取
//        Cookie[] cookies = req.getCookies();
//        // 2.遍历
//        for (Cookie cookie : cookies) {
//            // key为username的
//            if (cookie.getName().equals("username")) {
//                // key为username的值（value）
//                String value = cookie.getValue();
//                System.out.println("username的值为：" + value);
//            }
//        }
    }
}
