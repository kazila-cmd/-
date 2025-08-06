<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>留言板</title>
<!--  
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f0f0f0;
        margin: 20px;
    }
    .container {
        max-width: 600px;
        margin: 0 auto;
        background: #fff;
        padding: 20px;
        border-radius: 8px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }
    h2 {
        text-align: center;
        color: #333;
    }
    label {
        font-weight: bold;
    }
    textarea, input[type="text"] {
        width: 100%;
        padding: 8px;
        margin-bottom: 10px;
        border: 1px solid #ccc;
        border-radius: 4px;
        resize: vertical;
    }
    textarea {
        height: 100px;
    }
    input[type="submit"] {
        background-color: #4CAF50;
        color: white;
        padding: 10px 20px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        float: right;
    }
    input[type="submit"]:hover {
        background-color: #45a049;
    }
    .return-button {
        margin-top: 10px;
        text-align: center;
    }
    .back-link {
        color: #333;
        text-decoration: none;
    }
    .back-link:hover {
        text-decoration: underline;
    }
</style>
-->
</head>
<body>
    <div class="container">
        <h2>留言板</h2>
        <form action="PostMessageServlet" method="POST">
            <label for="message">留言:</label>
            <br>
            <textarea id="message" name="message" required></textarea>
            <br><br>
            <input type="submit" value="提交留言">
        </form>
    </div>
    <div class="return-button">
        <form action="${pageContext.request.contextPath}/FruitsList" method="get">
            <input type="hidden" name="userId" value="${sessionScope.userId}">
            <br><br>
            <input type="submit" value="返回商品界面">
        </form>
    </div>
    <%-- 显示成功或失败消息 --%>
    <% if (request.getAttribute("successMessage") != null) { %>
        <p style="color: green;"><%= request.getAttribute("successMessage") %></p>
    <% } else if (request.getAttribute("errorMessage") != null) { %>
        <p style="color: red;"><%= request.getAttribute("errorMessage") %></p>
    <% } %>
</body>
</html>
