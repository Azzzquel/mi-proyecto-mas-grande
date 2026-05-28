-- 1. Crear la Base de Datos
CREATE DATABASE GorditasAppDB;

USE GorditasAppDB;


-- 2. Crear Tabla Productos
--CREATE TABLE Productos (
--    id_producto INT IDENTITY(1,1) PRIMARY KEY,
--    nombre VARCHAR(50) NOT NULL,
--    precio DECIMAL(10,2) NOT NULL,
--    disponible BIT DEFAULT 1
--);

---- 3. Crear Tabla Pedidos
--CREATE TABLE Pedidos (
--    id_pedido INT IDENTITY(1,1) PRIMARY KEY,
--    nombre_alumno VARCHAR(100) NOT NULL,
--    telefono_alumno VARCHAR(15) NOT NULL, -- Usamos varchar para evitar desbordamientos
--    fecha_hora DATETIME DEFAULT GETDATE(),
--    estatus VARCHAR(20) DEFAULT 'Pendiente', -- Pendiente, En Preparacion, Listo, Entregado
--    total DECIMAL(10,2) NOT NULL
--);

---- 4. Crear Tabla Detalle_Pedidos
--CREATE TABLE Detalle_Pedidos (
--    id_detalle INT IDENTITY(1,1) PRIMARY KEY,
--    id_pedido INT FOREIGN KEY REFERENCES Pedidos(id_pedido),
--    id_producto INT FOREIGN KEY REFERENCES Productos(id_producto),
--    cantidad INT NOT NULL,
--    subtotal DECIMAL(10,2) NOT NULL
--);

-- 5. Insertar menú inicial de prueba
INSERT INTO Productos (nombre, precio) VALUES 
('Gordita de Chicharrón Prensado', 20.00),
('Gordita de Deshebrada', 20.00),
('Gordita de Requesón', 18.00),
('Gordita de Frijoles con Queso', 18.00),
('Gordita de Asado', 20.00),
('Refresco 600ml', 18.00),
('Agua Fresca', 15.00);

select * from Pedidos;


select * from Detalle_Pedidos;