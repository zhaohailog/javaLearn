package com.gongchuang.request;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

// Request的通用请求参数的获取（GET,POST等）
@WebServlet("/demo1")
public class RequestDemo1 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 1.getParameterMap : 获取所有请求参数
        Map<String, String[]> parameterMap = req.getParameterMap();
        parameterMap.forEach((k, v) -> {
            System.out.print(k + ":");
            for (String s : v) {
                System.out.print(s + ",");

            }
        });
        System.out.println("-----------------");
        // 2.getParameterValues : 获取请求参数中，值为多个的
        String[] hobbies = req.getParameterValues("hobby");
        for (String hobby : hobbies) {
            System.out.println(hobby);
        }
        System.out.println("-----------------");
        // 3.getParameter : 通过请求参数的键，获取对应的值（一个）
        String username = req.getParameter("username");
        System.out.println(username);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      // 由于是request的通用获取，所以不分请求方式
        doGet(req, resp);
    }
}
