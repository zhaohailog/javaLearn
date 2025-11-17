package com.daohe.config;

import org.springframework.context.annotation.*;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan("com.daohe")
@PropertySource({"Jdbc.properties"})
@Import({JdbcConfig.class, MyBaitsConfig.class})
@EnableTransactionManagement // Spring事务管理
public class SpringConfig {
}
