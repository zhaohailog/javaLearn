package com.gongchuang.web;

import com.gongchuang.pojo.User;
import com.gongchuang.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
@WebServlet("/userServlet")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 获取前端的账户和密码
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String remember = req.getParameter("remember");

        System.out.println("用户名是：" + username + "密码是：" + password + "记住我：" + remember);

        // 数据库查询，是否能查到对应的账号和密码
        User userByUsernameAndPassword = userService.findUserByUsernameAndPassword(username, password);
        if (userByUsernameAndPassword != null) {

            // 记住我
            if("1".equals(remember)){
                // 用户点击了记住我
                // 存储账号密码到Cookie中，并持久化
                Cookie u_cookie = new Cookie("username", username); // 账号
                Cookie pw_cookie = new Cookie("password", password); // 密码
                // 持久化(7天)
                u_cookie.setMaxAge(60 * 60 * 24 * 7);
                pw_cookie.setMaxAge(60 * 60 * 24 * 7);
                // 发送到前端
                resp.addCookie(u_cookie);
                resp.addCookie(pw_cookie);
            }
            // 查询到，跳转到主页（重定向）
            HttpSession session = req.getSession();
            session.setAttribute("user", userByUsernameAndPassword);
            resp.sendRedirect(req.getContextPath() + "/brandServlet");
        }else{
            // 查询不到，转发（退回上一层）
            req.setAttribute("errorMsg","账号或者密码错误，请重试");
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req, resp);
    }
}
