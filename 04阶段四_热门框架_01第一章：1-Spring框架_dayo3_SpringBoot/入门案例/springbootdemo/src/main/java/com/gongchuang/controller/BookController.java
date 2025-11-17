package com.gongchuang.controller;

import com.gongchuang.domain.Like;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.awt.print.Book;

@RestController
@RequestMapping("/books")
public class BookController {

    // yml数据读取
    // 1.Value(${})
    @Value("${server.port}")
    private String port;
    // 2.Environment对象
    @Autowired
    private Environment environment;
    // 3.实体对象
    @Autowired
    private Like like;


    @GetMapping("/{id}")
    public String getBook(@PathVariable Integer id) {
        System.out.println("id:" + id);
        System.out.println("port1:" + port);
        System.out.println("port2:" + environment.getProperty("server.port"));
        System.out.println("hobbies:" + like);
        return "getBook";


    }
}
