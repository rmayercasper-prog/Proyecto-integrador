# Proyecto: Demo - Biblioteca (Java Swing)

Este repositorio contiene una aplicación de ejemplo en Java para gestionar una biblioteca escolar. Es una aplicación de escritorio construida con Swing y una capa de datos en memoria (con una clase `Conexion` preparada para MySQL).

## Resumen rápido

- Lenguaje: Java 17
- Construcción: Maven
- Interfaz: Swing (ventanas en `com.example.vista`)
- Persistencia: actualmente en memoria gracias a `GestorDatos` (se incluye una clase `Conexion` para conectar a MySQL)

## Estructura de carpetas

- `pom.xml` - Archivo de Maven (configura la versión de Java y dependencias). Se menciona `mysql-connector-j`.
- `config.protertie` - Archivo con parámetros de conexión a MySQL (URL, usuario, contraseña).
- `src/main/java/com/example/` - Código fuente Java
  - `Main.java` - Punto de entrada de la aplicación; lanza la ventana de inicio.
  - `controlador/` - Lógica de aplicación y acceso a datos
    - `Conexion.java` - Clase para obtener/ cerrar una conexión JDBC a MySQL. Actualmente usa constantes internas para la URL/usuario/contraseña.
    - `GestorDatos.java` - Singleton que mantiene listas en memoria de `Libro`, `Usuario` y `Prestamo`. Provee métodos para CRUD básicos, búsquedas y operaciones como prestar y devolver libros.
  - `modelo/` - Modelos de dominio
    - `Libro.java` - Representa un libro (título, autor, categoría, estado de préstamo, id, etc.).
    - `Usuario.java` - Representa un usuario con rol (ADMIN, PROFESOR, ALUMNO), email y contraseña.
    - `Prestamo.java` - Representa el préstamo de un libro por un usuario (fecha de préstamo, fecha de devolución).
  - `vista/` - Interfaz de usuario con Swing
    - `VentanaDeInicio.java` - Ventana de login/registro inicial.
    - `VentanaPrincipal.java` - Ventana principal con la funcionalidad de la aplicación (gestionar libros, usuarios y préstamos).

- `src/main/resources/` - Recursos (vacío o no incluido explícitamente).
- `src/test/java/` - Tests (vacío en el contenido leído).

## Archivos clave y comportamiento

- `Main.java`
  - Ejecuta `VentanaDeInicio` en el hilo de eventos de Swing.

- `config.protertie`
  - Contiene la cadena de conexión a la base de datos y credenciales de ejemplo:
    - URL=jdbc:mysql://localhost:3306/biblioteca_db
    - USERNAME=root
    - PASSWORD=MayerA123
  - Nota: el nombre del archivo contiene un typo (`protertie`); si deseas usarlo como archivo de propiedades, renómbralo a `config.properties` y cárgalo con `java.util.Properties`.

- `Conexion.java`
  - Implementa un `getConnection()` y `closeConnection()` estáticos usando `DriverManager.getConnection(URL, USER, PASSWORD)`.
  - Actualmente las credenciales están hardcodeadas. Para producción, se recomienda leerlas desde `src/main/resources/config.properties` o variables de entorno y no almacenarlas en el repositorio.

- `GestorDatos.java`
  - Implementa un singleton en memoria con datos demo cargados en `cargarDatosDemo()`.
  - Provee métodos: agregar, buscar, obtener por id, login, prestarLibro, devolverLibro y obtener préstamos activos.
  - Es ideal para pruebas y prototipos; para persistencia real, reemplazar los métodos por operaciones JDBC o un ORM.

## Cómo compilar y ejecutar

Requisitos previos:
- JDK 17 instalado y `JAVA_HOME` apuntando a JDK 17.
- Maven instalado (para compilar con `mvn`), o usar un IDE como IntelliJ/Eclipse que soporte Maven.
- (Opcional) MySQL si deseas usar la clase `Conexion` para persistencia real. Crea la base de datos `biblioteca_db` y ajusta las credenciales en `config.protertie`.

Pasos:

1. Desde la carpeta `demo/`, compilar con Maven:

```bash
mvn clean package
```

2. Ejecutar la aplicación (desde el IDE o con `java -jar` si generaste un `jar` ejecutable):

```bash
# Si generaste un jar en target/ (ajusta el nombre del jar si es diferente)
java -cp target/classes;target/dependency/* com.example.Main
```

O simplemente ejecutar `Main` desde tu IDE.

## Notas de seguridad y mejoras recomendadas

- No mantengas credenciales en texto plano dentro del código. Usa `config.properties` fuera del control de versiones o variables de entorno.
- `GestorDatos` almacena todo en memoria y no es thread-safe para operaciones complejas; para concurrencia y persistencia, integra una base de datos (MySQL) y usa transacciones.
- Añadir validación y hashing de contraseñas (por ejemplo bcrypt) para la clase `Usuario`.
- Añadir pruebas unitarias para las operaciones críticas (préstamo, devolución, login, búsqueda).

## Qué puedo ayudar a mejorar

Puedo:
- Renombrar y mover `config.protertie` a `src/main/resources/config.properties` y actualizar `Conexion` para cargarlo.
- Reemplazar `GestorDatos` por una implementación con JDBC usando la `Conexion`.
- Añadir pruebas unitarias para `GestorDatos`.

---

Resumen: he creado una explicación estructurada del proyecto y cómo arrancarlo. Si quieres, aplico una mejora ahora (por ejemplo mover el archivo de configuración y cambiar `Conexion` para leerlo).