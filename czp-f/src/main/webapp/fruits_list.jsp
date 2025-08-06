<%@ page language="java" contentType="text/html; charset=utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>产品展示</title>
<!--  
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f2f2;
        margin: 0;
        padding: 20px;
    }
    .header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 20px;
    }
    .container {
        display: flex;
        flex-wrap: wrap;
        justify-content: space-between;
    }
    .product {
        background-color: white;
        border-radius: 10px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
        margin-bottom: 20px;
        padding: 15px;
        width: 240px;
        box-sizing: border-box;
    }
    .product img {
        width: 100%;
        border-bottom: 1px solid #ddd;
        margin-bottom: 15px;
        border-radius: 10px 10px 0 0;
    }
    .product div {
        margin-bottom: 10px;
        color: #333;
    }
    .product form {
        display: flex;
        justify-content: space-between;
        align-items: center;
    }
    input[type="number"] {
        width: 60px;
        padding: 5px;
        border: 1px solid #ddd;
        border-radius: 5px;
        text-align: center;
    }
    input[type="submit"] {
        padding: 5px 10px;
        background-color: #4CAF50;
        border: none;
        border-radius: 5px;
        color: white;
        cursor: pointer;
    }
    input[type="submit"]:hover {
        background-color: #45a049;
    }
    .cart-link a, .user-link a, .admin-link a, .users-link a, .user-message a, .page-item a, .pagination a, .user-order a,
	.page-item .page-link.disabled {
    	text-decoration: none;
    	color: #4CAF50;
    	font-weight: bold;
	}
</style>
-->
</head>
<body>
    <div class="header">
        <c:if test="${isAdmin}">
            <div class="admin-link">
                <a href="${pageContext.request.contextPath}/fruit.jsp">返回水果管理界面</a>
            </div>
            <div class="users-link">
                <a href="${pageContext.request.contextPath}/LogoutServlet">切换用户</a>
            </div>
        </c:if>
        <c:if test="${!isAdmin}">
            <div class="cart-link">
                <a href="${pageContext.request.contextPath}/ViewCartServlet">购物车</a>
            </div>
            <div class="user-link">
                <a href="${pageContext.request.contextPath}/UsercenterServlet">个人中心</a>
            </div>
            <div class="users-link">
                <a href="${pageContext.request.contextPath}/LogoutServlet">切换用户</a>
            </div>
            <div class="user-message">
            	<a href="${pageContext.request.contextPath}/MessageServlet">用户留言</a>
            </div>
            <div class="user-order">
            	<a href="${pageContext.request.contextPath}/OrderListServlet">我的订单</a>
            </div>	
        </c:if>
    </div>   
    <div class="container">
        <c:forEach items="${requestScope.fruits}" var="fruit">
            <div class="product">
                <img src="${pageContext.request.contextPath}${fruit.cover}" alt="${fruit.name}">               
                <c:if test="${isAdmin}">
                    <div>产品名：${fruit.name}</div>
                    <div>价格：${fruit.price} 元</div>
                    <div>简介：${fruit.intro}</div>
                    <div>库存：${fruit.stock}</div> 
                    <form action="${pageContext.request.contextPath}/DeleteFruitServlet" method="post">
                        <input type="hidden" name="fruitId" value="${fruit.id}">
                        <input type="submit" value="删除">
                    </form>
                </c:if>
                
                <c:if test="${!isAdmin}">
                    <div>产品名：${fruit.name}</div>
                    <div>价格：${fruit.price} 元</div>
                    <form action="${pageContext.request.contextPath}/AddToCartServlet" method="post">
                        <input type="hidden" name="fruitId" value="${fruit.id}">
                        <input type="number" name="quantity" value="1" min="1">
                        <input type="submit" value="添加">
                    </form>
                </c:if>             
            </div>
        </c:forEach>       
    </div>
    <nav>
    <ul class="pagination">
        <li class="page-item">
            <c:choose>
                <c:when test="${p.currentPage == 1}">
                    <span class="page-link disabled">上一页</span>
                </c:when>
                <c:otherwise>
                    <a class="page-link" href="${pageContext.request.contextPath}/FruitsList?currentPage=${p.currentPage - 1}">上一页</a>
                </c:otherwise>
            </c:choose>
        </li>
        <c:if test="${p.totalPage > 0}">
            <li class="page-item"><a class="page-link" href="${pageContext.request.contextPath}/FruitsList?currentPage=1">1</a></li>
        </c:if>
        <c:if test="${p.totalPage > 1}">
            <li class="page-item"><a class="page-link" href="${pageContext.request.contextPath}/FruitsList?currentPage=2">2</a></li>
        </c:if>
        <c:if test="${p.totalPage > 2}">
            <li class="page-item"><span class="page-link">...</span></li>
        </c:if>
        <c:if test="${p.totalPage > 3}">
            <li class="page-item"><a class="page-link" href="${pageContext.request.contextPath}/FruitsList?currentPage=${p.totalPage}">${p.totalPage}</a></li>
        </c:if>
        <li class="page-item">
            <c:if test="${p.currentPage < p.totalPage}">
                <a class="page-link" href="${pageContext.request.contextPath}/FruitsList?currentPage=${p.currentPage + 1}">下一页</a>
            </c:if>
        </li>
    </ul>
</nav>

</body>
</html>