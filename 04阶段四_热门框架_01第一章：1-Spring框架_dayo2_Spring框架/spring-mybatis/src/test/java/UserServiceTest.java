import com.daohe.config.SpringConfig;
import com.daohe.domain.User;
import com.daohe.service.UserService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;

// Spring整合Junit
@RunWith(SpringJUnit4ClassRunner.class) // 测试
@ContextConfiguration(classes = SpringConfig.class) // Spring配置文件
public class UserServiceTest {
    @Autowired
    private UserService userService;

    @Test
    public void testFindAll() {
        List<User> all = userService.findAll();
        System.out.println(all);
    }
}
