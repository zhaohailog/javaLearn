package cn.itcast.mq.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.*;
import org.springframework.stereotype.Component;

// 惰性队列（lazy queue）
/*
*
*  消息堆积的解决方案？
* 1.增加消费者；
* 2.每个消费者添加线程池；
* 3.增加queue的上限
*
* */
@Component
@Slf4j
public class MyLazyQueueListener {
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "myLazy.queue",
                    // 设置队列类型为惰性队列
                    arguments = @Argument(name = "x-queue-mode",value = "lazy")),
            exchange = @Exchange(name = "myLazy.queue"),
            key = "myLazy"
    ))
    public void onLazyMsg(String msg) {
        log.info("惰性消息是:{}",msg);
    }
}
