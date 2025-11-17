package com.daohe.springMvcConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan("com.daohe.controller")
@EnableWebMvc // SpirngMVC支持解析JSON数据（前端参数）
public class SpringMvcConfig {

   // 返回页面，配置
    @Bean
    public InternalResourceViewResolver viewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        resolver.setPrefix("/WEB-INF/");  // JSP 文件目录
        resolver.setSuffix(".jsp");             // JSP 文件后缀
        return resolver;
    }
}
