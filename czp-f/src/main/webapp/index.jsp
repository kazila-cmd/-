<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>水果商城</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
        }
        .navbar {
            background-color: #4CAF50;
            overflow: hidden;
        }
        .navbar a {
            float: left;
            display: block;
            color: white;
            text-align: center;
            padding: 14px 20px;
            text-decoration: none;
        }
        .navbar a:hover {
            background-color: #3e8e41;
        }
        .container {
            padding: 20px;
        }
        .footer {
            background-color: #f1f1f1;
            text-align: center;
            padding: 10px;
            position: fixed;
            left: 0;
            bottom: 0;
            width: 100%;
        }
        .main-image {
            max-width: 100%;
            height: auto;
            display: block;
            margin: 0 auto;
        }
    </style>
</head>
<body>

    <!-- 导航栏 -->
    <div class="navbar">
        <a href="index.jsp">首页</a>
        <a href="login.jsp">登陆</a>
        <a href="register.jsp">注册</a>
        <a href="FruitsList">水果列表</a>
    </div>

    <!-- 主内容区域 -->
    <div class="container">
        <h1>欢迎来到水果商城</h1>
        <p>在这里你可以找到各种新鲜的水果。</p>
        <!-- 添加的图片 -->
        <img src="images/fruit.png" alt="新鲜水果" class="main-image">
    </div>

    <!-- 页脚 -->
    <div class="footer">
        <p>版权所有 &copy; 2024 水果商城</p>
    </div>

</body>
</html>
