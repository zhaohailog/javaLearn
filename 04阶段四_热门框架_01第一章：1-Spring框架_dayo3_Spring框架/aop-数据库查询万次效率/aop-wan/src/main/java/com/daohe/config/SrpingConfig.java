package com.daohe.config;

import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("com.daohe")
@PropertySource("classpath:jdbc.properties")
@Import({MyBatisConfig.class,JdbcSpring.class})
@EnableAspectJAutoProxy
public class SrpingConfig {
}
 