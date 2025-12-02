package cn.itcast.mq.config;


import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyDeadLetterConfig {


    @Bean
    public DirectExchange myDLExchage(){
        return new DirectExchange("normal.exchange");
    }

    @Bean
    public Queue myDLQueue(){
        return QueueBuilder
                .durable("normal.queue") // 交换机名称
                .deadLetterExchange("dl.exchange") // 绑定的死信交换机
                .deadLetterRoutingKey("dl") // 死信交换机绑定的队列的routingKey
                .ttl(10000) // 设置超时时间10s(time to live)
                .build();
    }

    @Bean
    public Binding myDLBinding(){
        return BindingBuilder.bind(myDLQueue()).to(myDLExchage()).with("normal");
    }
}
