<%--
  Created by IntelliJ IDEA.
  User: zhaohailong
  Date: 2025/6/17
  Time: 15:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>回显数据</title>
</head>
<body>


<%--${brand}--%>
数据回显
<form action="/brand_demo/updateServlet" method="post">
<%-- 隐藏域，将参数传给服务器（不被看见） --%>
  <input name="id" type="hidden" value="${brand.id}">

  <input name="name" value="${brand.name}">品牌名称:<br>
  <input name="companyName" value="${brand.companyName}">企业名称：<br>
  <input name="orderId" value="${brand.orderid}">排序：<br>
  <input name="description" value="${brand.descrption}">描述：<br>
  <input name="status" value="${brand.status}">状态：<br>
  <input type="submit">


</form>

</body>
</html>

