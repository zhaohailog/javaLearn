package com.daohe.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.PropertySource;
import org.springframework.transaction.annotation.EnableTransactionManagement;

// SSM整合

@Configuration
@ComponentScan({"com.daohe.service","com.daohe.dao","com.daohe.config"})
@PropertySource("classpath:jdbcMessage.properties")
@Import({JdbcConfig.class, MyBatisConfig.class})
@EnableTransactionManagement // 事务
public class SpringConfig {
}
