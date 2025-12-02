package cn.itcast.mq.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// 仲裁队列（替代镜像集群）
@Configuration
public class MyQuoqueueConfig {

    // 仲裁队列。剩余的自动成为从
    @Bean
    public Queue myQueQueue(){
        return QueueBuilder
                .durable("quorum.queue")
                .quorum()
                .build();
    }
}
