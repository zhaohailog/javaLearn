package cn.itcast.hotel.pojo;


import lombok.Data;
// 前端请求实体类
@Data
public class RequestParams {
    private String key;
    private Integer page;
    private Integer size;
    private String sortBy;

    // 条件过滤
    private String city;
    private String brand;
    private String starName;
    private String minPrice;
    private String maxPrice;

    // 排序
    private String location;
}
