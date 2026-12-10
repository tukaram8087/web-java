<%@page import="java.sql.PreparedStatement" %>
<%@page import="java.sql.Connection" %>
<%@page import="java.sql.DriverManager" %>
<%@page import="java.sql.ResultSet" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>
<body>
<%
	String userName = request.getParameter("userName");
	String pass = request.getParameter("password");
	boolean isAuthenticated = false;

	Class.forName("com.mysql.cj.jdbc.Driver");

	String sql = "SELECT * FROM users WHERE userName=? AND password=?";
	try (
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost/dac_aug", "root", "root");
		PreparedStatement psAuthenticate = connection.prepareStatement(sql);
	) {
		psAuthenticate.setString(1, userName);
		psAuthenticate.setString(2, pass);

		try (ResultSet result = psAuthenticate.executeQuery()) {
			isAuthenticated = result.next();
		}
	}

	if (isAuthenticated) {
		response.sendRedirect("category.jsp");
		return;
	} else {
%>
	<font color="red">Invalid username/password</font>
	<jsp:include page="login.jsp" />
<%
	}
%>
</body>
</html>