<%@ page import="org.hibernate.Session" %>
<%@ page import="org.hibernate.SessionFactory" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Confirm Product</title>
</head>
<body>
    <jsp:useBean id="objProduct" type="org.bits.web.assignment7.entity.Product" scope="session" />
    <%
        SessionFactory hibernateFactory = (SessionFactory) application.getAttribute("hibernateFactory");
        try (Session hibernateSession = hibernateFactory.openSession()) {
            hibernateSession.beginTransaction();
            hibernateSession.persist(objProduct);
            hibernateSession.getTransaction().commit();
        }
    %>
    <h3>Record Saved.</h3>
    <a href="categories.jsp">View Categories &amp; Products</a>
</body>
</html>
