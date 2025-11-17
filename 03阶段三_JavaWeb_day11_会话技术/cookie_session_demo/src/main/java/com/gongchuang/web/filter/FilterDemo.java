package com.gongchuang.web.filter;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import java.io.IOException;

/**
 *  filter: 是JavaWeb三大组件之一（Servlet,Filter,Listener）
 *
 *  作用： 拦截访问请求，做一些特殊的处理（如权限控制，统一资源配置，特殊资源控制......）
 *
 *  filter的执行流程：
 *  放行之前逻辑 -> 放行 -> 访问资源 -> 放行之后逻辑
 *
 *
 *  filter拦截路径配置：
 *  1.具体资源： /index.jsp
 *  2.目录拦截，目录中所有的资源都拦截： /user/*
 *  3.后缀拦截： /*.jsp
 *  4.全部拦截： /*
 *
 *
 *  过滤器链：
 *  可以配置多个过滤器，多个过滤器成为过滤器链；
 *  顺序：
 *  根据过滤器实现类的类名的自然排序来；
 *
 *
 */

@WebFilter("/*") // 拦截的为所有的（*，通配符，指所有的访问路径）
public class FilterDemo implements Filter {
    @Override // 初始化
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override // 拦截后，执行
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("filter 被执行了.....");
        // 放行之前，拦截request,处理request数据....

        // 放行
        filterChain.doFilter(servletRequest, servletResponse);

        // 放行之后，拦截response数据，处理response数据....
    }

    @Override // 销毁
    public void destroy() {
        Filter.super.destroy();
    }
}
