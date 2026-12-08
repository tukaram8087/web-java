package dev.tukaram;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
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

@WebServlet("/Category")
public class Category extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	PreparedStatement psCategory = null;

	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		try {
//			ServletContext application= getServletContext();
//			
//			connection =(Connection ) application.getAttribute("global connection") ;
//			
//			psCategory = connection.prepareStatement("select * from category");
			ServletContext application = getServletContext();
			connection = (Connection) application.getAttribute("globalConnection");
			if (connection == null) {
			    throw new ServletException("globalConnection is null in ServletContext");
			}
			psCategory = connection.prepareStatement("select * from category");
		} catch (SQLException e) {
			e.printStackTrace();
			throw new ServletException("Failed to initialize the servlet");
		}
	}

	@Override
	public void destroy() {
		try {
			if (psCategory != null)
				psCategory.close();
			if (connection != null)
				connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ResultSet result = null;
		try {
			result = psCategory.executeQuery();
			PrintWriter out = response.getWriter();
			out.println("<html>");
			out.println("<body>");
			out.println("<table border='1'>");
			out.println("<tr>");
			out.println("<td>Name</td>");
			out.println("<td>Desc</td>");
			out.println("<td>Image</td>");
			out.println("</tr>");
			while (result.next()) {
				out.println("<tr>");
				out.println("<td><a href='Products?categoryId=" + result.getInt("categoryId") + "'>" + result.getString(2) + "</a></td>");
				out.println("<td>" + result.getString(3) + "</td>");
				out.println("<td><img src='Images/111.jpg" + result.getString(4) + "height='60px' width='60px'/></td>");				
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