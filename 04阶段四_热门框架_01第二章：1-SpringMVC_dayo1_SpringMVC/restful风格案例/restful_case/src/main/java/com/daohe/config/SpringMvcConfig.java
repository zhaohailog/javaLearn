package com.daohe.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@ComponentScan("com.daohe.controller")
@EnableWebMvc
public class SpringMvcConfig {
}
