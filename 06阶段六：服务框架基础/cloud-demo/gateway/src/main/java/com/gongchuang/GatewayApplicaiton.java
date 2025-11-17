package com.gongchuang;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class GatewayApplicaiton {
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplicaiton.class, args);
        log.info("GatewayApplicaiton 启动成功！");
    }
}
