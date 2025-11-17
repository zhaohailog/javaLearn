package com.gongchuang;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
// 一、什么是Servlet?
// Servlet是JavaEE的十三个标准之一，是JavaEE提供的一门动态Web资源加载的技术

// 二、Servlet实现流程是什么？
// 1.导入Servlet依赖坐标
// 2.创建实现Servlet接口的实现类
// 3.实现类重写接口的抽象方法，重点是service方法
// 4.注解来导入运行路径（servlet是运行在Tomcat的web服务器上面的。）

// 三、Servlet实现对象是谁创建的？
// Tomcat服务器创建的，并由于实现类要实现Servlet抽象方法service,所以重写的抽象方法也是Tomcat来复写的。
@WebServlet( "/login")
public class ServletDemo implements Servlet {
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Hello Servlet~~~");
    }
    @Override
    public void init(ServletConfig servletConfig) throws ServletException {

    }

    @Override
    public ServletConfig getServletConfig() {
        return null;
    }



    @Override
    public String getServletInfo() {
        return "";
    }

    @Override
    public void destroy() {

    }
}
