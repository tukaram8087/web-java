package dev.tukaram;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Products")
public class Products extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null;

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		try {
			ServletContext application = getServletContext();
			connection = (Connection) application.getAttribute("globalConnection");
			if (connection == null) {
				String driver = application.getInitParameter("driverClass");
				String url = application.getInitParameter("url");
				String dbUser = application.getInitParameter("dbUser");
				String dbPwd = application.getInitParameter("dbPassword");

				Class.forName(driver);
				connection = DriverManager.getConnection(url, dbUser, dbPwd);
				application.setAttribute("globalConnection", connection);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			throw new ServletException("Failed to initialize Products servlet", e);
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("userName") == null) {
			response.sendRedirect("index.html");
			return;
		}

		String tmp = request.getParameter("categoryId");
		if (tmp == null || tmp.isBlank()) {
			response.sendRedirect("Category");
			return;
		}

		int categoryId;
		try {
			categoryId = Integer.parseInt(tmp);
		} catch (NumberFormatException e) {
			response.sendRedirect("Category");
			return;
		}

		try (PreparedStatement psProducts = connection.prepareStatement("select * from products where categoryId=?")) {
			psProducts.setInt(1, categoryId);

			try (ResultSet result = psProducts.executeQuery()) {
				PrintWriter out = response.getWriter();
				out.println("<html>");
				out.println("<body>");
				out.println("Welcome <b>" + session.getAttribute("userName")
						+ "</b> | <a href='Category'>Categories</a> | <a href='ListCart'>View Cart</a> | <a href='Logout'>Logout</a><br/><br/>");
				out.println("<table border='1'>");
				out.println("<tr>");
				out.println("<td>Name</td>");
				out.println("<td>Desc</td>");
				out.println("<td>Price</td>");
				out.println("<td>Image</td>");
				out.println("<td>Action</td>");
				out.println("</tr>");
				while (result.next()) {
					int prodId = result.getInt(2);
					float price = result.getFloat(5);
					out.println("<tr>");
					out.println("<td>" + result.getString(3) + "</td>");
					out.println("<td>" + result.getString(4) + "</td>");
					out.println("<td>" + price + "</td>");
					out.println("<td><img src='Images/" + result.getString(6) + "' height='60px' width='60px'/></td>");
					out.println("<td><a href='AddCart?categoryId=" + categoryId + "&productId=" + prodId + "&price="
							+ price + "'>Add to Cart</a></td>");
					out.println("</tr>");
				}
				out.println("</table>");
				out.println("</body>");
				out.println("</html>");
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new ServletException("Error loading products", e);
		}
	}
}