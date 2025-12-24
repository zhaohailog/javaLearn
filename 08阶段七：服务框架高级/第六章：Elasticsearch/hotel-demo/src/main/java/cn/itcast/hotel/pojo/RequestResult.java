package cn.itcast.hotel.pojo;


import lombok.Data;

import java.util.List;

// 返回实体类
@Data
public class RequestResult {
    private long total;
    private List<HotelDoc> hotels;

    public RequestResult() {
    }

    public RequestResult(long total, List<HotelDoc> hotels) {
        this.total = total;
        this.hotels = hotels;
    }
}
