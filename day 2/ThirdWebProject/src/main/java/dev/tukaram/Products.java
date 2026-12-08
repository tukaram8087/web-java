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

@WebServlet("/Products")
public class Products extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	PreparedStatement psProducts = null;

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

			psProducts = connection.prepareStatement("select * from products where categoryId=?");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			throw new ServletException("Failed to initialize the servlet");
		}
	}

	@Override
	public void destroy() {
		try {
			if (psProducts != null)
				psProducts.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ResultSet result = null;
		try {
			String tmp = request.getParameter("categoryId");
			if (tmp == null || tmp.isBlank()) {
				response.sendRedirect("Category");
				return;
			}

			int categoryId = Integer.parseInt(tmp);
			psProducts.setInt(1, categoryId);
			result = psProducts.executeQuery();

			PrintWriter out = response.getWriter();
			out.println("<html>");
			out.println("<body>");
			out.println("<table border='1'>");
			out.println("<tr>");
			out.println("<td>Name</td>");
			out.println("<td>Desc</td>");
			out.println("<td>Price</td>");
			out.println("<td>Image</td>");
			out.println("</tr>");
			while (result.next()) {
				out.println("<tr>");
				out.println("<td>" + result.getString(3) + "</td>");
				out.println("<td>" + result.getString(4) + "</td>");
				out.println("<td>" + result.getString(5) + "</td>");
				out.println("<td><img src='Images/" + result.getString(6) + "' height='60px' width='60px'/></td>");
				out.println("</tr>");
			}
			out.println("</table>");
			out.println("</body>");
			out.println("</html>");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (result != null)
					result.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}