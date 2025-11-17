
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<body>
<h1>注册界面</h1>
<h1>${errorMsg}</h1>

<style>
    .codeImageClass {

        width: 200px;
        height: 100px;
    }


</style>

<%-- 客户端获取cookie数据  --%>
<%--  ${cookie.key.value}  --%>

<%-- 前端接口，请求方式：post --%>
<form action="/cookie_session_demo/registerServlet" method="post">
    注册账号：<input type="text" name="username" /> <br>
    注册密码：<input type="text" name="password" /> <br>
    验证码：<input type="text" name="checkCode" /> <br>
    <img class="codeImageClass"  src="/cookie_session_demo/checkCodeServlet" id="imgCode"/>
    <a href="#" id="aCode">看不清？重新生成一张~</a>
    <input type="submit">
</form>

<script>
    // 超链接添加点击方法
    document.getElementById("aCode").onclick = function () {
        // 注意：：格式！！！！  ->   checkCodeServlet?
        document.getElementById("imgCode").src = "/cookie_session_demo/checkCodeServlet?" + new Date().getMilliseconds()
    }
</script>
</body>
</html>
