<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Review Product</title>
</head>
<body>
    <h2>Review Product</h2>
    <jsp:useBean id="objProductId" class="org.bits.web.assignment7.entity.ProductId" scope="session" />
    <jsp:useBean id="objProduct" class="org.bits.web.assignment7.entity.Product" scope="session" />
    <jsp:setProperty property="*" name="objProductId" />
    <jsp:setProperty property="*" name="objProduct" />
    <%
        objProduct.setPid(objProductId);
    %>
    Category ID : <jsp:getProperty property="categoryId" name="objProductId" /><br>
    Product ID : <jsp:getProperty property="productId" name="objProductId" /><br>
    Name : <jsp:getProperty property="productName" name="objProduct" /><br>
    Description : <jsp:getProperty property="productDescription" name="objProduct" /><br>
    Price : <jsp:getProperty property="productPrice" name="objProduct" /><br><br>

    <a href="confirmproduct.jsp">Confirm</a>
</body>
</html>
