package cn.itcast.mq.spring;

import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageBuilder;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class SpringAmqpTest {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Test
    public void testSendMessage2SimpleQueue() throws InterruptedException {
        // 1.准备消息
        String message = "hello, spring amqp!";
        // 2.准备CorrelationData
        // 2.1.消息ID
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());
        // 2.2.准备ConfirmCallback
        correlationData.getFuture().addCallback(result -> {
            // 判断结果
            if (result.isAck()) {
                // ACK
                log.debug("消息成功投递到交换机！消息ID: {}", correlationData.getId());
            } else {
                // NACK
                log.error("消息投递到交换机失败！消息ID：{}", correlationData.getId());
                // 重发消息
            }
        }, ex -> {
            // 记录日志
            log.error("消息发送失败！", ex);
            // 重发消息
        });
        // 3.发送消息
        rabbitTemplate.convertAndSend("amq.topic", "a.simple.test", message, correlationData);
    }

    @Test
    public void testDurableMessage() {
        // 1.准备消息
        Message message = MessageBuilder.withBody("hello, spring".getBytes(StandardCharsets.UTF_8))
                .setDeliveryMode(MessageDeliveryMode.PERSISTENT)
                .build();
        // 2.发送消息
        rabbitTemplate.convertAndSend("simple.queue", message);
    }

    @Test
    public void testTTLMessage() {
        // 1.准备消息
        Message message = MessageBuilder
                .withBody("hello, ttl messsage".getBytes(StandardCharsets.UTF_8))
                .setDeliveryMode(MessageDeliveryMode.PERSISTENT)
                .setExpiration("5000")
                .build();
        // 2.发送消息
        rabbitTemplate.convertAndSend("ttl.direct", "ttl", message);
        // 3.记录日志
        log.info("消息已经成功发送！");
    }

    @Test
    public void testSendDelayMessage() throws InterruptedException {
        // 1.准备消息
        Message message = MessageBuilder
                .withBody("hello, ttl messsage".getBytes(StandardCharsets.UTF_8))
                .setDeliveryMode(MessageDeliveryMode.PERSISTENT)
                .setHeader("x-delay", 5000)
                .build();
        // 2.准备CorrelationData
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());
        // 3.发送消息
        rabbitTemplate.convertAndSend("delay.direct", "delay", message, correlationData);

        log.info("发送消息成功");
    }

    @Test
    public void testLazyQueue() throws InterruptedException {
        long b = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            // 1.准备消息
            Message message = MessageBuilder
                    .withBody("hello, Spring".getBytes(StandardCharsets.UTF_8))
                    .setDeliveryMode(MessageDeliveryMode.NON_PERSISTENT)
                    .build();
            // 2.发送消息
            rabbitTemplate.convertAndSend("lazy.queue", message);
        }
        long e = System.nanoTime();
        System.out.println(e - b);
    }
    @Test
    public void testNormalQueue() throws InterruptedException {
        long b = System.nanoTime();
        for (int i = 0; i < 1000000; i++) {
            // 1.准备消息
            Message message = MessageBuilder
                    .withBody("hello, Spring".getBytes(StandardCharsets.UTF_8))
                    .setDeliveryMode(MessageDeliveryMode.NON_PERSISTENT)
                    .build();
            // 2.发送消息
            rabbitTemplate.convertAndSend("normal.queue", message);
        }
        long e = System.nanoTime();
        System.out.println(e - b);
    }




    // 生产者消息确认(publish-confirm)
    @Test
    public void testPublishConfirmMsgSendAndCallback() throws InterruptedException {
        String message = "hello, RabbitMQ!"; // 消息
        String exchangeName = "amq.topic"; // 交换机名称
        String routingKey = "myqueue"; // 路由key
        // 异步回执对象
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());
        // 添加异步回执
        correlationData.getFuture().addCallback(
                result -> {
                    if (result.isAck()) {
                        log.debug("消息发送成功！ID: {}", correlationData.getId());
                    }else{
                        log.error("消息发送失败ID: {},失败原因：{}", correlationData.getId(),result.getReason());
                    }
                },
                ex -> {
                    log.error("消息发送异常！原因：",ex.getMessage());
                    // 可以重发
                });


        rabbitTemplate.convertAndSend(exchangeName, routingKey, message,correlationData); // 发送消息

        Thread.sleep(3000);
    }




    // 发消息，延迟发送（让监听死信的confumer接收的消息）
    @Test
    public void testPublishTTLMsg() throws InterruptedException {
        String message = "hello, RabbitMQ,I am dead letter message!";

        Message msg = MessageBuilder
                .withBody("啊哈哈".getBytes(StandardCharsets.UTF_8))
                .setExpiration("5000") // 延迟时间
                .build();
        String exchangeName = "normal.exchange"; // 正常消息的交换机
        String routingKey = "normal"; // 正常消息的routingKey
        rabbitTemplate.convertAndSend(exchangeName, routingKey, msg);
    }



    // 延迟交换机（delay exchange）
    @Test
    public void testPublishDelayMsg() throws InterruptedException {
        Message message = MessageBuilder
                .withBody("我是delay消息".getBytes(StandardCharsets.UTF_8))
                .setHeader("x-delay",5000) // 头，延迟时间
                .build();
        String exchangeName = "delay.direct";
        String routingKey = "delay";
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());
        rabbitTemplate.convertAndSend(exchangeName, routingKey, message,correlationData);
    }



    // 惰性队列（lazy queue）
    @Test
    public void testMyLazyMsg() throws InterruptedException {
        Message message = MessageBuilder
                .withBody("我是惰性队列发送的消息".getBytes(StandardCharsets.UTF_8))
                .build();
        rabbitTemplate.convertAndSend("myLazy.queue", message);
    }




















}
