package com.daohe.springMvcConfig;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import org.springframework.stereotype.Controller;

// 非springmvc容器
@Configuration
// 排除mvc的 方式一 (常用)
@ComponentScan({"com.daohe.dao","com.daohe.service"})
// 排除mvc的 方式二
//@ComponentScan(value = "com.daohe",excludeFilters = @ComponentScan.Filter(
//        type = FilterType.ANNOTATION,
//        classes = {Controller.class}
//))
public class SpingConfig {
}
