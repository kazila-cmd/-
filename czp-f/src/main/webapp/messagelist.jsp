<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>留言管理</title>
<!--  
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f0f0f0;
        margin: 0;
        padding: 0;
    }
    .container {
        max-width: 800px;
        margin: 20px auto;
        background-color: #fff;
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
    }
    h1 {
        text-align: center;
        color: #333;
    }
    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
    }
    table th, table td {
        padding: 10px;
        border: 1px solid #ddd;
        text-align: left;
    }
    table th {
        background-color: #f2f2f2;
        color: #333;
    }
    table td {
        color: #666;
    }
    .back-link {
        display: block;
        margin-top: 20px;
        text-align: center;
        text-decoration: none;
        color: #4CAF50;
        font-weight: bold;
    }
    .back-link:hover {
        text-decoration: underline;
    }
</style>
-->
</head>
<body>
<div class="container">
    <h1>留言管理</h1>
    <table>
        <thead>
            <tr>
                <th>用户ID</th>
                <th>用户姓名</th>
                <th>留言内容</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="message" items="${messageList}">
                <tr>
                    <td>${message.userId}</td>
                    <td>${message.username}</td>
                    <td>${message.messageContent}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <!-- 返回管理页面的链接 -->
    <a href="admin.jsp" class="back-link">返回管理页面</a>
</div>
</body>
</html>
