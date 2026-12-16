-- Base de datos de la tienda PCBox (equipo ColBit). Ejecutar como root.
SET NAMES utf8mb4;
CREATE DATABASE pcbox CHARACTER SET utf8mb4;
USE pcbox;

CREATE TABLE categorias (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE productos (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    referencia   VARCHAR(20)   NOT NULL UNIQUE,
    nombre       VARCHAR(100)  NOT NULL,
    precio       DECIMAL(10,2) NOT NULL,
    stock        INT           NOT NULL,
    categoria_id INT           NOT NULL,
    FOREIGN KEY (categoria_id) REFERENCES categorias(id)
);
