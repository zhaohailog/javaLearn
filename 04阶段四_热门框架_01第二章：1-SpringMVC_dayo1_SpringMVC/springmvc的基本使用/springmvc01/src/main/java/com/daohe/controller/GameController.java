package com.daohe.controller;

import com.daohe.domain.Game;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/*
* REST(Representational Status Transfer) : 表述性状态转移
* 一种开发的风格，并不是一种准则
* RESTful快速开发（标准开发）
* 1.相同的路径和相同返回类型，提到类上面进行注解（ResponseMapping、ResponseBody）；
* 2.ResponseBody + Controller = RestController
* 3.请求方式的method有专有的（RequestMapping <=>  PostMapping、GetMapping、PutMapping ... ）
* */


// REST风格
// /games/{id}
// @PathVariable 参数是路径参数
//@Controller
//@ResponseBody
@RestController
@RequestMapping("/game")
public class GameController {
    // 增[post]
//    @RequestMapping(value = "/games",method = RequestMethod.POST)
//    @ResponseBody
    @PostMapping
    public void addGame(@RequestBody Game game){
        System.out.println("增："+game);
    }

    // 删[DELETE]
    // @PathVariable 参数是路径参数
//    @RequestMapping(value = "/games/{id}",method = RequestMethod.DELETE)
    @DeleteMapping("/{id}")
//    @ResponseBody
    public void deleteGame(@PathVariable String id){
        System.out.println("删："+id);
    }

    // 改【put】
//    @RequestMapping(value = "/games",method = RequestMethod.PUT)
//    @ResponseBody
    @PutMapping
    public String updateGame(@RequestBody Game game){
        System.out.println("改："+game);
        return "put success";
    }

    // 查【get】 一个
//    @RequestMapping(value = "/games/{id}",method = RequestMethod.GET)
//    @ResponseBody
    @GetMapping("/{id}")
    public String selectGame(@PathVariable String id){
        System.out.println("改："+id);
        return "GET one success";
    }

    // 查【get】 所有
//    @RequestMapping(value = "/games",method = RequestMethod.GET)
//    @ResponseBody
    @GetMapping
    public String selectAllGames(){
        return "GET all success";
    }
}
