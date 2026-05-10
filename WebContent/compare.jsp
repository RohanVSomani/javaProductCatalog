
<%@ page import="java.util.*,dao.ProductDAO,model.Product" %>

<html>
<head>
    <title>Compare Products</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>

<div class="container">

<h1>Compare Products</h1>

<table>

<tr>
    <th>ID</th>
    <th>Name</th>
    <th>Category</th>
    <th>Price</th>
</tr>

<%
ArrayList<Product> list = ProductDAO.getAllProducts();

for(Product p : list) {
%>

<tr>

    <td><%= p.getProductId() %></td>

    <td><%= p.getName() %></td>

    <td><%= p.getCategory() %></td>

    <td>₹<%= p.getPrice() %></td>

</tr>

<% } %>

</table>

<br>

<a href="index.jsp">
    <button>Back To Catalog</button>
</a>

</div>

</body>
</html>
