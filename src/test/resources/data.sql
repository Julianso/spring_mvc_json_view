DROP TABLE IF EXISTS itk_user CASCADE;
CREATE TABLE itk_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    city VARCHAR(255) NOT NULL
);

INSERT INTO itk_user (name, email, city) VALUES ('Yuliy', 'yuliy.v.p@gmail.com', 'Simferopol');
INSERT INTO itk_user (name, email, city) VALUES ('Tuomas', 'tuomas@yahoo.com', 'New York City');
INSERT INTO itk_user (name, email, city) VALUES ('Arron', 'arron@live.com', 'Liverpool');

DROP TABLE IF EXISTS itk_order CASCADE;
CREATE TABLE itk_order (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    status_id BIGINT,
    total_price DECIMAL(10, 2),
    user_id BIGINT,
    FOREIGN KEY (user_id) REFERENCES itk_user (id),
    FOREIGN KEY (status_id) REFERENCES itk_order_status (id)
);

INSERT INTO itk_order (status_id, total_price, user_id) VALUES (1, 600, 1);
INSERT INTO itk_order (status_id, total_price, user_id) VALUES (2, 300, 2);
INSERT INTO itk_order (status_id, total_price, user_id) VALUES (3, 1000, 3);

DROP TABLE IF EXISTS itk_order_items CASCADE;
CREATE TABLE itk_order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT,
    item VARCHAR(255),
    FOREIGN KEY (order_id) REFERENCES itk_order (id)
);

INSERT INTO itk_order_items (order_id, item) VALUES (1, 'iPhone 17 Pro Max');
INSERT INTO itk_order_items (order_id, item) VALUES (2, 'Ahmad tea bergamot');
INSERT INTO itk_order_items (order_id, item) VALUES (3, 'Playstation 5 Pro');

DROP TABLE IF EXISTS itk_order_status CASCADE;
CREATE TABLE itk_order_status (
    id BIGINT PRIMARY KEY,
    status VARCHAR(255)
);

INSERT INTO itk_order_status (id, status) VALUES (1, 'new');
INSERT INTO itk_order_status (id, status) VALUES (2, 'delivery');
INSERT INTO itk_order_status (id, status) VALUES (3, 'completed');







