-- Datos inventados para probar. Ejecutar despues de 01_esquema.sql
SET NAMES utf8mb4;
USE pcbox;

INSERT INTO categorias (id, nombre) VALUES
(1, 'Periféricos'), (2, 'Ordenadores'), (3, 'Monitores'), (4, 'Audio');

-- Los mismos 12 productos que tiene el catálogo de la app móvil
INSERT INTO productos (id, referencia, nombre, precio, stock, categoria_id) VALUES
(1,  'PROD-001', 'Teclado mecánico',          59.90,   12, 1),
(2,  'PROD-002', 'Ratón gaming inalámbrico',  44.95,   25, 1),
(3,  'PROD-003', 'Portátil UltraBook 14',     899.00,  5,  2),
(4,  'PROD-004', 'Portátil Gaming 16',        1299.00, 3,  2),
(5,  'PROD-005', 'Monitor curvo 34',          449.90,  7,  3),
(6,  'PROD-006', 'Monitor 27 4K',             329.00,  10, 3),
(7,  'PROD-007', 'Tablet 11',                 549.00,  8,  2),
(8,  'PROD-008', 'Auriculares de diadema',    129.90,  15, 4),
(9,  'PROD-009', 'Auriculares true wireless', 79.90,   30, 4),
(10, 'PROD-010', 'Mando inalámbrico',         64.90,   18, 1),
(11, 'PROD-011', 'Webcam Full HD',            39.90,   0,  1),
(12, 'PROD-012', 'Sobremesa Ryzen 7',         999.00,  4,  2);
