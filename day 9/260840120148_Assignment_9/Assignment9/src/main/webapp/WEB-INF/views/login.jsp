<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form:form action="authenticate" modelAttribute="objUser">
		UserName : <form:input path="userName" />
		Password : <form:password path="password"/>
		<form:button>Submit</form:button>
	</form:form>
	<a href="/newUser">New User?</a>
</body>
</html>