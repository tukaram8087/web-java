<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.DriverManager"%>
<%@page import="java.sql.Connection"%>
<%@page import="java.sql.PreparedStatement"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table border="1">
<%
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection connection = DriverManager.getConnection("jdbc:mysql://localhost/dac_aug", "root", "root");
	PreparedStatement psAuthenticate = connection.prepareStatement("select * from category");
	ResultSet result = psAuthenticate.executeQuery();
	while (result.next()) {
%>
	<tr>
		<td><%=result.getString(2)%></td>
		<td><%=result.getString(3)%></td>
		<td><img src="Images/<%=result.getString(4)%>" height="60px" width="60px"/></td>
	</tr>
<%
	}
%>
</table>
</body>
</html>