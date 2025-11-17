package com.daohe.controller.interceptor;


import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;

// SpingMvc的拦截器
@Component
public class ProjectInterceptor implements HandlerInterceptor {
    /**
     *
     * @param httpServletRequest 请求对象
     * @param httpServletResponse 响应对象
     * @param o 反射对象，通过这个拿到原始方法操作（Controller对应请求方法）
     * @return
     * @throws Exception
     */
    @Override
    public boolean preHandle(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object o) throws Exception {
        // 表现层方法前执行
        // 返回值如果为false,那么表现层的方法不会执行，会直接结束！！！
        System.out.println("preHandle .....");

        // 权限校验   请求预处理  日志配置 。。。。
        String contentType = httpServletRequest.getHeader("Content-Type"); // 请求头
        MethodHandle methodHandle = (MethodHandle)o; // 反射对象，获取原始操作方法
        System.out.println(methodHandle.toString());
        System.out.println(contentType);


        return false; // 设置为false 拦截路径下的请求不会通过
    }

    /**
     *
     * @param httpServletRequest
     * @param httpServletResponse
     * @param o
     * @param modelAndView  当表现层返回页面的时候，用到
     * @throws Exception
     */
    @Override
    public void postHandle(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object o, ModelAndView modelAndView) throws Exception {
        // 表现层方法执行后执行
        System.out.println("postHandle .....");
    }

    /**
     *
     * @param httpServletRequest
     * @param httpServletResponse
     * @param o
     * @param e
     * @throws Exception  异常（因为SpringMVC又专门的异常处理机制，在这不用)
     */
    @Override
    public void afterCompletion(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Object o, Exception e) throws Exception {
        // 在postHandle之后执行
        System.out.println("afterCompletion .....");
    }
}
