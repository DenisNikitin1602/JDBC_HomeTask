CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    product_name VARCHAR(255)
);

INSERT INTO users (name, product_name) VALUES
('Ivan', 'Laptop'),
('Anna', 'Smartphone'),
('Alexey', 'Tablet');
