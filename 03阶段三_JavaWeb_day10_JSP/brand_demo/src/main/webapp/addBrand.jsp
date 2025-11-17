<%--
  Created by IntelliJ IDEA.
  User: zhaohailong
  Date: 2025/5/30
  Time: 10:09
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>添加数据</title>
</head>
<body>

<form action="/brand_demo/addServlet" method="post">

  <input name="name">品牌名称:<br>
  <input name="companyName">企业名称：<br>
  <input name="orderId">排序：<br>
  <input name="description">描述：<br>
  <input name="status">状态：<br>
  <input type="submit">


</form>

</body>
</html>
