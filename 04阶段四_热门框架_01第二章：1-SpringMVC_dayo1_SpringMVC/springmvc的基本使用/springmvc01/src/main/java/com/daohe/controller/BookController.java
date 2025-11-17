package com.daohe.controller;

import com.daohe.domain.Book;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/book") // 请求映射路径前缀。在模块化开发下设置。避免冲突重复
public class BookController {
    @RequestMapping("/save")
    @ResponseBody
    public String save(){
        System.out.println("Book save");
        return "{'info':'Book save'}";
    }

    @RequestMapping("/delete")
    @ResponseBody
    public String delete(){
        System.out.println("Book delete");
        return "{'info':'Book delete'}";
    }

    // get  参数
    @RequestMapping("/update")
    @ResponseBody
    // 请求端的参数，用形参对应接收（不区分get和post）
    public String update(String id,String name){
        System.out.println("Book update");
        System.out.println("前端参数：id = " + id);
        System.out.println("前端参数：name = " + name);
        return "{'info':'Book update'}";
    }

    //post 参数
    @RequestMapping("/sevlet")
    @ResponseBody
    // 请求端的参数，用形参对应接收（不区分get和post）
    public String sevlet(String id,String name){
        System.out.println("Book update");
        System.out.println("前端参数：id = " + id);
        System.out.println("前端参数：name = " + name);
        return "{'info':'Book sevlet'}";
    }


    //post 参数(中文)
    @RequestMapping("/address")
    @ResponseBody
    // 请求端的参数，用形参对应接收（不区分get和post）
    public String address(String id,String name){
        System.out.println("Book update");
        System.out.println("前端参数：id = " + id);
        System.out.println("前端参数：name = " + name);
        return "{'info':'Book address'}";
    }


    // 5种传参方式 ==================================
    // 1.普通的；如果参数对不上，用@RequestParam("前端参数")和对应形参进行映射
    @RequestMapping("/customParam")
    @ResponseBody

    public String customParam(String id,@RequestParam("username") String name){
        System.out.println("Book update");
        System.out.println("前端参数：id = " + id);
        System.out.println("前端参数：name = " + name);
        return "{'info':'Book customParam'}";
    }
    // 2.pojo
    @RequestMapping("/pojoParam")
    @ResponseBody
    public String pojoParam(Book book){
        System.out.println("Book pojoParam");
        System.out.println("前端参数：book = " + book);
return "success";

    }
    // 3.pojo嵌套pojo（点）同上
    // 4.数组（前端的参数都是likes,这个和平时用的真不一样？？？）
    @RequestMapping("/arrayParam")
    @ResponseBody
    public String arrayParam(String[] likes){
        System.out.println("Book arrayParam");
        System.out.println("前端参数：likes = " + Arrays.toString(likes));
        return "success";

    }
    // 5.集合(集合前面要添加@RequestParam注解 否则会变成一个pojo处理，报错！！！！)
    @RequestMapping("/listParam")
    @ResponseBody
    public String listParam(@RequestParam List<String> likes){
        System.out.println("Book listParam");
        System.out.println("前端参数：Listlikes = " + likes);
        return "success";

    }

}
