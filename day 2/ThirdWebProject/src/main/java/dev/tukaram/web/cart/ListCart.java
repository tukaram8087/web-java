package dev.tukaram.web.cart;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ListCart")
public class ListCart extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userName") == null) {
			response.sendRedirect("index.html");
			return;
		}

		String userName = (String) session.getAttribute("userName");
		Object cartValue = session.getAttribute("cart");
		Map<Integer, CartItem> cart;
		if (cartValue instanceof Map) {
			@SuppressWarnings("unchecked")
			Map<Integer, CartItem> existingCart = (Map<Integer, CartItem>) cartValue;
			cart = existingCart;
		} else {
			session.removeAttribute("cart");
			cart = null;
		}

		String action = request.getParameter("action");
		String idParam = request.getParameter("productId");
		if (cart != null && action != null && idParam != null) {
			try {
				int productId = Integer.parseInt(idParam);
				CartItem item = cart.get(productId);
				if (item != null) {
					if ("inc".equals(action)) {
						item.setQuantity(item.getQuantity() + 1);
					} else if ("dec".equals(action)) {
						if (item.getQuantity() <= 1) {
							cart.remove(productId);
						} else {
							item.setQuantity(item.getQuantity() - 1);
						}
					} else if ("remove".equals(action)) {
						cart.remove(productId);
					}
				}
			} catch (NumberFormatException ignored) {
				// Ignore malformed productId parameter
			}
		}

		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();

		out.println("<html><head><title>Shopping Cart</title></head><body>");
		out.println("<p>Welcome <b>" + userName + "</b> | "
				+ "<a href='Category'>Categories</a> | "
				+ "<a href='ListCart'>View Cart</a> | "
				+ "<a href='Logout'>Logout</a></p>");
		out.println("<h2>Your Shopping Cart</h2>");

		if (cart == null || cart.isEmpty()) {
			out.println("<p>Your cart is empty.</p>");
			out.println("<p><a href='Category'>Continue Shopping</a></p>");
			out.println("</body></html>");
			return;
		}

		out.println("<table border='1' cellpadding='8' cellspacing='0'>");
		out.println("<tr><th>Image</th><th>Product</th><th>Price</th><th>Qty</th><th>Subtotal</th><th>Action</th></tr>");

		double grandTotal = 0.0;
		for (CartItem item : cart.values()) {
			double subtotal = item.getSubtotal();
			grandTotal += subtotal;

			out.println("<tr>");
			out.println("<td><img src='Images/" + item.getProductImage() + "' width='60' height='60'/></td>");
			out.println("<td>" + item.getProductName() + "</td>");
			out.println("<td>" + String.format("%.2f", item.getPrice()) + "</td>");
			out.println("<td>"
					+ "<a href='ListCart?action=dec&productId=" + item.getProductId() + "'>-</a> "
					+ item.getQuantity() + " "
					+ "<a href='ListCart?action=inc&productId=" + item.getProductId() + "'>+</a>"
					+ "</td>");
			out.println("<td>" + String.format("%.2f", subtotal) + "</td>");
			out.println("<td><a href='ListCart?action=remove&productId=" + item.getProductId() + "'>Remove</a></td>");
			out.println("</tr>");
		}

		out.println("<tr><td colspan='4' align='right'><b>Grand Total:</b></td>"
				+ "<td colspan='2'><b>" + String.format("%.2f", grandTotal) + "</b></td></tr>");
		out.println("</table>");

		out.println("<br><a href='Category'>Continue Shopping</a> | "
				+ "<a href='Payment'>Proceed to Payment</a>");
		out.println("</body></html>");
	}
}