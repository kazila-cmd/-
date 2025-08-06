<%@ page language="java" contentType="text/html; charset=utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>我的购物车</title>
<!-- 
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f9f9f9;
        margin: 0;
        padding: 20px;
    }
    h2 {
        color: #4CAF50;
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
    tr:nth-child(even) {
        background-color: #f2f2f2;
    }
    tr:hover {
        background-color: #ddd;
    }
    .total-row {
        font-weight: bold;
        background-color: #f9f9f9;
    }
    .return-button {
        display: flex;
        justify-content: flex-end;
    }
    .return-button input {
        padding: 10px 20px;
        background-color: #4CAF50;
        border: none;
        color: white;
        cursor: pointer;
        border-radius: 5px;
    }
    .return-button input:hover {
        background-color: #45a049;
    }
</style>
 -->
</head>
<body>
    <h2>我的购物车</h2>
    <form action="${pageContext.request.contextPath}/ConfirmPurchase" method="post">
        <table>
            <thead>
                <tr>
                    <th>选择</th>
                    <th>产品名</th>
                    <th>价格 (元)</th>
                    <th>数量</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${requestScope.cartItems}" var="item">
                    <tr>
                        <td><input type="checkbox" name="selectedItems" value="${item.cartId}"></td>
                        <td>${item.fruitName}</td>
                        <td>${item.fruitPrice}</td>
                        <td>${item.quantity}</td>
                    </tr>
                </c:forEach>
            </tbody>
            <tfoot>
                <tr class="total-row">
                    <td colspan="4">总计：${requestScope.totalPrice} 元</td>
                </tr>
            </tfoot>
        </table>
        <div class="return-button">
            <input type="hidden" name="userId" value="${sessionScope.userId}">
            <input type="submit" value="确定购买">
        </div>
    </form>
    
    <div class="return-button">
        <form action="${pageContext.request.contextPath}/FruitsList" method="get">
            <input type="hidden" name="userId" value="${sessionScope.userId}">
            <input type="submit" value="返回商品界面">
        </form>
    </div>
</body>
</html>
