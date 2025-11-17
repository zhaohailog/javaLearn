package com.gongchuang.feign.clients;

import com.gongchuang.feign.pojo.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(value = "userservice",configuration = FeignClient.class) // 微服务名称;configuration:对应微服务配置feign打印级别
@FeignClient("userservice") // 微服务名称
public interface UserClient {
    @GetMapping("/user/{id}")
    User findUserById(@PathVariable("id") Long id);
}
