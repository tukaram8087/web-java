package org.bits.web.assignment_6.servlet;

import java.io.IOException;
import java.util.Map;
import org.bits.web.assignment_6.entity.ProductId;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.html");
            return;
        }

        Map<ProductId, Integer> cart = (Map<ProductId, Integer>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect("cart.jsp");
            return;
        }

        String totalAmount = request.getParameter("totalAmount");
        session.setAttribute("lastOrderTotal", totalAmount);
        cart.clear();
        response.sendRedirect("orderSuccess.jsp");
    }
}