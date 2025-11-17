package com.gongchuang.web;

import com.gongchuang.pojo.User;
import com.gongchuang.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/registerServlet")
public class RegisterServlet extends HttpServlet {
    private UserService userService = new UserService();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        // 获取前端参数
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String checkCode = req.getParameter("checkCode"); // 前端用户输入验证码

        // 组装数据
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        // 获取session中存储的验证码
        String checkCodeGenerate = (String) req.getSession().getAttribute("checkCodeGenerate");

        // 判断，用户输入和生成的验证码是否相同。相同才能查，存到数据库
        // 忽略大小写
        if (!checkCodeGenerate.equalsIgnoreCase(checkCode)) {
            req.setAttribute("errorMsg","验证码错误，请输入正确验证码~");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
            return;
        }

        boolean userWhetherExist = userService.findUserWhetherExist(user);
        if (userWhetherExist) {
            // 存在
            // 转发，提示已有账号
            req.setAttribute("errorMsg","账号已经存在，请重新注册~");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        }else{
            // 不存在
            // 账号存到数据库中，跳转到登录界面（转发）
            req.setAttribute("registerSuccessMsg","账号注册成功~");
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req, resp);
    }
}
