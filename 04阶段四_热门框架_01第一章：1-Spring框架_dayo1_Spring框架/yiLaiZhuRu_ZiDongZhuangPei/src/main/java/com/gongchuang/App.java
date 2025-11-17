package com.gongchuang;

import com.gongchuang.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        // 创建核心对象
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        // 通过配置文件获取Bean,得到Ioc容器管理对象
        UserService userService = (UserService) context.getBean("userService");
        // 对象调用对应方法
        userService.save();
        // 核心对象注册销毁钩子（Ioc容器销毁前调用）
        context.registerShutdownHook();
    }
}
