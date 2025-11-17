package cn.itcast.order;

import com.gongchuang.feign.clients.UserClient;
import com.gongchuang.feign.config.CustomFeignConfig;
import com.netflix.loadbalancer.IRule;
import com.netflix.loadbalancer.RandomRule;
import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@MapperScan("cn.itcast.order.mapper")
@SpringBootApplication
@EnableFeignClients(defaultConfiguration = CustomFeignConfig.class,clients = UserClient.class)  // feign客户端; 打印级别；defaultConfiguration：设置全局打印级别; 引入feign-api模块的feignclient.
@Slf4j
public class OrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderApplication.class, args);
        log.info("order程序启动成功~");

    }


    // 注入spring对象
    @Bean
    @LoadBalanced // 负载均衡
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    /*
    *  Ribbon组件，是SpringCloud负载均衡组件(Eureka,Ribbon -- )
    *
    *  负载均衡算法配置：
    *  1、Bean的方式（全局）
    *  2、yml文件中配置，可以根据微服务集群的不同服务进行针对性配置
    *
    * */

    // 配置 负载均衡算法为：随机 所有的服务
    @Bean
    public IRule loadBalanceRule() {
        return new RandomRule();
    }
}