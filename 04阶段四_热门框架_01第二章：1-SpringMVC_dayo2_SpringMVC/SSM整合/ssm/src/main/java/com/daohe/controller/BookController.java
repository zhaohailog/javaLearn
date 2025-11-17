package com.daohe.controller;

import com.daohe.domain.Book;
import com.daohe.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/books")
@CrossOrigin(origins = "http://localhost:5173")
public class BookController {
    @Autowired
    private BookService bookService;
    @PostMapping
    public Result addBook(@RequestBody Book book){
        boolean flag = bookService.addBook(book);
        return new Result(flag ? Code.SAVE_SUCCESS : Code.SAVE_ERROR,flag,flag ? "添加成功" : "添加失败，请重试");
    }
    // 删
   @DeleteMapping("/{id}")
    public Result deleteBookById(@PathVariable int id){
       boolean flag = bookService.deleteBookById(id);
       return new Result(flag ? Code.DELETE_SUCCESS : Code.DELETE_ERROR,flag,flag ? "删除成功" : "删除失败，请重试");
    }
    // 改
    @PutMapping
    public Result updateBook(@RequestBody Book book){
        boolean flag = bookService.updateBook(book);
        return new Result(flag ? Code.UPDATE_SUCCESS : Code.UPDATE_ERROR,flag,flag ? "修改成功" : "修改失败，请重试");
    }

    // 查 一个
    @GetMapping("/{id}")
    public Result getBookById(@PathVariable int id){

        // 搞一个异常
//        int i = 1/0;
       Book book = bookService.getBookById(id);
       Integer code = book == null ? Code.SELECT_ERROR : Code.SELECT_SUCCESS;
       return new Result(code,book,book == null ? "查询失败，请重试！" : "查询成功啊哈哈");
    }
    // 所有的
    @GetMapping
    public Result getAllBooks(){
        List<Book> books = bookService.getAllBooks();
        Integer code = books == null ? Code.SELECT_ERROR : Code.SELECT_SUCCESS;
        return new Result(code,books,books == null ? "查询失败，请重试！" : "查询成功啊哈哈");
    }
}
