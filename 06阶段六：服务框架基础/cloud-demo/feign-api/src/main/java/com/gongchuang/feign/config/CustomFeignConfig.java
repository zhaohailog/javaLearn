package com.gongchuang.feign.config;

import feign.Logger;
import org.springframework.context.annotation.Bean;

// feign打印级别设置
public class CustomFeignConfig {
    @Bean
    public Logger.Level loggerLevel(){
//        return Logger.Level.FULL;
        return Logger.Level.NONE;

    }
}
