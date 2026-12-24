<%@ page import="java.util.List" %>
<%@ page import="org.bits.web.beans.CategoryBean" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="/FirstTag.tld" prefix="dateTag" %>
<%@ taglib uri="/SQL.tld" prefix="cdac" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>JSP Tag Libraries Assignment</title>
</head>
<body>
    <p>Current Time: <dateTag:date /></p>

    <table border="1">
        <thead>
            <tr>
                <th>Category ID</th>
                <th>Category Name</th>
                <th>Description</th>
                <th>Image URL</th>
            </tr>
        </thead>
        <tbody>
            <cdac:connect
                driverClass="com.mysql.cj.jdbc.Driver"
                url="jdbc:mysql://localhost/dac_aug"
                userName="root"
                password="root"
                query="select * from category">
                <%
                    @SuppressWarnings("unchecked")
                    List<CategoryBean> list = (List<CategoryBean>) session.getAttribute("result");
                    if (list != null) {
                        for (CategoryBean bean : list) {
                %>
                <tr>
                    <td><%= bean.getCategoryId() %></td>
                    <td><%= bean.getCategoryName() %></td>
                    <td><%= bean.getCategoryDescription() %></td>
                    <td><%= bean.getCategoryImageUrl() %></td>
                </tr>
                <%
                        }
                    }
                %>
            </cdac:connect>
        </tbody>
    </table>
</body>
</html>