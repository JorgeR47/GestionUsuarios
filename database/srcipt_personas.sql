CREATE DATABASE IF NOT EXISTS gestion_usuarios
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE gestion_usuarios;

CREATE TABLE IF NOT EXISTS Persona (
    id INT NOT NULL AUTO_INCREMENT,
    cedula VARCHAR(20) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
);

INSERT INTO Persona (cedula, nombre, apellido) VALUES
    ('0102030405', 'Sofía', 'Mendoza'),
    ('1718192021', 'Mateo', 'Villalobos'),
    ('0912345678', 'Valentina', 'Castillo'),
    ('1104567890', 'Diego', 'Ramos'),
    ('0509876543', 'Camila', 'Paredes');

SELECT * FROM Persona;