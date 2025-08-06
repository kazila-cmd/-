<%@ page language="java" contentType="text/html; charset=utf-8"
    pageEncoding="utf-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>添加水果</title>
<!--
<style>

body {
    font-family: Arial, sans-serif;
    background-color: #f2f2f2;
    padding: 20px;
}

.container {
    max-width: 600px;
    margin: 0 auto;
    background-color: #fff;
    padding: 20px;
    border-radius: 5px;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

form {
    margin-top: 20px;
}

form table {
    width: 100%;
}

form table td {
    padding: 10px;
}

input[type="text"],
input[type="file"] {
    width: 100%;
    padding: 5px;
    border: 1px solid #ccc;
    border-radius: 3px;
    outline: none;
}

input[type="submit"] {
    padding: 10px 20px;
    background-color: #4CAF50;
    color: #fff;
    border: none;
    border-radius: 3px;
    cursor: pointer;
    font-size: 16px;
}

input[type="submit"]:hover {
    background-color: #45a049;
}

h2 {
    text-align: center;
    margin-bottom: 20px;
}

/* Styling the link */
a.back-link {
    display: inline-block;
    margin-top: 10px;
    padding: 8px 16px;
    background-color: #007bff;
    color: #fff;
    text-decoration: none;
    border-radius: 4px;
    transition: background-color 0.3s;
}

a.back-link:hover {
    background-color: #0056b3;
}

</style>
-->
</head>
<body>
   <div class="container">
        <h2>添加水果</h2>
        <form action="AdminAddFruit" method="post" enctype="multipart/form-data">
            <table>
                <tr>
                    <td>产品名</td>
                    <td><input type="text" name="name"></td>
                </tr>
                <tr>
                    <td>产品价格</td>
                    <td><input type="text" name="price"></td>
                </tr>
                <tr>
                    <td>介绍</td>
                    <td><input type="text" name="intro"></td>
                </tr>
                <tr>
                    <td>库存</td>
                    <td><input type="text" name="stock"></td>
                </tr>
                <tr>
                    <td>上传文件</td>
                    <td><input type="file" name="myfile"></td>
                </tr>
                <tr>
                    <td colspan="2"><input type="submit" value="添加"></td>
                </tr>
            </table>
        </form>
        
        <!-- 返回管理界面的链接 -->
        <a href="admin.jsp" class="back-link">返回管理界面</a>
    </div>
</body>
</html>
