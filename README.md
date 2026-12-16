# La Tienda del Pueblo, PCBox

Equipo ColBit, 2DAM3

| Persona | Parte |
|---|---|
| Herman Korkos | Odoo, base de datos y acceso a datos |
| Samay Joseph | App Android |
| Unai Garcia | App de escritorio |

## Partes del sistema

| Carpeta | Qué hay | Cómo se arranca |
|---|---|---|
| `acceso-datos/jdbc` | Conexión y consultas con JDBC, [documento](acceso-datos/jdbc/UD3-JDBC-RETO.md) | Eclipse, File > Import > Existing Maven Projects. Ejecutar `Main` o `Pruebas` |
| `acceso-datos/orm` | Productos con Hibernate, [documento](acceso-datos/orm/UD4-ORM-RETO.md) | Igual, ejecutar `interfaz.Main` o `interfaz.Pruebas` |
| `bd` | Scripts de la base de datos central | MySQL Workbench, como root, en orden 01, 02 y 03 |
| `servidor` | Configuración de la conexión | Copiar `config.example.properties` como `config.properties` y poner los datos reales |
| `android` | App móvil del cliente | Android Studio, File > Open y elegir esta carpeta |
| `escritorio` | App de entrada de clientes | Visual Studio, abrir `PCBox.sln` |
| `odoo/addons` | Módulos propios de Odoo | Añadir la ruta a `addons_path` |
| `docs` | Documentos y guía del equipo | [Cómo trabajamos](docs/como-trabajamos.md) |

Hace falta Java 21 y MySQL 8.

## Normas

- Nadie hace commit en `main`. Cada tarea va en su rama y entra con una pull request que revisa otra persona.
- La IP, el usuario y la contraseña reales nunca se suben. Van en `servidor/config.properties`, que está en `.gitignore`.
