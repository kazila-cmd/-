<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>订单管理</title>
<!-- 
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f2f2;
    }
    .container {
        width: 80%;
        margin: auto;
        text-align: center;
        padding-top: 50px;
    }
    table {
        width: 100%;
        border-collapse: collapse;
        margin-bottom: 20px;
    }
    table, th, td {
        border: 1px solid #ddd;
    }
    th, td {
        padding: 15px;
        text-align: left;
    }
    th {
        background-color: #4CAF50;
        color: white;
    }
    .back-link {
        display: inline-block;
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
    <h1>订单管理</h1>
    <table>
        <thead>
            <tr>
                <th>用户ID</th>
                <th>用户姓名</th>
                <th>水果名称</th>
                <th>数量</th>
                <th>金额</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="order" items="${orders}">
                <tr>
                    <td>${order.userId}</td>
                    <td>${order.userName}</td>
                    <td>${order.fruitName}</td>
                    <td>${order.quantity}</td>
                    <td>${order.totalAmount}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <!-- 返回管理页面的链接 -->
    <a href="admin.jsp" class="back-link">返回管理页面</a>
</div>

</body>
</html>
