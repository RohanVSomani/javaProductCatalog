
<%@ page import="dao.ProductDAO,model.Product" %>

<%
    int id = Integer.parseInt(request.getParameter("id"));
    Product p = ProductDAO.getProductById(id);
%>

<html>
<head>
    <title>Update Product</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>

<div class="form-container">

<h1>Update Product</h1>

<form action="UpdateProductServlet" method="post">

    <input type="number"
           name="productId"
           value="<%= p.getProductId() %>"
           readonly>

    <input type="text"
           name="name"
           value="<%= p.getName() %>">

    <input type="text"
           name="category"
           value="<%= p.getCategory() %>">

    <input type="number"
           step="0.01"
           name="price"
           value="<%= p.getPrice() %>">

    <button type="submit">
        Update Product
    </button>

</form>

<a href="index.jsp">
    <button>Back</button>
</a>

</div>

</body>
</html>
