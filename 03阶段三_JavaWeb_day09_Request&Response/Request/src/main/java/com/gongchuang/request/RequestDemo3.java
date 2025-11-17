package com.gongchuang.request;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 中文乱码问题
 */
@WebServlet("/req3")
public class RequestDemo3 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       // 1. post请求参数解析，参数乱码解决方案（底层是getReader,是字符输入流，编码改成和html的相同即可）
        req.setCharacterEncoding("UTF-8");

        // 2.获取参数
        String username = req.getParameter("username");
        System.out.println(username);


        // get请求，在Tomcat8之后，解码也变成UTF-8，所以不用特地的进行字节编码和解码了
        // Tomcat8之前版本:
        // username = new String(username.getBytes("ISO-8859-1"), "UTF-8");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
