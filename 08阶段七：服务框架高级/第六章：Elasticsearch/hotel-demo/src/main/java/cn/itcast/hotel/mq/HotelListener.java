package cn.itcast.hotel.mq;


import cn.itcast.hotel.consts.MQConst;
import cn.itcast.hotel.service.IHotelService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
// MQ异步消息监听
@Component
public class HotelListener {
    @Autowired
    private IHotelService hotelService;
    // 更新或者添加索引库文档，接收MQ的通知，
    @RabbitListener(queues = MQConst.HOTEL_INSERT_QUEUE)
    public void insertOrUpdate(String message) {
        hotelService.insertOrUpdate(message);
    }

    // 删除索引库文档，接收MQ的通知，
    @RabbitListener(queues = MQConst.HOTEL_DELETE_QUEUE)
    public void delete(String message) {
        hotelService.delete(message);
    }

}
