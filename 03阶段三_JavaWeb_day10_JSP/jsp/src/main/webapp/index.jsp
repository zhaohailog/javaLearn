
<%-- JSP : Java Serve Pages  是一种动态的java服务器页面 --%>
<%--JSP = Java + Html--%>
<%-- 可以写java和html的页面，类似前端的vue.  --%>
<html>
<body>
<h2>Hello JSP!</h2>
<%-- jsp文件，本质是Servlet,由Tomcat容器来转换--%>
<%-- JSP脚本：可以在jsp文件中写java代码 --%>
<%-- JSP脚本分类：
       1、<% %> : 直接在_jspService方法中的java代码；
       2、<%= %> : 作为out.print()方法的参数；
       3、<%! %> : 定义在_jspService方法外的，也就是成员函数和成员变量
 --%>
<%! String name="zhangsan";
    void sleep(){
        System.out.println("张三在睡觉~");
    }
%>

<% System.out.println("Hello JSP ~~");
     int i = 3;
%>

<%=
i
%>
</body>
</html>
