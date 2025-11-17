package com.gongchuang.web.session;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/demo1")
public class SessionDemo1  extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        /*
        *  1.session: 服务端的会话跟踪技术
        *  在一次会话中，将数据存储在服务端
        *
        *  通过JavaEE提供的HttpSession接口，进行数据的生成和获取
        *
        *  Session的基本原理：
        *  session是基于Cookie的（在request获取到session对象的时候，会set-cookie设置一个id,传给浏览器。剩余的步骤
        *  和cookie是一样的）
        *
        *
        *
        *  Session的活化和钝化
        *  1.钝化： 服务器在正常关闭后，Tomcat会自动将session数据存储到硬盘中
        *  2.活化： 服务器在重启后，将数据写入session中
        * */


        // 获取session对象
        HttpSession session = req.getSession();
        // 设置数据
        session.setAttribute("username","gongchuang");

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      this.doGet(req, resp);
    }
}
