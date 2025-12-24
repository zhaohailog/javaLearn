package cn.itcast.hotel.consts;


public class MQConst {
    // 交换机名称
    public final static String HOTEL_EXCHANGE = "hotel.topic";

    // 新增或修改队列
    public final static  String HOTEL_INSERT_QUEUE = "hotel.insert.queue";

    // 删除队列
    public final static  String HOTEL_DELETE_QUEUE = "hotel.delete.queue";

    // 新增或修改routingkey
    public final static  String HOTEL_INSERT_KEY = "hotel.insert.key";

    // 删除routingkey
    public final static  String HOTEL_DELETE_KEY = "hotel.delete.key";


}
