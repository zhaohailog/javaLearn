package com.daohe.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.env.PropertySources;
import org.springframework.core.io.ClassPathResource;

/**
 *  纯注解，Ioc容器
 *  不用创建配置文件，用java类代替XML文件进行配置
 */
@Configuration // 代表为配置类（代替applicationContext.xml）
@ComponentScan("com.daohe") // 代表 <context:..... componet-scan="com.daohe" />
@PropertySource({"jdbc.properties"}) // 配置properties文件，注解方式不支持通配符 *,输入的方式，其中，类路径支持
public class SpringConfig {
    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer = new PropertySourcesPlaceholderConfigurer();
        propertySourcesPlaceholderConfigurer.setLocation(new ClassPathResource("jdbc.properties")); // 指定文件
        propertySourcesPlaceholderConfigurer.setFileEncoding("UTF-8"); // 指定解码方式，防止乱码
        return propertySourcesPlaceholderConfigurer;
    }

}
