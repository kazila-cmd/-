<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>用户管理</title>
<!-- 
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f0f0f0;
        margin: 0;
        padding: 20px;
    }
    h2 {
        text-align: center;
        color: #333;
    }
    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 20px;
        background-color: #fff;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        border-radius: 8px;
    }
    table th, table td {
        padding: 12px;
        border: 1px solid #ddd;
        text-align: center;
    }
    table th {
        background-color: #f2f2f2;
        color: #333;
    }
    table td {
        color: #666;
    }
    form {
        display: inline-block;
    }
    .return-button {
        text-align: center;
        margin-top: 20px;
    }
    .return-button form {
        display: inline-block;
    }
    .return-button input[type="submit"] {
        padding: 10px 20px;
        background-color: #4CAF50;
        color: #fff;
        border: none;
        cursor: pointer;
        border-radius: 4px;
        text-decoration: none;
        font-size: 14px;
    }
    .return-button input[type="submit"]:hover {
        background-color: #45a049;
    }
</style>
 -->
</head>
<body>
    <h2>用户管理</h2>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>用户名</th>
                <th>密码</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${requestScope.users}" var="user">
                <tr>
                    <td>${user.id}</td>
                    <td>${user.username}</td>
                    <td>${user.password}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/DeleteUserServlet" method="post">
                            <input type="hidden" name="userId" value="${user.id}">
                            <input type="submit" value="删除">
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    <div class="return-button">
        <form action="${pageContext.request.contextPath}/admin.jsp" method="get">
            <input type="submit" value="返回管理界面">
        </form>
    </div>
</body>
</html>
