<%@ page import="java.util.List" %>
<%@ page import="org.bits.web.assignment_6.dao.CategoryDAO" %>
<%@ page import="org.bits.web.assignment_6.entity.Category" %>
<%@ page import="org.bits.web.assignment_6.entity.Users" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    Users user = (Users) session.getAttribute("loggedInUser");
    if (user == null) {
        response.sendRedirect("login.html");
        return;
    }
    CategoryDAO categoryDAO = (CategoryDAO) application.getAttribute("categoryDAO");
    List<Category> categories = categoryDAO.getAllCategories();
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Categories - Online Shopping</title>
</head>
<body>
    <h2>Welcome, <%= user.getName() %>!</h2>
    <p>
        <a href="cart.jsp">View Cart</a> |
        <a href="LogoutServlet">Logout</a>
    </p>

    <h3>Product Categories</h3>
    <table border="1" cellpadding="8">
        <tr>
            <th>ID</th>
            <th>Category</th>
            <th>Description</th>
            <th>Action</th>
        </tr>
        <% for (Category cat : categories) { %>
        <tr>
            <td><%= cat.getCategoryId() %></td>
            <td><%= cat.getCategoryName() %></td>
            <td><%= cat.getCategoryDescription() %></td>
            <td>
                <a href="products.jsp?categoryId=<%= cat.getCategoryId() %>">Browse Products</a>
            </td>
        </tr>
        <% } %>
    </table>
</body>
</html>