<%@ page import="org.bits.web.assignment_6.entity.Users" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    Users user = (Users) session.getAttribute("loggedInUser");
    if (user == null) {
        response.sendRedirect("login.html");
        return;
    }
    String total = (String) session.getAttribute("lastOrderTotal");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order Confirmation</title>
</head>
<body>
    <h2>Thank you for your order, <%= user.getName() %>!</h2>
    <p>Total Amount Paid: <strong>₹<%= total != null ? total : "0.00" %></strong></p>
    <p>
        <a href="category.jsp">Shop More</a> |
        <a href="LogoutServlet">Logout</a>
    </p>
</body>
</html>