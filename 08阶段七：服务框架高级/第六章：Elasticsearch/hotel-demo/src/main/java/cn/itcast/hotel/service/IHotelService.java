package cn.itcast.hotel.service;

import cn.itcast.hotel.pojo.Hotel;
import cn.itcast.hotel.pojo.RequestParams;
import cn.itcast.hotel.pojo.RequestResult;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

public interface IHotelService extends IService<Hotel> {
    // 酒店列表
    RequestResult getList(RequestParams params);

    // 字段聚合
    Map<String, List<String>> filters(RequestParams params);
    // 数据不全
    List<String> getSuggestion(String prefix);
    // 更新或增加
    void insertOrUpdate(String message);
    // 删除
    void delete(String message);
}
