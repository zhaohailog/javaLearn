package cn.itcast.order.web;

import cn.itcast.order.config.PatternProperties;
import cn.itcast.order.pojo.Order;
import cn.itcast.order.service.OrderService;
import com.gongchuang.feign.pojo.User;
import com.gongchuang.feign.clients.UserClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("order")
//@RefreshScope  // nacos配置热更新，结合@Value方式
public class OrderController {

    // 需求：远程调用其它服务，进行数据的传输（订单中对应用户的信息）

   @Autowired
   private OrderService orderService;

   @Autowired
   private RestTemplate restTemplate;

   @Autowired
   private UserClient userClient;

   // 读取nacos配置管理中的yaml的信息
//   @Value("${pattern.dateformat}")
//   private String dateformat;


    @Autowired
    private PatternProperties patternProperties;
    // nacos远程共享字段
    // 配置文件优先级： dev > 共享 > 本地
    @GetMapping("/envSharedValue")
    public String envShredValue() {
        return patternProperties.getEnvSharedValue();
    }


   @GetMapping("/dateformat")
   public String dateformat(){
//       return LocalDateTime.now().format(DateTimeFormatter.ofPattern(dateformat));
       return LocalDateTime.now().format(DateTimeFormatter.ofPattern(patternProperties.getDateformat()));

   }

    // 使用http feign客服端代替RestTemplate进行远程调用
    @GetMapping("{orderId}")
    public Order queryOrderByUserId(@PathVariable("orderId") Long orderId) {
        Order order = orderService.queryOrderById(orderId);
        // 发起http请求，访问user服务，获取user数据
        // 微服务的要素之一：
        // 每个服务的数据库唯一，只能本服务请求数据库，所以要开放接口给别的服务使用！（职责单一性）


        /*
         * 服务提供者： 暴露接口给别的服务调用的服务；
         * 服务消费者： 调用别的服务暴露的接口的服务；
         *
         * 问： 存在服务A、B、C，A调用B的接口，B调用C的接口，B是什么角色？
         * 答： 相对A，B是提供者；相对C，B是消费者
         * */

        // 服务拉取
        // 1.RestTemplate的bean上添加@LoadBlanced注解（开启负载均衡）
        // 2.调用别的服务接口时，将ip、port换成服务名


//        String url = "http://localhost:8081/user" + order.getUserId();
//        String url = "http://userservice/user/" + order.getUserId();
//        User user = restTemplate.getForObject(url, User.class);


        // 利用Feign进行远程调用别的微服务
        User user = userClient.findUserById(order.getUserId());
        // 装配数据
        order.setUser(user);
        // 根据id查询订单并返回
        return order;
    }

//    @GetMapping("{orderId}")
//    public Order queryOrderByUserId(@PathVariable("orderId") Long orderId) {
//        Order order = orderService.queryOrderById(orderId);
//        // 发起http请求，访问user服务，获取user数据
//        // 微服务的要素之一：
//        // 每个服务的数据库唯一，只能本服务请求数据库，所以要开放接口给别的服务使用！（职责单一性）
//
//
//        /*
//        * 服务提供者： 暴露接口给别的服务调用的服务；
//        * 服务消费者： 调用别的服务暴露的接口的服务；
//        *
//        * 问： 存在服务A、B、C，A调用B的接口，B调用C的接口，B是什么角色？
//        * 答： 相对A，B是提供者；相对C，B是消费者
//        * */
//
//        // 服务拉取
//        // 1.RestTemplate的bean上添加@LoadBlanced注解（开启负载均衡）
//        // 2.调用别的服务接口时，将ip、port换成服务名
//
//
////        String url = "http://localhost:8081/user" + order.getUserId();
//        String url = "http://userservice/user/" + order.getUserId();
//        User user = restTemplate.getForObject(url, User.class);
//        // 装配数据
//        order.setUser(user);
//        // 根据id查询订单并返回
//        return order;
//    }
}
