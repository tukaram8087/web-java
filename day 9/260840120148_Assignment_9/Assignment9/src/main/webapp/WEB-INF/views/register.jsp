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
	<form:form action="validateuser" modelAttribute="objUser">
		User Name : <form:input path="userName"/><br>
		<form:errors path="userName" cssStyle="color:red"></form:errors>
		
		Password  : <form:password path="password"/>
		<form:errors path="password" cssStyle="color:red"></form:errors>
		
		Name      : <form:input path="name"/>
		<form:errors path="name" cssStyle="color:red"></form:errors>
		
		Email     : <form:input path="email"/>
		<form:errors path="email" cssStyle="color:red"></form:errors>
		
		<form:button>Register</form:button>
	</form:form>
	
</body>
</html>