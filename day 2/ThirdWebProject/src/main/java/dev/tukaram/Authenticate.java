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

public class Authenticate extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	PreparedStatement psAuthenticate = null;

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		try {
//			ServletContext application = getServletContext();
//			String driver = application.getInitParameter("driverClass");
//			String url = application.getInitParameter("url");
//			String dbUser = application.getInitParameter("dbUser");
//			String dbPwd = application.getInitParameter("dbPassword");
//
//			Class.forName(driver);
//			connection = DriverManager.getConnection(url, dbUser, dbPwd);
			ServletContext application = getServletContext();
			String driver = application.getInitParameter("driverClass");
			String url = application.getInitParameter("url");
			String dbUser = application.getInitParameter("dbUser");
			String dbPwd = application.getInitParameter("dbPassword");

			Class.forName(driver);
			connection = DriverManager.getConnection(url, dbUser, dbPwd);
			application.setAttribute("globalConnection", connection);
			psAuthenticate = connection.prepareStatement("select * from users where userName=? and password=?");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			throw new ServletException("Failed to initialize the servlet");
		}
	}

	@Override
	public void destroy() {
		try {
			if (psAuthenticate != null)
				psAuthenticate.close();
			if (connection != null)
				connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ResultSet result = null;
		try {
			psAuthenticate.clearParameters();
			String userName = request.getParameter("userName");
			String password = request.getParameter("password");
			PrintWriter out = response.getWriter();
			if (userName == null || password == null) {
				out.println("authentication failed");
				return;
			}
			psAuthenticate.setString(1, userName);
			psAuthenticate.setString(2, password);
			result = psAuthenticate.executeQuery();
			if (result.next())
				response.sendRedirect("Category");
			else
				out.println("authentication failed");
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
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
