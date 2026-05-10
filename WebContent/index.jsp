<%@ page import="java.util.*,dao.ProductDAO,model.Product" %>

<html>

<head>

    <title>Product Catalog</title>

    <link rel="stylesheet" href="style.css">

</head>

<body>

<div class="container">

<h1>Product Catalog</h1>

<div class="top-buttons">

    <a href="addProduct.jsp">
        <button>Add Product</button>
    </a>

    <a href="compare.jsp">
        <button>Compare Products</button>
    </a>

</div>

<div class="filter-buttons">

    <a href="index.jsp?category=All">
        <button>Show All</button>
    </a>

    <a href="index.jsp?category=Electronics">
        <button>Electronics</button>
    </a>

    <a href="index.jsp?category=Fashion">
        <button>Fashion</button>
    </a>

    <a href="index.jsp?category=Books">
        <button>Books</button>
    </a>

</div>

<br>

<table>

<tr>

    <th>ID</th>
    <th>Name</th>
    <th>Category</th>
    <th>Price</th>
    <th>Actions</th>

</tr>

<%

ArrayList<Product> list = ProductDAO.getAllProducts();

String selectedCategory =
        request.getParameter("category");

for(Product p : list) {

    boolean showProduct = true;

    if(selectedCategory != null
        && !selectedCategory.equals("All")) {

        if(!p.getCategory().equalsIgnoreCase(selectedCategory)) {

            showProduct = false;
        }
    }

    if(showProduct) {

%>

<tr>

<td><%= p.getProductId() %></td>

<td><%= p.getName() %></td>

<td><%= p.getCategory() %></td>

<td>₹<%= p.getPrice() %></td>

<td>

    <a href="updateProduct.jsp?id=<%= p.getProductId() %>">
        <button>Edit</button>
    </a>

    <a href="DeleteProductServlet?id=<%= p.getProductId() %>">
        <button class="delete-btn">Delete</button>
    </a>

</td>

</tr>

<%
    }
}
%>

</table>

</div>

</body>

</html>