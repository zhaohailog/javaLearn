
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<body>
<h1>登录界面</h1>
<h1>${errorMsg}${registerSuccessMsg}</h1>

<%-- 客户端获取cookie数据  --%>
<%--  ${cookie.key.value}  --%>

<form action="/cookie_session_demo/userServlet">
    账号：<input type="text" name="username" value="${cookie.username.value}"/> <br>
    密码：<input type="text" name="password" value="${cookie.password.value}"/> <br>
    记住我：<input type="checkbox" name="remember" value="1"/> <br>
    <input type="submit">
</form>



<%-- 注册功能 --%>
<a href="/cookie_session_demo/register.jsp">没有账号？点我注册~</a>
</body>
</html>
