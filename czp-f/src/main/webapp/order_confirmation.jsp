<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>订单提交</title>
    <!-- 
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f2f2;
            padding-top: 50px;
            text-align: center;
        }
        table {
            width: 80%;
            margin: auto;
            border-collapse: collapse;
            margin-bottom: 20px;
            text-align: left;
        }
        th, td {
            padding: 15px;
            border: 1px solid #ddd;
        }
        th {
            background-color: #4CAF50;
            color: white;
        }
    </style>
     -->
</head>
<body>
    <h2>订单表</h2>
    <table>
        <thead>
            <tr>
                <th>水果名</th>
                <th>数量</th>
                <th>价格</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="order" items="${orders}">
                <tr>
                    <td>${order.fruitName}</td>
                    <td>${order.quantity}</td>
                    <td>${order.totalAmount}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
     <div class="return-button">
        <form action="${pageContext.request.contextPath}/ViewCartServlet" method="get">
            <input type="hidden" name="userId" value="${sessionScope.userId}">
            <input type="submit" value="返回购物车">
        </form>
    </div>
    <div class="return-button">
        <form action="${pageContext.request.contextPath}/FruitsList" method="get">
            <input type="hidden" name="userId" value="${sessionScope.userId}">
            <br><br>
            <input type="submit" value="返回商品界面">
        </form>
    </div>
</body>
</html>
