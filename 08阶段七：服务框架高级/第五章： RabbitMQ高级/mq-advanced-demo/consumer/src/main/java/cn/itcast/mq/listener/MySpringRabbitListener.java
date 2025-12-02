package cn.itcast.mq.listener;


import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

// 死信消息监听
@Slf4j
@Component
public class MySpringRabbitListener {

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "dl.queue"),
            exchange = @Exchange(name = "dl.exchange"),
            key = "dl"
    ))
    public void receiveDeadLetterMsg(String message){
        log.info("收到的死信消息是：{}",message);
    }
}
