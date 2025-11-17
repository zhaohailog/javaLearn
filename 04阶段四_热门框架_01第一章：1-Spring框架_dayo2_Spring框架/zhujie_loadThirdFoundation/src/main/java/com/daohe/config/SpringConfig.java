package com.daohe.config;


import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@ComponentScan({"com.daohe"})
@Import({JdbcConfig.class}) // 加载子SpringConfig文件【更简洁】
public class SpringConfig {
}
