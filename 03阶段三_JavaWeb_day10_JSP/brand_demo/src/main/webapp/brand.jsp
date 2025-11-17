<%--
  Created by IntelliJ IDEA.
  User: zhaohailong
  Date: 2025/5/29
  Time: 16:50
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<input type="button" value="添加数据到数据库" id="add"><br>
${brands}


<script>
    // 跳转到添加数据的jsp页面
    document.getElementById("add").onclick = function () {
        console.log("跳转到添加数据界面")
        location.href="/brand_demo/addBrand.jsp"

    }

</script>

</body>
</html>
