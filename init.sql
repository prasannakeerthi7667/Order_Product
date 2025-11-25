DROP TABLE order_item;
DROP TABLE ORDERS;
DROP TABLE PRODUCT;

CREATE TABLE product (
    product_id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price_range FLOAT NOT NULL
);

CREATE TABLE orders (
    order_id INT IDENTITY(1,1) PRIMARY KEY,
    ordered_date DATETIMEOFFSET NOT NULL,
    status VARCHAR(50),
    total_amount FLOAT NOT NULL
);

CREATE TABLE order_item (
    order_item_id INT IDENTITY(1,1) PRIMARY KEY,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    price FLOAT NOT NULL,

    CONSTRAINT fk_order_item_order
        FOREIGN KEY (order_id) REFERENCES orders(order_id),

    CONSTRAINT fk_order_item_product
        FOREIGN KEY (product_id) REFERENCES product(product_id)
);