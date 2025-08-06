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
    <h1>水果管理页面</h1>
    <a href="add_fruit.jsp" class="button">上传水果</a>
    <a href="FruitsList" class="button">删除水果</a>
    
    <!-- 返回登录界面的链接 -->
    <div class="return-button">
        <form action="${pageContext.request.contextPath}/admin.jsp" method="get">
            <input type="submit" value="返回管理界面">
        </form>
    </div>
</div>

</body>
</html>
