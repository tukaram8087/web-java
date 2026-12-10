<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	
	<jsp:useBean id="objUser" class="dev.tukaram.beans.UserBeans" scope="session"> </jsp:useBean>
	<jsp:setProperty property="*" name="objUser"/>
	User Name <jsp:getProperty property="userName" name="objUser"/> <br/>
	Name <jsp:getProperty property="name" name="objUser"/> <br/>
	
	Email <jsp:getProperty property="email" name="objUser"/> <br/>
	
	<a href= 'confirm.jsp'>Confirm</a>
	<a href='newuser.sjp'>Cancel</a>
</body>
</html>