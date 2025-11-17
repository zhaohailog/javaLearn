import com.daohe.config.SrpingConfig;
import com.daohe.domain.User;
import com.daohe.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(SrpingConfig.class);
        UserService userService = context.getBean(UserService.class);
//        List<User> all = userService.findAll();
//        User 赵海龙 = userService.findByUsername("赵海龙");

        User user = new User();
        user.setUsername("zhaoliu");
        user.setPassword("123456");
        userService.save(user);

//        userService.deleteByUsername("hhhhh");
        userService.update(user);
//        System.out.println(all);
    }
}
