package org.bits.web.assignment_6.servlet;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.bits.web.assignment_6.dao.ProductDAO;
import org.bits.web.assignment_6.entity.Product;
import org.bits.web.assignment_6.entity.ProductId;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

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

        String action = request.getParameter("action");
        Map<ProductId, Integer> cart = (Map<ProductId, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute("cart", cart);
        }

        if ("add".equals(action)) {
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            int productId = Integer.parseInt(request.getParameter("productId"));
            int qty = Integer.parseInt(request.getParameter("quantity"));

            ProductId pid = new ProductId(categoryId, productId);
            ProductDAO productDAO = (ProductDAO) getServletContext().getAttribute("productDAO");
            Product prod = productDAO.getProductById(pid);

            if (prod != null && qty > 0) {
                cart.merge(pid, qty, Integer::sum);
            }
            response.sendRedirect("products.jsp?categoryId=" + categoryId + "&added=1");
        } else if ("remove".equals(action)) {
            int categoryId = Integer.parseInt(request.getParameter("categoryId"));
            int productId = Integer.parseInt(request.getParameter("productId"));
            cart.remove(new ProductId(categoryId, productId));
            response.sendRedirect("cart.jsp");
        } else if ("clear".equals(action)) {
            cart.clear();
            response.sendRedirect("cart.jsp");
        } else {
            response.sendRedirect("category.jsp");
        }
    }
}