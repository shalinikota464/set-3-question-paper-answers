CREATE DATABASE store_db;
USE store_db;

CREATE TABLE products (
    product_id INT,
    product_name VARCHAR(20),
    category VARCHAR(20),
    price DOUBLE,
    stock_quantity INT
);

INSERT INTO products
VALUES (101, 'Mobile', 'Electronic', 50000, 20);

SELECT * FROM products WHERE price > 1000;

UPDATE products
SET stock_quantity = 30
WHERE product_id = 101;