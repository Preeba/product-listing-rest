DROP TABLE IF EXISTS products;

CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    created_at TIMESTAMP(6) WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    name VARCHAR(255) NOT NULL,
    price NUMERIC(38,2) NOT NULL
);

-- Sample data insert
INSERT INTO products (name, price) VALUES
('Chrome Toaster', 100),
('Copper Kettle', 49.99),
('Mixing Bowl', 20);
