<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>修改用户信息</title>
<!-- 
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f0f0f0;
        margin: 0;
        padding: 20px;
    }
    .container {
        max-width: 600px;
        margin: 0 auto;
        background-color: #fff;
        padding: 30px;
        border-radius: 8px;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
    }
    h2 {
        text-align: center;
        color: #333;
    }
    form {
        margin-top: 20px;
    }
    label {
        display: block;
        margin-bottom: 8px;
        color: #555;
    }
    input[type="text"], input[type="password"] {
        width: calc(100% - 20px);
        padding: 10px;
        margin-bottom: 15px;
        border: 1px solid #ddd;
        border-radius: 4px;
        font-size: 14px;
    }
    input[type="submit"] {
        padding: 10px 20px;
        background-color: #4CAF50;
        color: #fff;
        border: none;
        cursor: pointer;
        border-radius: 4px;
        font-size: 14px;
    }
    input[type="submit"]:hover {
        background-color: #45a049;
    }
    a {
        display: block;
        text-align: center;
        margin-top: 20px;
        color: #007bff;
        text-decoration: none;
    }
    a:hover {
        text-decoration: underline;
    }
</style>
 -->
</head>
<body>
    <div class="container">
        <h2>修改用户信息</h2>
        <!-- 用户信息展示部分 -->
        <div>
            <h3>用户信息</h3>
            <p><strong>账号:</strong> ${userId}</p>
            <p><strong>姓名:</strong> ${username}</p>
        </div>

        <!-- 用户信息修改部分 -->
        <form action="UserServlet" method="post">
            <input type="hidden" id="userId" name="userId" value="${userId}">
            <label for="newUsername">新的姓名:</label>
            <input type="text" id="newUsername" name="newUsername" value="${username}" required>
            <label for="newPassword">新的密码:</label>
            <input type="password" id="newPassword" name="newPassword" required>
            <input type="submit" value="保存修改">
        </form>
    </div>

    <div class="return-button">
        <form action="${pageContext.request.contextPath}/FruitsList" method="get">
            <input type="hidden" name="userId" value="${sessionScope.userId}">
            <input type="submit" value="返回商品界面">
        </form>
    </div>
</body>
</html>
