<%@page import="java.util.Set"%>
<%@page import="org.pojo.Product"%>
<%@page import="java.util.List"%>
<%@page import="org.pojo.Category"%>
<%@page import="org.daos.CategoryDAOImpl"%>
<%@page import="org.daos.CategoryDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Categories and Products</title>
</head>
<body>

<table border="1">
	<tr>
		<th>Category Name</th>
		<th>Category Description</th>
		<th>Products</th>
	</tr>
	
	<%
		CategoryDAO categorydao = new CategoryDAOImpl(application);
		List<Category> allCategories = categorydao.getAllCategories();
	
		if (allCategories != null) {
			for (Category objCategory : allCategories) {
	%>
		<tr>
			<td><%= objCategory.getCategoryName() %></td>
			<td><%= objCategory.getDescription() %></td>
			<td>
				<%
					Set<Product> allProducts = objCategory.getProducts();
					if (allProducts != null && !allProducts.isEmpty()) {
				%>
					<ul>
					<%
						for (Product objProduct : allProducts) {
					%>
						<li><%= objProduct.getProductName() %></li>
					<%
						}
					%>
					</ul>
				<%
					} else {
						out.print("No products available");
					}
				%>
			</td>
		</tr>
	<%
			}
		}
	%>
</table>

</body>
</html>