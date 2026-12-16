# Gestión de Usuarios

Aplicación web en Java para gestionar personas. Permite crear, listar, actualizar y eliminar registros guardados en la tabla `Persona` de una base de datos MySQL, mediante JDBC.

## Tecnologías

- Java 25
- Servlets, JSP y JSTL (Jakarta EE)
- Apache Tomcat 10.1
- Maven
- MySQL (incluido en XAMPP)

## Operaciones CRUD

| Operación | Descripción | Servlet | Método en `PersonaDAO` | SQL |
|---|---|---|---|---|
| Crear | Registra una persona con cédula, nombre y apellido. El `id` lo genera la base de datos. | `CrearPersona` | `crear()` | `INSERT` |
| Listar | Muestra todas las personas en una tabla. | `GestionUsuarios` (`/listar`) | `listar()` | `SELECT` |
| Actualizar | Carga los datos de una persona en un formulario y guarda los cambios. | `ActualizarPersona` | `buscarPorId()` y `actualizar()` | `SELECT` y `UPDATE` |
| Eliminar | Borra una persona por su `id` y vuelve al listado. | `EliminarPersona` | `eliminar()` | `DELETE` |

La clase `Conexion` centraliza la conexión con la base de datos y `PersonaDAO` reúne todas las consultas SQL.

## Activar XAMPP y la base de datos

1. Abrir **XAMPP Control Panel**.
2. Pulsar **Start** en **MySQL** y en **Apache** (Apache solo es necesario para usar phpMyAdmin).
3. Abrir `http://localhost/phpmyadmin`.
4. Entrar en la pestaña **Importar** y seleccionar `database/srcipt_personas.sql`.
5. Pulsar **Importar** (o **Continuar**).

El script crea la base de datos `gestion_usuarios`, la tabla `Persona` y 5 registros de ejemplo. Debe ejecutarse **una sola vez**, porque al repetirlo se duplican los registros.

### Tabla `Persona`

| Campo | Tipo | Detalle |
|---|---|---|
| `id` | `INT` | Clave primaria, `AUTO_INCREMENT` |
| `cedula` | `VARCHAR(20)` | Obligatorio |
| `nombre` | `VARCHAR(100)` | Obligatorio |
| `apellido` | `VARCHAR(100)` | Obligatorio |

### Configurar la conexión

Ajustar el usuario y la contraseña en `src/main/java/clases/Conexion.java`. En XAMPP, el usuario `root` normalmente no tiene contraseña:

```java
private static final String USUARIO = "root";
private static final String CONTRASENA = "";
```

## Ejecutar el proyecto

1. Importar el proyecto en Eclipse como proyecto Maven existente.
2. Actualizar las dependencias: clic derecho en el proyecto → **Maven → Update Project**.
3. Agregar el proyecto a un servidor **Tomcat 10.1** e iniciarlo.
4. Abrir `http://localhost:8080/GestionUsuarios/listar`.

## Problemas frecuentes

| Error | Solución |
|---|---|
| `Access denied for user 'root'@'localhost'` | Revisar la contraseña en `Conexion.java`. |
| `Communications link failure` | Iniciar MySQL en XAMPP. |
| `Tomcat no tiene disponible el conector JDBC de MySQL` | Ejecutar **Maven → Update Project**, limpiar el servidor y reiniciarlo. |

---

*Contenido generado con IA.*
