-- Création de la base de données
CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

-- Table Client
CREATE TABLE IF NOT EXISTS client (
    id INT AUTO_INCREMENT PRIMARY KEY,
    firstname VARCHAR(50) NOT NULL,
    lastname VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);

-- Table Product
CREATE TABLE IF NOT EXISTS product (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL
);

-- Table Order
CREATE TABLE IF NOT EXISTS `order` (
    id INT AUTO_INCREMENT PRIMARY KEY,
    date DATE NOT NULL,
    quantity INT NOT NULL DEFAULT 0,
    totalPrice DECIMAL(10, 2) NOT NULL,
    client_id INT NOT NULL,
    FOREIGN KEY (client_id) REFERENCES client(id) ON DELETE CASCADE
);

-- Table order_details
CREATE TABLE IF NOT EXISTS order_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    prix DECIMAL(10, 2) NOT NULL,
    quantite INT NOT NULL,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    FOREIGN KEY (order_id) REFERENCES `order`(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES product(id) ON DELETE CASCADE
);

-- Données de test
INSERT INTO client (firstname, lastname, email) VALUES
('Jean', 'Dupont', 'jean.dupont@email.com'),
('Marie', 'Martin', 'marie.martin@email.com'),
('Pierre', 'Bernard', 'pierre.bernard@email.com');

INSERT INTO product (name, description, price) VALUES
('Laptop Dell XPS', 'Ordinateur portable haute performance', 1299.99),
('Souris Logitech', 'Souris sans fil ergonomique', 29.99),
('Clavier mécanique', 'Clavier gaming RGB', 89.99),
('Écran 27 pouces', 'Moniteur 4K UHD', 349.99);

INSERT INTO `order` (date, quantity, totalPrice, client_id) VALUES
('2024-01-15', 2, 1329.98, 1),
('2024-01-20', 1, 89.99, 2),
('2024-02-05', 3, 1679.97, 3);

INSERT INTO order_details (prix, quantite, order_id, product_id) VALUES
(1299.99, 1, 1, 1),
(29.99, 1, 1, 2),
(89.99, 1, 2, 3),
(1299.99, 1, 3, 1),
(89.99, 1, 3, 3),
(289.99, 1, 3, 4);
