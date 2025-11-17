package com.daohe;

import com.daohe.config.SpringConfig;
import com.daohe.dao.DataDao;
import com.daohe.service.DataService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        DataService bean = context.getBean(DataService.class);
        boolean realPassword = bean.isRealPassword("123456  ");
        System.out.println("密码是否正确？：" + realPassword);
    }
}
