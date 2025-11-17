package com.daohe;

import com.daohe.config.SpringConfig;
import com.daohe.domain.User;
import com.daohe.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    /**
     *
     * Spring整合Mybatis
     *
     *
     * @param args
     */

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        UserService userService = context.getBean("userService", UserService.class);
//       findUser(userService);
//        save(userService);
//        update(userService);
        delete(userService);
    }



    // 查
    public static void findUser(UserService userService) {
        User user = userService.findByUsername("张三"); // 查
        System.out.println("数据库根据用户名查询的用户数据为：" + user);
    }
    // 增
    public static void save(UserService userService) {
        User user = new User();
        user.setUsername("赵海龙");
        user.setPassword("123456");
        userService.save(user);

    }
    // 改
    public static void update(UserService userService) {
        User user = new User();
        user.setUsername("赵海龙");
        user.setPassword("123456789");
        userService.update(user);

    }
    // 删
    public static void delete(UserService userService) {

        userService.deleteByUsername("张三");

    }

}
