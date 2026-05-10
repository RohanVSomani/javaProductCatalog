
CREATE DATABASE productcatalog;

USE productcatalog;

CREATE TABLE products(

    productId INT PRIMARY KEY,

    name VARCHAR(100),

    category VARCHAR(100),

    price DOUBLE
);
