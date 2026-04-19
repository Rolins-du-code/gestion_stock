CREATE DATABASE gestion_stock;
USE gestion_stock;

CREATE TABLE clients  (
    idCLient INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    telephone VARCHAR(20)
);

CREATE TABLE commandes (
    idCommande INT PRIMARY KEY AUTO_INCREMENT,
    idClient INT,
    dateCommande DATE,
    addressLivraison VARCHAR(155),
    FOREIGN KEY (idClient) REFERENCES clients(idClient)
);

CREATE TABLE produits (
    code VARCHAR(20) PRIMARY KEY ,
    libelle VARCHAR(100) NOT NULL,
    prixUnitaire DECIMAL(10, 2) NOT NULL
   
);

CREATE TABLE ligne_commandes (
    PRIMARY KEY (idCommande, code),
    idCommande INT,
    code VARCHAR(20),
    quantite INT,
    FOREIGN KEY (idCommande) REFERENCES commandes(idCommande),
    FOREIGN KEY (code) REFERENCES produits(code)
);

-- INSERTION


INSERT INTO clients (nom, prenom, telephone) VALUES ('Smith', 'Jane', '987654321'),
('Brown', 'Charlie', '555555555'),
('Johnson', 'Emily', '111222333'),
('Davis', 'Michael', '444555666'),
('wilson', 'saral', '777888999');

INSERT INTO produits (code, libelle, prixUnitaire) VALUES ('P001', 'Laptop', 1200.00),
('P002', 'Smartphone', 800.00),
('P003', 'Headphones', 150.00),
('P004', 'Monitor', 300.00),
('P005', 'Keyboard', 50.00);

INSERT INTO commandes (idClient, dateCommande, addressLivraison) VALUES (1, '2024-06-01', '123 Main St'),
(2, '2026-06-02', 'Bafoussam'),
(3, '2026-06-03', 'Yaoundé'),
(4, '2026-06-04', 'Bertoia'),
(5, '2026-06-05', 'Garoua');

INSERT INTO ligne_commandes (idCommande, code, quantite) VALUES (1, 'P001', 1),
(1, 'P003', 2),
(2, 'P002', 1),
(3, 'P004', 1),
(4, 'P005', 3),
(5, 'P001', 2);