package cn.itcast.mq.config;

import com.rabbitmq.client.Return;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Configuration;
// publishe-return，全局唯一的回执配置。在启动后设置
@Slf4j
@Configuration
public class CommonConfig implements ApplicationContextAware {
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        // 1.获取RabbitTemplate对象
        RabbitTemplate rabbitTemplate = applicationContext.getBean(RabbitTemplate.class);
        // 2.添加callBack
        rabbitTemplate.setReturnCallback((message, i, s, s1, s2) -> {
           if ( message.getMessageProperties().getReceivedDelay() >0){
               // 有延迟，说明是个延迟队列
               // delay exchange 是rabbitmq特殊的交换机，会有延迟，不会理解转发到对应的队列
               return;
           }
            log.info("publisher-return错误是：{},{},{},{},{},{}", message,i,s1,s2,s);
        });
    }
}
