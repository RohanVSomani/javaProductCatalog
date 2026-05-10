
<html>
<head>
    <title>Add Product</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>

<div class="form-container">

<h1>Add Product</h1>

<form action="AddProductServlet" method="post">

    <input type="number"
           name="productId"
           placeholder="Product ID"
           required>

    <input type="text"
           name="name"
           placeholder="Product Name"
           required>

    <input type="text"
           name="category"
           placeholder="Category"
           required>

    <input type="number"
           step="0.01"
           name="price"
           placeholder="Price"
           required>

    <button type="submit">
        Add Product
    </button>

</form>

<a href="index.jsp">
    <button>Back</button>
</a>

</div>

</body>
</html>
