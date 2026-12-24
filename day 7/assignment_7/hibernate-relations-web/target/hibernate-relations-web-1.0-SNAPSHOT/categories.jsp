<%@ page import="java.util.Set" %>
<%@ page import="java.util.List" %>
<%@ page import="org.bits.web.assignment7.dao.CategoryDAO" %>
<%@ page import="org.bits.web.assignment7.entity.Product" %>
<%@ page import="org.bits.web.assignment7.entity.Category" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Categories &amp; Products</title>
</head>
<body>
    <h2>Categories and Products (@OneToMany)</h2>
    <p><a href="addproduct.jsp">Add New Product</a></p>
    <table border="1" cellpadding="6">
        <tr>
            <th>Category Name</th>
            <th>Description</th>
            <th>Products</th>
        </tr>
        <%
            CategoryDAO categoryDao = (CategoryDAO) application.getAttribute("categoryDAO");
            List<Category> resultCategory = categoryDao.getAllCategories();
            for (Category objCategory : resultCategory) {
        %>
        <tr>
            <td><%= objCategory.getCategoryName() %></td>
            <td><%= objCategory.getCategoryDescription() %></td>
            <td>
                <table border="1" cellpadding="4">
                    <%
                        Set<Product> allProducts = objCategory.getProducts();
                        if (allProducts != null) {
                            for (Product objProduct : allProducts) {
                    %>
                    <tr>
                        <td><%= objProduct.getProductName() %></td>
                        <td><%= objProduct.getProductDescription() %></td>
                        <td><%= objProduct.getProductPrice() %></td>
                    </tr>
                    <%
                            }
                        }
                    %>
                </table>
            </td>
        </tr>
        <% } %>
    </table>
</body>
</html>
