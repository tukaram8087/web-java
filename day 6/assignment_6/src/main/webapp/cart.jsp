<%@ page import="java.util.Map" %>
<%@ page import="org.bits.web.assignment_6.dao.ProductDAO" %>
<%@ page import="org.bits.web.assignment_6.entity.Product" %>
<%@ page import="org.bits.web.assignment_6.entity.ProductId" %>
<%@ page import="org.bits.web.assignment_6.entity.Users" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    Users user = (Users) session.getAttribute("loggedInUser");
    if (user == null) {
        response.sendRedirect("login.html");
        return;
    }

    @SuppressWarnings("unchecked")
    Map<ProductId, Integer> cart = (Map<ProductId, Integer>) session.getAttribute("cart");
    ProductDAO productDAO = (ProductDAO) application.getAttribute("productDAO");
    double grandTotal = 0.0;
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Shopping Cart</title>
</head>
<body>
    <h2>Shopping Cart - <%= user.getName() %></h2>
    <p>
        <a href="category.jsp">Continue Shopping</a> |
        <a href="LogoutServlet">Logout</a>
    </p>

    <% if (cart == null || cart.isEmpty()) { %>
        <p>Your cart is empty.</p>
    <% } else { %>
        <table border="1" cellpadding="8">
            <tr>
                <th>Product</th>
                <th>Unit Price</th>
                <th>Quantity</th>
                <th>Subtotal</th>
                <th>Remove</th>
            </tr>
            <%
                for (Map.Entry<ProductId, Integer> entry : cart.entrySet()) {
                    Product prod = productDAO.getProductById(entry.getKey());
                    int qty = entry.getValue();
                    if (prod != null) {
                        double subtotal = prod.getProductPrice() * qty;
                        grandTotal += subtotal;
            %>
            <tr>
                <td><%= prod.getProductName() %></td>
                <td>₹<%= prod.getProductPrice() %></td>
                <td><%= qty %></td>
                <td>₹<%= String.format("%.2f", subtotal) %></td>
                <td>
                    <form action="CartServlet" method="post">
                        <input type="hidden" name="action" value="remove">
                        <input type="hidden" name="categoryId" value="<%= prod.getPid().getCategoryId() %>">
                        <input type="hidden" name="productId" value="<%= prod.getPid().getProductId() %>">
                        <button type="submit">Remove</button>
                    </form>
                </td>
            </tr>
            <%
                    }
                }
            %>
            <tr>
                <td colspan="3" align="right"><strong>Grand Total:</strong></td>
                <td colspan="2"><strong>₹<%= String.format("%.2f", grandTotal) %></strong></td>
            </tr>
        </table>

        <br>
        <form action="CheckoutServlet" method="post">
            <input type="hidden" name="totalAmount" value="<%= String.format("%.2f", grandTotal) %>">
            <button type="submit">Place Order</button>
        </form>
    <% } %>
</body>
</html>