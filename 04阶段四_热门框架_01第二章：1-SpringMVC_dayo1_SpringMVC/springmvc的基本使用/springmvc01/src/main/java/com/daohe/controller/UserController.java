package com.daohe.controller;

import com.daohe.domain.Address;
import com.daohe.domain.Book;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/user") // 请求映射路径前缀。在模块化开发下设置。避免冲突重复
public class UserController {
    @RequestMapping("/getUserInfo") // 接口
    @ResponseBody // 返回体
    public String getUserInfo(){
        // 设置json(给前端的数据)
        return "{'username':'admin','password':'123456'}";
    }


    /**
     * json数据传输
     * 前端传json数据，后端处理接收：形参前添加注解 @RequestBody
     * 1.json的pojo
     * 2.json的list
     * 3.json的list<pojo>
     */

    // 1.json的pojo
    @RequestMapping("/jsoonPojo") // 接口
    @ResponseBody // 返回体
    public String jsoonPojo(@RequestBody Book book){
        // 设置json(给前端的数据)
        System.out.println("前端给的数据："+book);
        return "{'username':'admin','password':'123456'}";
    }


    // 2.json的list
    @RequestMapping("/jsoonList") // 接口
    @ResponseBody // 返回体
    public String jsoonList(@RequestBody List<String> list){
        // 设置json(给前端的数据)
        System.out.println("前端给的数据："+list);
        return "{'username':'admin','password':'123456'}";
    }

    // 3.json的list<pojo>
    @RequestMapping("/jsoonListForPojo") // 接口
    @ResponseBody // 返回体
    public String jsoonListForPojo(@RequestBody List<Book> list){
        // 设置json(给前端的数据)
        System.out.println("前端给的数据："+list);
        return "{'username':'admin','password':'123456'}";
    }


    // ☆ 知识点：日期类型参数转换 ===========================
    // 默认支持类似 2025/07/20
    // 通过接口Converter实现的
    // 可自定义转换格式 @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @RequestMapping("/dateFormat") // 接口
    @ResponseBody // 返回体
    public String dateFormat(@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date date){
        // 设置json(给前端的数据)
        System.out.println("前端给的数据："+date);
        return "{'username':'admin','password':'123456'}";
    }

    // 响应
    /**
     * 1-响应页面
     * 2-响应数据(@ResponseBody)
     *     2.1-响应字符串(函数返回值类型为String)
     *     2.2-响应json(函数返回值类型为pojo对象或者List<pojo>)
     * 3-转换的是根据jackson-databind这个三方库处理的
     * 底层依赖的是HttpMessageConverter这个接口
     */

    // 响应页面，要额外的配置Bean 路径和页面类型
    @RequestMapping("/resPage")
    public String responsePage(){
        return "res";
    }

    // 相应数据-String
    @RequestMapping("/responseString")
    @ResponseBody
    public String responseString(){
        return "I am zhaohailong, a haha";
    }
    // 相应数据-JSON
    @RequestMapping("/responseJSON")
    @ResponseBody
    public Book responseJSON(){
        Book book = new Book();
        book.setId("100");
        book.setName("admin");

        Address address = new Address();
        address.setProvince("beijing");
        address.setCity("shanghai");

        book.setAddress(address);
        return book;
    }
    // 相应数据-JSONList
    @RequestMapping("/responseJSONList")
    @ResponseBody
    public List<Book> responseJSONList(){
        Book book = new Book();
        book.setId("100");
        book.setName("admin");

        Book book1 = new Book();
        book1.setId("1002");
        book1.setName("admin1");

        List<Book> list = new ArrayList<>();
        list.add(book);
        list.add(book1);

        return list;
    }

}

/**
 *  http协议标准状态码： （切记！ 免得被后台忽悠....）
 *  200 - 请求成功；
 *  201 - 资源创建成功；
 *  204 - 请求成功，但是无数据返回 如删除错误；
 *  400 - 请求参数错误；
 *  404 - 没资源；
 *  500 - 服务器错误；
 */





























