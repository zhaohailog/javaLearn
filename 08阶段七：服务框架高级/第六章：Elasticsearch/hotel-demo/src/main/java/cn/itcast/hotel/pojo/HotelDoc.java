package cn.itcast.hotel.pojo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Data
@NoArgsConstructor
public class HotelDoc {
    private Long id;
    private String name;
    private String address;
    private Integer price;
    private Integer score;
    private String brand;
    private String city;
    private String starName;
    private String business;
    private String location;
    private String pic;
    private Object distance; // 距离位置
    private boolean isAd; // 是否是广告
    private List<String> suggestion; // 自动补全

    public HotelDoc(Hotel hotel) {
        this.id = hotel.getId();
        this.name = hotel.getName();
        this.address = hotel.getAddress();
        this.price = hotel.getPrice();
        this.score = hotel.getScore();
        this.brand = hotel.getBrand();
        this.city = hotel.getCity();
        this.starName = hotel.getStarName();
        this.business = hotel.getBusiness();
        this.location = hotel.getLatitude() + ", " + hotel.getLongitude();
        this.pic = hotel.getPic();


        this.suggestion = new ArrayList<>();
        if (this.business.contains("/")) {
            // 商圈包含多个
            String[] split = this.business.split("/");
            this.suggestion.add(this.brand); // 品牌
            Collections.addAll(this.suggestion, split); // 将商圈处理好，添加到suggestion

        }else{
            this.suggestion = Arrays.asList(this.brand,this.business);
        }
    }
}
