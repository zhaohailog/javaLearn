package com.gongchuang.request;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;

/**
 *  Request
 *  请求行: GET      https://gongchuang/request?username=zhangsan HTTP 1.1
 *         请求方式  资源目录                                       协议号
 *
 */


@WebServlet("/demo")
public class RequestDemo extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 请求行  相关数据
        String method = req.getMethod(); // 获取请求方法
        System.out.println("请求方法是" + method);
        String contextPath = req.getContextPath(); // 获取请求目录
        System.out.println("目录是" + contextPath);
        StringBuffer requestURL = req.getRequestURL(); // 统一资源定位符，也就是url
        System.out.println("统一资源定位符" + requestURL.toString());
        String requestURI = req.getRequestURI(); // 统一资源标识符，url端口号后面的内容（不包含？以及后面的）
        System.out.println("统一资源标识符"+requestURI);
        String queryString = req.getQueryString(); // 获取get请求的参数字符串
        System.out.println("get参数："+queryString);

        // 请求头   相关数据
        String header = req.getHeader("User-Agent"); // 浏览器版本
        System.out.println("浏览器版本："+header);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 请求体
        // 字符串的，用字符输入流
        // 字节的（文件类型如），用字节输入流 getInputStream

        BufferedReader reader = req.getReader();
        String body = reader.readLine();
        System.out.println("请求体是：" + body);
    }
}
