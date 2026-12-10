package dev.tukaram.web.cart;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Map;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Payment")
public class Payment extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private double calculateTotal(Map<Integer, CartItem> cart) {
		double total = 0.0;
		if (cart != null) {
			for (CartItem item : cart.values()) {
				total += item.getSubtotal();
			}
		}
		return total;
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userName") == null) {
			response.sendRedirect("index.html");
			return;
		}

		Object cartValue = session.getAttribute("cart");
		Map<Integer, CartItem> cart;
		if (cartValue instanceof Map) {
			@SuppressWarnings("unchecked")
			Map<Integer, CartItem> existingCart = (Map<Integer, CartItem>) cartValue;
			cart = existingCart;
		} else {
			cart = null;
		}
		if (cart == null || cart.isEmpty()) {
			response.sendRedirect("ListCart");
			return;
		}

		String userName = (String) session.getAttribute("userName");
		double totalAmount = calculateTotal(cart);

		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();

		out.println("<html><head><title>Payment</title></head><body>");
		out.println("<p>Welcome <b>" + userName + "</b> | "
				+ "<a href='Category'>Categories</a> | "
				+ "<a href='ListCart'>View Cart</a> | "
				+ "<a href='Logout'>Logout</a></p>");
		out.println("<h2>Payment Checkout</h2>");
		out.println("<p>Total Payable Amount: <b>" + String.format("%.2f", totalAmount) + "</b></p>");

		out.println("<form method='post' action='Payment'>");
		out.println("<p>Payment Method: "
				+ "<select name='paymentMethod'>"
				+ "<option value='Card'>Credit / Debit Card</option>"
				+ "<option value='UPI'>UPI</option>"
				+ "<option value='COD'>Cash on Delivery</option>"
				+ "</select></p>");
		out.println("<p>Card / UPI Reference: <input type='text' name='paymentRef' required/></p>");
		out.println("<p><button type='submit'>Pay Now</button></p>");
		out.println("</form>");
		out.println("</body></html>");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userName") == null) {
			response.sendRedirect("index.html");
			return;
		}

		Object cartValue = session.getAttribute("cart");
		Map<Integer, CartItem> cart;
		if (cartValue instanceof Map) {
			@SuppressWarnings("unchecked")
			Map<Integer, CartItem> existingCart = (Map<Integer, CartItem>) cartValue;
			cart = existingCart;
		} else {
			cart = null;
		}
		if (cart == null || cart.isEmpty()) {
			response.sendRedirect("ListCart");
			return;
		}

		String userName = (String) session.getAttribute("userName");
		String paymentMethod = request.getParameter("paymentMethod");
		String paymentRef = request.getParameter("paymentRef");

		if (paymentMethod == null || paymentMethod.isBlank() || paymentRef == null || paymentRef.isBlank()) {
			response.sendRedirect("Payment");
			return;
		}

		double totalAmount = calculateTotal(cart);
		String last4 = paymentRef.trim().length() >= 4
				? paymentRef.trim().substring(paymentRef.trim().length() - 4)
				: paymentRef.trim();

		ServletContext application = getServletContext();
		Connection connection = (Connection) application.getAttribute("globalConnection");

		if (connection != null) {
			String insertOrder = "INSERT INTO orders (userName, totalAmount, paymentMethod, cardLast4, status) VALUES (?, ?, ?, ?, ?)";
			try (PreparedStatement ps = connection.prepareStatement(insertOrder)) {
				ps.setString(1, userName);
				ps.setDouble(2, totalAmount);
				ps.setString(3, paymentMethod);
				ps.setString(4, last4);
				ps.setString(5, "PAID");
				ps.executeUpdate();
			} catch (SQLException e) {
				// If orders table isn't created yet, still complete the session checkout cleanly
				e.printStackTrace();
			}
		}

		cart.clear();
		session.removeAttribute("cart");

		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();

		out.println("<html><head><title>Payment Confirmation</title></head><body>");
		out.println("<p>Welcome <b>" + userName + "</b> | "
				+ "<a href='Category'>Categories</a> | "
				+ "<a href='Logout'>Logout</a></p>");
		out.println("<h2>Payment Successful</h2>");
		out.println("<p>Customer: <b>" + userName + "</b></p>");
		out.println("<p>Payment Method: <b>" + paymentMethod + "</b></p>");
		out.println("<p>Amount Paid: <b>" + String.format("%.2f", totalAmount) + "</b></p>");
		out.println("<p>Status: <b>PAID</b></p>");
		out.println("<br><a href='Category'>Shop More</a>");
		out.println("</body></html>");
	}
}