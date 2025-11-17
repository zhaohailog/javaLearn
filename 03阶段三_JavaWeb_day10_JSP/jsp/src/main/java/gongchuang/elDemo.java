package gongchuang;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/demo1")
public class elDemo extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("get ..........");
        // 数据转发，将request域中添加数据，让jsp页面获取
       List<Brand> brands = new ArrayList<Brand>();
        brands.add(new Brand("张三"));
        brands.add(new Brand("李四"));

        req.setAttribute("brands", brands); // 配置域
        req.setAttribute("status",1);
//        req.getRequestDispatcher("/el-demo.jsp").forward(req, resp); // 转发
        req.getRequestDispatcher("/jstl-demo.jsp").forward(req, resp); // 转发

    }
}


