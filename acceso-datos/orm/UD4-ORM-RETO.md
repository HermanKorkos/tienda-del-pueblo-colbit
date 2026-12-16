# Laboratorio 2. Persistencia y CRUD con ORM en PCBox

Equipo ColBit, 2DAM3. Herman Korkos, Samay Joseph y Unai Garcia

## Qué hemos hecho

Hemos cambiado JDBC por JPA con Hibernate 7 para gestionar el catálogo de PCBox. Usamos la misma base de datos `pcbox` del laboratorio 1. Ahora trabajamos con objetos y el SQL lo escribe Hibernate.

## Cómo se ejecuta

1. Tener creada la base de datos con los scripts de la carpeta `bd`.
2. En la carpeta `servidor`, copiar `config.example.properties` como `config.properties` y poner los datos reales.
3. En Eclipse, File > Import > Maven > Existing Maven Projects.
4. Ejecutar `interfaz.Main` para usar el menú o `interfaz.Pruebas` para ver todas las comprobaciones.

## Entidades y mapeo

| Clase | Tabla | Clave primaria |
|---|---|---|
| `Producto` | `productos` | id, lo genera MySQL (IDENTITY) |
| `Categoria` | `categorias` | id, lo genera MySQL (IDENTITY) |

| Atributo de Producto | Columna |
|---|---|
| id | id |
| referencia | referencia |
| nombre | nombre |
| precio | precio |
| stock | stock |
| categoria | categoria_id |

La relación está en los dos lados.

- `Producto` tiene `@ManyToOne` con `@JoinColumn(name = "categoria_id")`. Muchos productos son de una categoría.
- `Categoria` tiene `@OneToMany(mappedBy = "categoria")`. Una categoría tiene una lista de productos.

En `persistence.xml` hemos puesto `hbm2ddl.auto` en `validate`. Al arrancar, Hibernate comprueba que las clases encajan con las tablas y no cambia nada.

## Capas

| Capa | Paquete | Qué hace |
|---|---|---|
| Interfaz | `interfaz` | Menú, pide datos y muestra resultados |
| Servicio | `servicio` | Reglas de la tienda |
| Repositorio | `repositorio` | Guarda y lee con JPA |
| Modelo | `modelo` | Las entidades |

## Funcionalidades

| Operación | Cómo |
|---|---|
| CREATE | `em.persist` |
| READ todos | JPQL con `JOIN FETCH` |
| READ por id | `em.find` |
| UPDATE | `em.merge` |
| DELETE | `em.remove` |
| COUNT | `SELECT COUNT(p) FROM Producto p` |
| Buscar por nombre | JPQL con `LIKE :texto` |
| Productos de una categoría | `categoria.getProductos()` |
| Cambiar un producto de categoría | `producto.setCategoria(...)` y `em.merge` |

Reglas de negocio

- El precio tiene que ser mayor que 0 y el stock no puede ser negativo.
- No puede haber dos productos con la misma referencia.
- La categoría tiene que existir.
- No se puede vender más de lo que hay.

## Transacción

La operación es comprar un carrito con varios productos. Hay que restar el stock de todos o de ninguno.

1. `begin` empieza la transacción.
2. Por cada producto se busca, se resta el stock y se manda a MySQL con `flush`.
3. Si todo va bien, `commit`.
4. Si uno falla, `rollback` y se deshace todo.

En la prueba compramos 3 teclados y 1 ratón sin stock. El teclado se llega a restar en MySQL, pero al fallar el ratón se deshace.

| Momento | Stock del teclado |
|---|---|
| Antes | 8 |
| Después del fallo | 8 |

## Comprobaciones

| Prueba | Resultado |
|---|---|
| Leer todos | 12 productos |
| Crear 2 productos | Pasa a haber 14 |
| Cambiar precio | De 20 a 25 euros |
| Buscar por nombre | Salen los 2 de prueba |
| Productos de Audio y cambio de categoría | Correcto |
| Compra correcta | El stock baja de 10 a 8 y de 1 a 0 |
| Compra que falla | El stock no cambia |
| Referencia repetida, precio negativo, categoría que no existe, id que no existe | Dan error controlado |
| Borrar los 2 de prueba | Vuelve a haber 12 |

La salida completa, con el SQL que genera Hibernate, está en `evidencias/salida_pruebas.txt` y las capturas en la misma carpeta.

## Problemas que hemos encontrado

- La lista de productos de una categoría se carga tarde (LAZY) y al cerrar el EntityManager ya no se puede leer. Lo solucionamos con `JOIN FETCH`.
- Si dos personas compran a la vez podrían vender el mismo producto. Por eso bloqueamos la fila con `PESSIMISTIC_WRITE` mientras dura la compra.
- Las pruebas no podían estropear el catálogo del equipo. Crean dos productos de prueba y los borran al final.
