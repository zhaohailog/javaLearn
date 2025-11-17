package com.gongchuang.response;

import org.apache.commons.io.IOUtils;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/resp3")
public class ResponseDemo3 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        /**
         * 响应字节数据
         */

        System.out.println("当前工作目录：" + System.getProperty("user.dir"));
        // 文件输入流，读取数据
        FileInputStream fileInputStream = new FileInputStream("/Users/zhaohailong/Desktop/javaClass/03阶段三_JavaWeb_day09_Request&Response/Request/src/main/resources/共创执照.jpg");
        // 获取字节输出流
        ServletOutputStream outputStream = resp.getOutputStream();
        // 字节输出流写数据到浏览器
        IOUtils.copy(fileInputStream, outputStream);

    }
}
