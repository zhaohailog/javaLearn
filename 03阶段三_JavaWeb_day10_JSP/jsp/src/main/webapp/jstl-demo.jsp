<%--
  Created by IntelliJ IDEA.
  User: zhaohailong
  Date: 2025/5/23
  Time: 13:48
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- 导入jstl --%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

<%--
 jstl(jsp standerd tag launage) : 一种标签，用来在jsp页面中代替java代码
--%>
<c:if test="${status == 1}">
  启用
</c:if>
<c:if test="${status == 0}">
  禁用
</c:if>


<%--forEach : 代替java中的增强for循环--%>
<c:forEach items="${brands}" var="brand" varStatus="status">
  <h1>${brand.name}-${status.count}</h1>
</c:forEach>

<%-- forEach: begin:起点  end:终止位置  step:步长 var:变量 --%>
<c:forEach begin="1" end="10" step="1" var="i">
  <a href="#">${i}</a>
</c:forEach>

</body>
</html>
