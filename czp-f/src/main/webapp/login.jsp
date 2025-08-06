<%@ page language="java" contentType="text/html; charset=utf-8"
    pageEncoding="utf-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>登录界面</title>
<!--  
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f2f2;
        margin: 0;
        padding: 0;
        display: flex;
        flex-direction: column;
        align-items: center;
    }
    nav {
        width: 100%;
        background-color: #4CAF50;
    }
    nav ul {
        list-style-type: none;
        margin: 0;
        padding: 0;
        overflow: hidden;
    }
    nav ul li {
        float: left;
    }
    nav ul li a {
        display: block;
        color: white;
        text-align: center;
        padding: 14px 16px;
        text-decoration: none;
    }
    nav ul li a:hover {
        background-color: #111;
    }
    .container {
        background-color: white;
        border-radius: 10px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
        padding: 20px 40px;
        max-width: 400px;
        width: 100%;
        margin-top: 20px;
    }
    h2 {
        text-align: center;
        color: #333;
    }
    label {
        display: block;
        margin-bottom: 8px;
        color: #555;
    }
    input[type="text"], input[type="password"], select {
        width: 100%;
        padding: 10px;
        margin-bottom: 20px;
        border: 1px solid #ddd;
        border-radius: 5px;
        box-sizing: border-box;
    }
    input[type="submit"] {
        width: 100%;
        padding: 10px;
        background-color: #4CAF50;
        border: none;
        border-radius: 5px;
        color: white;
        font-size: 16px;
        cursor: pointer;
    }
    input[type="submit"]:hover {
        background-color: #45a049;
    }
    .error-message {
        color: red;
        margin-bottom: 20px;
        text-align: center;
    }
</style>
-->
</head>
<body>
<nav>
    <ul>
        <li><a href="index.jsp">首页</a></li>
        <li><a href="login.jsp">登录</a></li>
        <li><a href="register.jsp">注册</a></li>
        <li><a href="FruitsList">水果列表</a></li>
    </ul>
</nav>

<div class="container">
        <h2>登录</h2>
        <div class="error-message">
        <c:out value="${fail_msg}" default="" />
    	</div>
        <form action="LoginServlet" method="post">
            <label for="userId">用户ID：</label>
            <input type="text" id="userId" name="userId" value="${param.userId}" required/>
            
            <label for="password">密码：</label>
            <input type="password" id="password" name="password" value="${param.password}" required/>
            
            <label for="role">角色：</label>
			<select id="role" name="role" required>
    		<option value="user">普通用户</option>
    		<option value="admin">管理员</option>
			</select>

            
            <input type="submit" value="登录"/>
        </form>
    </div>
</body>
</html>
