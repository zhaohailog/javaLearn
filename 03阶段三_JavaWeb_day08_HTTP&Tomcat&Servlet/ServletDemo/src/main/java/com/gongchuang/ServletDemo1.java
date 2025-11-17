package com.gongchuang;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

//@WebServlet( "/login")
// loadOnStartUp: 默认为-1，是在首次访问servlet的时候加载init方法，为0或者正整数的时候，伴随tomcat服务器的运行而初始化
//                一般来说，代表权重，越大，权重越大
@WebServlet(urlPatterns = "/login1", loadOnStartup = 1)
public class ServletDemo1 implements Servlet {
    private ServletConfig config; // 全局，用来接收init中的config,赋值给getServletConfig方法的返回值
    /**
     * 调用时机：默认情况下，在Servlet被第一次访问的时候。再特殊情况下，会在Tomcat服务器开启的时候
     * 调用次数：1次
     * @param servletConfig
     * @throws ServletException
     */
    @Override
    public void init(ServletConfig servletConfig) throws ServletException {
        this.config = servletConfig;
    }

    /**
     * 调用时机：servlet每次被访问的时候
     * 调用次数：多次
     * @param servletRequest
     * @param servletResponse
     * @throws ServletException
     * @throws IOException
     */
    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Hello Servlet~~~");
    }

    /**
     * 调用时机：内存释放或者Tomcat服务器关闭的时候
     * 调用次数：1次
     */
    @Override
    public void destroy() {

    }

    /**
     * 返回的是配置对象，在init方法中，由tomcat传入
     * @return
     */
    @Override
    public ServletConfig getServletConfig() {
        return config;
    }


    /**
     * 返回的是和Servlet相关的信息，比如version,
     * @return
     */
    @Override
    public String getServletInfo() {
        return "";
    }


}
