package cn.itcast.hotel.controller;

import cn.itcast.hotel.pojo.RequestParams;
import cn.itcast.hotel.pojo.RequestResult;
import cn.itcast.hotel.service.IHotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

// 入口
@RestController
@RequestMapping("/hotel")
public class HotelContrller {

    @Autowired
    private IHotelService hotelService;

    // 分页查询搜索引擎数据
    @PostMapping("/list")
    public RequestResult getList(@RequestBody RequestParams params) {

        return hotelService.getList(params);
    }


    // 过滤聚合
    @PostMapping("/filters")
    public Map<String, List<String>> filters(@RequestBody RequestParams params) {
        return hotelService.filters(params);
    }

    // 数据补全
    @GetMapping("/suggestion")
    public List<String> getSuggestion(@RequestParam("key") String prefix) {
        return hotelService.getSuggestion(prefix);
    }
}
