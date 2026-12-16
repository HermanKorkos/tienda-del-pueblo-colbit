# Laboratorio 1. Conexión JDBC con la base de datos de PCBox

Equipo ColBit, 2DAM3. Herman Korkos, Samay Joseph y Unai Garcia

## Qué hemos hecho

Hemos conectado una aplicación Java con la base de datos `pcbox`, que tiene los 12 productos del catálogo de la app móvil. La base de datos está en MySQL 8, en el PC de clase de Herman, que hace de servidor para todo el equipo.

## Cómo se configura

1. En el servidor, ejecutar como root los tres scripts de la carpeta `bd` en orden. En el tercero hay que poner antes la contraseña y la red.
2. En la carpeta `servidor`, copiar `config.example.properties` con el nombre `config.properties` y poner los datos reales. Si MySQL está en el mismo PC, la IP es `localhost`.
3. En Eclipse, File > Import > Maven > Existing Maven Projects.
4. Ejecutar `Main` para usar el menú o `Pruebas` para ver todas las comprobaciones seguidas.

`config.properties` está en `.gitignore`, así la IP y la contraseña no llegan al repositorio. El usuario `colbit` solo tiene permisos en la base de datos `pcbox` y solo entra desde el propio servidor o desde la red de clase.

## Tablas

| Tabla | Columnas |
|---|---|
| `categorias` | id, nombre |
| `productos` | id, referencia, nombre, precio, stock, categoria_id |

Una categoría tiene muchos productos. `categoria_id` es la clave ajena que las une.

## Clases

| Clase | Qué hace |
|---|---|
| `Conexion` | Lee `config.properties` y abre la conexión |
| `ConsultasProducto` | Tiene las consultas SQL |
| `Main` | Menú por consola |
| `Pruebas` | Comprueba todo |

## Consultas

| Método | SQL |
|---|---|
| `listarTodos` | `SELECT * FROM productos ORDER BY id` |
| `buscarPorId` | `SELECT * FROM productos WHERE id = ?` |
| `buscarPorNombre` | `SELECT * FROM productos WHERE nombre LIKE ? ORDER BY nombre` |
| `listarConCategoria` | `SELECT p.nombre, p.precio, c.nombre AS categoria FROM productos p JOIN categorias c ON p.categoria_id = c.id ORDER BY c.nombre, p.nombre` |

Todas usan `PreparedStatement` y se cierran solas con try-with-resources.

## Comprobaciones

| Prueba | Resultado |
|---|---|
| Conexión | Conecta con MySQL 8.0.44 |
| Todos los productos | 12 filas |
| Buscar el id 5 | Monitor curvo 34 |
| Buscar "portatil" | 2 portátiles |
| JOIN | 12 productos con su categoría |
| Buscar el id 999 | Dice que no hay resultados |
| Inyección SQL con `' OR '1'='1` | No devuelve nada |
| Puerto que no existe | Error controlado, el programa no se rompe |

La salida completa está en `evidencias/salida_pruebas.txt` y la captura en `evidencias/pruebas.png`.

## Problemas que hemos encontrado

- El usuario `dam` de clase solo podía entrar desde el mismo PC. Para poder trabajar los tres hemos creado el usuario `colbit`, que entra desde la red de clase.
- La contraseña no podía estar en el código porque lo compartimos. La hemos sacado a `config.properties`.
- La IP del servidor la da la red y puede cambiar. Si cambia, solo hay que tocar `config.properties`.
