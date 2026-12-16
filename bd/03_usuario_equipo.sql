-- Usuario del equipo. Solo puede tocar la base de datos pcbox. Ejecutar como root.
-- Antes de ejecutarlo hay que cambiar CONTRASENA y RED (los PCs de la clase, por ejemplo 192.168.1.%).
-- Esos cambios no se suben a GitHub.
CREATE USER 'colbit'@'localhost' IDENTIFIED BY 'CONTRASENA';
CREATE USER 'colbit'@'RED'       IDENTIFIED BY 'CONTRASENA';
GRANT SELECT, INSERT, UPDATE, DELETE ON pcbox.* TO 'colbit'@'localhost';
GRANT SELECT, INSERT, UPDATE, DELETE ON pcbox.* TO 'colbit'@'RED';
