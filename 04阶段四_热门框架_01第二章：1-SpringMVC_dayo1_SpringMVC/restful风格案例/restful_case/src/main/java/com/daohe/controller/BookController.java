package com.daohe.controller;

import com.daohe.domain.Book;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
@CrossOrigin(origins = "http://localhost:5173") // 跨域（本地的vue访问，还跨域，shit）
public class BookController {
    // 增
    @PostMapping
    public String addBook(@RequestBody Book book) {
        System.out.println("addBook: " + book);
        return "add book success";
    }

    // 查（all）
    @GetMapping
    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        Book book = new Book();
        book.setId(1);
        book.setType("计算机类");
        book.setName("Sping框架探索");
        book.setDescription("一本火热的书，不买就亏！");
        books.add(book);
        Book book1 = new Book();
        book1.setId(2);
        book1.setType("计算机类");
        book1.setName("Sping大战传统开发");
        book1.setDescription("一本火热的书，不买就亏死！");
        books.add(book1);
        return books;
    }
}
