<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<jsp:useBean id="objuser" scope="session" type="dev.tukaram.beans.UserBeans"/>
<%
	//ps.setString(1, objuser.getUserName());
%>
<jsp:getProperty property="userName" name="objuser"/>
</body>
</html>