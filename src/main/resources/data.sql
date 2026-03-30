DROP TABLE IF EXISTS itk_customer;
CREATE TABLE IF NOT EXISTS itk_customer (
    customer_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    contact_number VARCHAR(255) NOT NULL
);

INSERT INTO itk_customer (first_name, last_name, email, contact_number) VALUES ('Yuliy', 'Polyakov', 'yuliy.v.p@gmail.com', '+79181234556');
INSERT INTO itk_customer (first_name, last_name, email, contact_number) VALUES ('Tuomas', 'Newman', 'tuomas@yahoo.com', '+91234567812');
INSERT INTO itk_customer (first_name, last_name, email, contact_number) VALUES ('Arron', 'Brown', 'arron@live.com', '+67891234567');

DROP TABLE IF EXISTS itk_order_status;
CREATE TABLE IF NOT EXISTS itk_order_status (
    id BIGINT PRIMARY KEY,
    status VARCHAR(255)
);

INSERT INTO itk_order_status (id, status) VALUES (1, 'new');
INSERT INTO itk_order_status (id, status) VALUES (2, 'delivery');
INSERT INTO itk_order_status (id, status) VALUES (3, 'completed');

DROP TABLE IF EXISTS itk_product;
CREATE TABLE IF NOT EXISTS itk_product (
    product_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    price DECIMAL NOT NULL,
    quantity_in_stock INT NOT NULL
);

INSERT INTO itk_product (name, description, price, quantity_in_stock) VALUES ('Jacobs coffee', '', 5, 25);
INSERT INTO itk_product (name, description, price, quantity_in_stock) VALUES ('Azer tea', '', 3, 10);
INSERT INTO itk_product (name, description, price, quantity_in_stock) VALUES ('Sugar', '', 1, 15);

DROP TABLE IF EXISTS itk_order;
CREATE TABLE IF NOT EXISTS itk_order (
    order_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    status_id BIGINT,
    order_date DATE,
    shipping_address VARCHAR(512),
    total_price DECIMAL(10, 2),
    customer_id BIGINT,
    FOREIGN KEY (customer_id) REFERENCES itk_customer (customer_id),
    FOREIGN KEY (status_id) REFERENCES itk_order_status (id)
);

INSERT INTO itk_order (status_id, order_date, shipping_address, total_price, customer_id) VALUES (1, NOW(), 'Sevastopol, Victory street, 5', 5, 1);
INSERT INTO itk_order (status_id, order_date, shipping_address, total_price, customer_id) VALUES (2, NOW(), 'Yalta, Shevchenko street, 12', 6, 2);
INSERT INTO itk_order (status_id, order_date, shipping_address, total_price, customer_id) VALUES (3, NOW(), 'Moscow, Red Square, 1', 3, 3);

DROP TABLE IF EXISTS itk_order_products;
CREATE TABLE IF NOT EXISTS itk_order_products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT,
    product_id BIGINT,
    FOREIGN KEY (order_id) REFERENCES itk_order (order_id),
    FOREIGN KEY (product_id) REFERENCES itk_product (product_id)
);

INSERT INTO itk_order_products (order_id, product_id) VALUES (1, 1);
INSERT INTO itk_order_products (order_id, product_id) VALUES (2, 2);
INSERT INTO itk_order_products (order_id, product_id) VALUES (3, 3);