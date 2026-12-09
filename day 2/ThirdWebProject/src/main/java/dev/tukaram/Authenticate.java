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
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class Authenticate extends HttpServlet {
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
			throw new ServletException("Failed to initialize Authenticate servlet", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String userName = request.getParameter("userName");
		String password = request.getParameter("password");
		PrintWriter out = response.getWriter();

		if (userName == null || password == null) {
			out.println("authentication failed");
			return;
		}

		try (PreparedStatement psAuthenticate = connection
				.prepareStatement("select * from users where userName=? and password=?")) {
			psAuthenticate.setString(1, userName);
			psAuthenticate.setString(2, password);

			try (ResultSet result = psAuthenticate.executeQuery()) {
				if (result.next()) {
					HttpSession session = request.getSession(true);
					session.setAttribute("userName", userName);
					response.sendRedirect("Category");
				} else {
					out.println("authentication failed");
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			throw new ServletException("Database error during authentication", e);
		}
	}
}