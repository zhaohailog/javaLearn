/**
 *   登录验证，防止用户手动输入非登录界面，非法进入！！！！！
 *
 */

package com.gongchuang.web.filter;


import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;
@WebFilter("/*")
public class LoginFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        // 1.将ServletRequest 强转 HttpRequest
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        // 2.判断是否是登录或者注册相关的资源，如果是，放行
        String[] urls = {"/index.jsp","/register.jsp","/checkCodeServlet","/registerServlet","/userServlet"};
        // 3.获取当前的过滤的路径
        String string = request.getRequestURL().toString();
        // 4.遍历是否存在登录注册相关的资源，包含就放行(不能break,要return)
        for (String url : urls) {
            if (string.contains(url)) {
                filterChain.doFilter(servletRequest, servletResponse);
                return;
            }
        }
        // 5.判断是否已经登录，根据session中是否有登录信息
        HttpSession session = request.getSession();
        Object user = session.getAttribute("user");
        if (user != null) {
            // 已经登录，放行
            filterChain.doFilter(servletRequest, servletResponse);
        }else {
            // 没有登录，阻止！！！！ 转发到登录界面
            request.setAttribute("errorMsg", "您尚未登录，请先登录~");
            request.getRequestDispatcher("/index.jsp").forward(request, servletResponse);

        }

    }
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }



    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}