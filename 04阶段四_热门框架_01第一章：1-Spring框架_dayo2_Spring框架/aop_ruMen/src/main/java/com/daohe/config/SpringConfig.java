package com.daohe.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan("com.daohe")
@EnableAspectJAutoProxy // 告知注解aop
public class SpringConfig {
}
