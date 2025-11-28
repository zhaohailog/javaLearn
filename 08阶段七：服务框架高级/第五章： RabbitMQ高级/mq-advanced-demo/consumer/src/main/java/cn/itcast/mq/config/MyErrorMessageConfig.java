package cn.itcast.mq.config;


// 处理消费者消息丢失问题

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.retry.RepublishMessageRecoverer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// SpringAMQP消息本地重试次数耗尽的方案（将失败消息放在专门的交换机，让人工处理）
@Configuration
public class MyErrorMessageConfig {
    

    // 交换机
    @Bean
    public DirectExchange myErrorExchange(){
        return new DirectExchange("myErrorExchange");
    }


    // 队列
    @Bean
    public Queue myErrorQueue(){
        return new Queue("myErrorQueue");
    }

    // 绑定
    @Bean
    public Binding myErrorBinding(){
        return BindingBuilder.bind(myErrorQueue()).to(myErrorExchange()).with("myError");
    }


    // 失败策略
    @Bean
    public RepublishMessageRecoverer myMessageConverter(RabbitTemplate rabbitTemplate){
        return new RepublishMessageRecoverer(rabbitTemplate,"myErrorExchange","myError");
    }
}
