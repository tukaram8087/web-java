<%@page import="org.spring.beans.Category"%>
<%@page import="java.util.Iterator"%>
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
	<tr>
		<td>Category Id</td>
		<td>Category Name</td>
		<td>Category Description</td>
	</tr>
	
	
	<%
		Iterator<Category> iter = (Iterator<Category>)request.getAttribute("allCategories");
	
		while(iter.hasNext())
		{
			Category objCategory = iter.next();
	%>
			<tr>
				<td><%=objCategory.getCategoryId() %></td>
				<td><%=objCategory.getCategoryName() %></td>
				<td><%=objCategory.getDescription() %></td>
			</tr>
	<%
		}
	%>
</table>
			
</body>
</html>