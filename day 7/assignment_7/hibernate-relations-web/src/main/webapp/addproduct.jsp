<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Product</title>
</head>
<body>
    <h2>Add Product</h2>
    <form action="reviewproduct.jsp" method="post">
        Category Id : <input type="text" name="categoryId" required><br><br>
        Product Id : <input type="text" name="productId" required><br><br>
        Product Name : <input type="text" name="productName" required><br><br>
        Description : <input type="text" name="productDescription" required><br><br>
        ImageURL : <input type="text" name="productImageUrl"><br><br>
        Price : <input type="text" name="productPrice" required><br><br>
        <input type="submit" value="Review">
    </form>
</body>
</html>
