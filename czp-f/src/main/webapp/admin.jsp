<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>管理页面</title>
<!--  
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f2f2;
    }
    .container {
        width: 50%;
        margin: auto;
        text-align: center;
        padding-top: 50px;
    }
    .button {
        display: inline-block;
        padding: 15px 30px;
        font-size: 16px;
        margin: 20px;
        cursor: pointer;
        background-color: #4CAF50;
        color: white;
        border: none;
        border-radius: 5px;
        text-decoration: none;
    }
    .button:hover {
        background-color: #45a049;
    }
    .back-link {
        display: inline-block;
        margin-top: 20px;
        padding: 10px 20px;
        background-color: #007bff;
        color: #fff;
        text-decoration: none;
        border-radius: 5px;
        transition: background-color 0.3s;
    }
    .back-link:hover {
        background-color: #0056b3;
    }
</style>
-->
</head>
<body>

<div class="container">
    <h1>管理页面</h1>
    <a href="AdminUserServlet" class="button">用户管理</a>
    <a href="fruit.jsp" class="button">水果管理</a>
    <a href="OrderManagementServlet" class="button">订单管理</a> 
    <a href="MessageListServlet" class="button">留言管理</a>
    
    <!-- 返回登录界面的链接 -->
    <a href="login.jsp" class="back-link">返回登录界面</a>
</div>

</body>
</html>
