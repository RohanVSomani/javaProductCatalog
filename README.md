# Product Catalog Management System

A Java JSP JDBC based Product Catalog Management System built using:

- Java
- JSP
- Servlets
- JDBC
- MySQL
- Apache Tomcat
- HTML
- CSS

---

# Features

## Product Management

- Add Products
- Update Products
- Delete Products
- View Products

---

## Product Filtering

- Show All Products
- Electronics Filter
- Fashion Filter
- Books Filter

---

## Product Comparison

- Compare Products Page

---

## Database Features

- MySQL Database Integration
- JDBC Connectivity
- Dynamic Product Storage

---

## UI Features

- Modern Minimal UI
- Proper Table Layout
- Responsive Buttons
- Category Filtering Buttons

---

# Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend Logic |
| JSP | Frontend Pages |
| Servlets | Request Handling |
| JDBC | Database Connectivity |
| MySQL | Database |
| Apache Tomcat 9 | Web Server |
| HTML/CSS | UI Design |

---

# Project Structure

```plaintext
ProductCatalog/

├── src/

│   ├── dao/
│   │   └── ProductDAO.java
│   │
│   ├── db/
│   │   └── DBConnection.java
│   │
│   ├── model/
│   │   └── Product.java
│   │
│   └── servlet/
│       ├── AddProductServlet.java
│       ├── DeleteProductServlet.java
│       └── UpdateProductServlet.java
│
├── webapp/
│   ├── index.jsp
│   ├── addProduct.jsp
│   ├── updateProduct.jsp
│   ├── compare.jsp
│   ├── style.css
│   │
│   └── WEB-INF/
│       ├── web.xml
│       ├── classes/
│       └── lib/
│           ├── mysql-connector-j-8.4.0.jar
│           └── javax.servlet-api-4.0.1.jar
```

---

# Software Requirements

- Java JDK 17+
- Apache Tomcat 9
- MySQL Server
- VS Code / Eclipse
- MySQL Workbench

---

# Database Setup

Open MySQL Workbench and run:

```sql
CREATE DATABASE productcatalog;

USE productcatalog;

CREATE TABLE products(

    productId INT PRIMARY KEY,

    name VARCHAR(100),

    category VARCHAR(100),

    price DOUBLE
);
```

---

# Required JAR Files

Place these inside:

```plaintext
webapp/WEB-INF/lib
```

Required jars:

- mysql-connector-j-8.4.0.jar
- javax.servlet-api-4.0.1.jar

---

# DBConnection Configuration

Update your database credentials inside:

```plaintext
src/db/DBConnection.java
```

Example:

```java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/productcatalog",
    "root",
    "root123"
);
```

---

# Compilation Command

Open terminal in project root and run:

```bash
javac -cp "C:\Tomcat\lib\servlet-api.jar;webapp\WEB-INF\lib\*" -d webapp\WEB-INF\classes src\db\DBConnection.java src\model\Product.java src\dao\ProductDAO.java src\servlet\*.java
```

---

# Deployment Steps

## Step 1

Go to:

```plaintext
C:\Tomcat\webapps
```

Create folder:

```plaintext
ProductCatalog
```

---

## Step 2

Copy everything INSIDE:

```plaintext
webapp
```

to:

```plaintext
C:\Tomcat\webapps\ProductCatalog
```

---

## Step 3

Restart Tomcat.

---

# Run Project

Open browser:

```plaintext
http://localhost:8090/ProductCatalog/
```

---

# Main Functionalities

## Add Product

Allows admin to add products to database.

---

## Edit Product

Update product details dynamically.

---

## Delete Product

Remove products from catalog.

---

## Category Filtering

Display products based on selected category.

---

## Compare Products

View all products in comparison page.

---

# Sample Product Data

```sql
INSERT INTO products VALUES
(101,'Laptop','Electronics',55000),
(102,'Mobile','Electronics',25000),
(103,'Shoes','Fashion',3000),
(104,'Java Book','Books',700);
```

---

# Important Notes

- Use Tomcat 9 only
- Use javax.servlet-api-4.0.1.jar
- Use javax.servlet imports
- Keep jars inside WEB-INF/lib
- Keep compiled .class files inside WEB-INF/classes

---

# Future Enhancements

- User Authentication
- Product Images
- Search Functionality
- Product Sorting
- Admin Dashboard
- Product Rating System
- Export Products to PDF
- Product Stock Management

---

# Author

Product Catalog Management System using JSP, Servlets, JDBC and MySQL.