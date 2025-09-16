DROP DATABASE IF EXISTS DBProyectoAutomotriz;
CREATE DATABASE DBProyectoAutomotriz;
USE DBProyectoAutomotriz;

-- Entidad Automovil
CREATE TABLE carros (
    id INT NOT NULL AUTO_INCREMENT,
    marca VARCHAR(50),
    modelo VARCHAR(50),
    anio INT,
    color VARCHAR(50),
    primary key pk_id(id)
);

-- Entidad Proveedor
CREATE TABLE proveedores (
    id INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100),
    contacto VARCHAR(100) UNIQUE,
    primary key pk_id(id)
);

-- Entidad Repuesto
CREATE TABLE repuestos (
    id INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(100),
    descripcion VARCHAR(255),
    precio DECIMAL(10, 2),
    stock INT,
    proveedor_id INT,
    primary key pk_id(id),
    FOREIGN KEY (proveedor_id) REFERENCES proveedores(id)
);

-- Entidad Venta
CREATE TABLE ventas (
    id INT NOT NULL AUTO_INCREMENT,
    fecha_venta DATE,
    total DECIMAL(10, 2),
    repuesto_id INT,
    primary key pk_id(id),
    FOREIGN KEY (repuesto_id) REFERENCES repuestos(id)
);


INSERT INTO carros (marca, modelo, anio, color) VALUES 
('Toyota', 'Corolla', 2020, 'Blanco'),
('Honda', 'Civic', 2021, 'Negro'),
('Ford', 'Ranger', 2019, 'Rojo');

INSERT INTO proveedores (nombre, contacto) VALUES
('Repuestos Centro', 'repuestoscentro@gmail.com'),
('AutoPartes Express', 'ventas@autopartesexpress.com'),
('Distribuidora Global', 'info@distribuidoraglobal.com');

INSERT INTO repuestos (nombre, descripcion, precio, stock, proveedor_id) VALUES
('Batería 12V', 'Batería de larga duración para automóvil', 120.50, 15, 1),
('Filtro de aceite', 'Filtro compatible con varios modelos de autos', 15.75, 50, 2),
('Pastillas de freno', 'Juego de pastillas delanteras de freno', 45.00, 30, 3);

INSERT INTO ventas (fecha_venta, total, repuesto_id) VALUES
('2025-09-01', 120.50, 1),
('2025-09-05', 15.75, 2),
('2025-09-10', 90.00, 3); 