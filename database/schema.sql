DROP DATABASE IF EXISTS hps_db;
CREATE DATABASE hps_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hps_db;

CREATE TABLE admin (
                       idadmin INT PRIMARY KEY AUTO_INCREMENT,
                       nom VARCHAR(50) NOT NULL,
                       prenom VARCHAR(50) NOT NULL,
                       email VARCHAR(100) NOT NULL UNIQUE,
                       mdp VARCHAR(255) NOT NULL
);