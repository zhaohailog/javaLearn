package com.gongchuang.json;

import com.alibaba.fastjson.JSON;

public class JsonAndJavaClass {
    public static void main(String[] args) {
        // json字符串和java对象的相互转化
        // 使用阿里的库 fastjson

        // 1.java对象转json字符串
        User user = new User();
        user.setAge(18);
        user.setId(1);
        user.setName("zhangsan");

        String jsonString = JSON.toJSONString(user);
        System.out.println(jsonString);

        // 2.json字符串转java对象
        User user2 = JSON.parseObject(jsonString, User.class);
        System.out.println(user2);


    }
}
