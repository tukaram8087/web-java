><%@ page import="java.util.List" %>
<%@ page import="org.bits.web.assignment_6.dao.CategoryDAO" %>
<%@ page import="org.bits.web.assignment_6.dao.ProductDAO" %>
<%@ page import="org.bits.web.assignment_6.entity.Category" %>
<%@ page import="org.bits.web.assignment_6.entity.Product" %>
<%@ page import="org.bits.web.assignment_6.entity.Users" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    Users user = (Users) session.getAttribute("loggedInUser");
    if (user == null) {
        response.sendRedirect("login.html");
        return;
    }

    int categoryId = Integer.parseInt(request.getParameter("categoryId"));
    CategoryDAO categoryDAO = (CategoryDAO) application.getAttribute("categoryDAO");
    ProductDAO productDAO = (ProductDAO) application.getAttribute("productDAO");

    Category category = categoryDAO.getCategoryById(categoryId);
    List<Product> products = productDAO.getProductsByCategoryId(categoryId);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Products - Online Shopping</title>
</head>
<body>
    <h2>Category: <%= category != null ? category.getCategoryName() : "All" %></h2>
    <p>
        <a href="category.jsp">Back to Categories</a> |
        <a href="cart.jsp">View Cart</a> |
        <a href="LogoutServlet">Logout</a>
    </p>

    <% if ("1".equals(request.getParameter("added"))) { %>
        <p style="color: green;"><strong>Item added to cart!</strong></p>
    <% } %>

    <table border="1" cellpadding="8">
        <tr>
            <th>Product Name</th>
            <th>Description</th>
            <th>Price</th>
            <th>Add to Cart</th>
        </tr>
        <% for (Product prod : products) { %>
        <tr>
            <td><%= prod.getProductName() %></td>
            <td><%= prod.getProductDescription() %></td>
            <td>₹<%= prod.getProductPrice() %></td>
            <td>
                <form action="CartServlet" method="post">
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="categoryId" value="<%= prod.getPid().getCategoryId() %>">
                    <input type="hidden" name="productId" value="<%= prod.getPid().getProductId() %>">
                    <input type="number" name="quantity" value="1" min="1" style="width: 60px;">
                    <button type="submit">Add</button>
                </form>
            </td>
        </tr>
        <% } %>
    </table>
</body>
</html>