package dev.tukaram.web.cart;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AddCart")
public class AddCart extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userName") == null) {
			response.sendRedirect("index.html");
			return;
		}

		String catParam = request.getParameter("categoryId");
		String prodParam = request.getParameter("productId");
		String priceParam = request.getParameter("price");

		if (catParam == null || prodParam == null || priceParam == null) {
			response.sendRedirect("Category");
			return;
		}

		try {
			int categoryId = Integer.parseInt(catParam);
			int productId = Integer.parseInt(prodParam);

			ServletContext application = getServletContext();
			Connection connection = (Connection) application.getAttribute("globalConnection");
			if (connection == null) {
				throw new ServletException("Database connection is not available");
			}

			try (PreparedStatement statement = connection.prepareStatement(
					"select productName, price, productImage from products where productId=? and categoryId=?")) {
				statement.setInt(1, productId);
				statement.setInt(2, categoryId);

				try (ResultSet result = statement.executeQuery()) {
					if (!result.next()) {
						response.sendRedirect("Category");
						return;
					}

					@SuppressWarnings("unchecked")
					Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
					if (cart == null) {
						cart = new LinkedHashMap<>();
						session.setAttribute("cart", cart);
					}

					CartItem item = cart.get(productId);
					if (item == null) {
						item = new CartItem(productId, result.getString("productName"),
								result.getDouble("price"), result.getString("productImage"), 1);
						cart.put(productId, item);
					} else {
						item.setQuantity(item.getQuantity() + 1);
					}

					response.sendRedirect("ListCart");
				}
			}
		} catch (NumberFormatException e) {
			response.sendRedirect("Category");
		} catch (SQLException e) {
			throw new ServletException("Error adding product to cart", e);
		}
	}
}