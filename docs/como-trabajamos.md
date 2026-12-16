# Cómo trabajamos con GitHub Desktop

## La primera vez

1. Instalar GitHub Desktop desde desktop.github.com y entrar con nuestra cuenta de GitHub.
2. En Configure Git poner nuestro nombre y apellido y el correo de GitHub.
3. Aceptar la invitación que llega al correo, o en github.com/notifications.
4. File > Clone repository, elegir el repositorio y poner `C:\retos` en Local Path.
5. En la carpeta `servidor`, copiar `config.example.properties` como `config.properties` y poner los datos reales. Nos los pasamos en privado.

## Cada tarea

1. Current Branch > main. Fetch origin y, si sale, Pull origin.
2. Current Branch > New Branch. Nombre con la parte y la tarea, por ejemplo `android/subir-proyecto`.
3. Programar en el IDE de siempre.
4. Pestaña Changes. Escribir el mensaje empezando por la parte, por ejemplo `[android] Sube el proyecto`. Mirar que el botón dice nuestra rama y pulsar Commit.
5. Publish branch la primera vez, Push origin las siguientes.
6. Preview Pull Request > Create Pull Request. En Reviewers elegir a un compañero.
7. El compañero mira Files changed, pulsa Approve, después Merge pull request y Delete branch.
8. Todos vuelven a main y hacen Pull origin.

## Primera tarea de cada uno

| Persona | Rama | Qué hace |
|---|---|---|
| Samay | `android/subir-proyecto` | Copia el proyecto de la app en `android`, sin `build` ni `.gradle` |
| Unai | `escritorio/subir-proyecto` | Copia la solución en `escritorio`, sin `bin`, `obj` ni `.vs` |

Si la carpeta que copiamos tiene dentro una carpeta oculta `.git`, hay que borrarla antes.
