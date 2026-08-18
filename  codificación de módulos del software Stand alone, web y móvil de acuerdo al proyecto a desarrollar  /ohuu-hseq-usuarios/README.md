# Core OHUU HSEQ — Módulo CU-01: Gestión de Usuarios

Módulo **CRUD de Usuarios** del Sistema de Gestión de Seguridad y Salud en el Trabajo (SG-SST) **OHUU HSEQ**, desarrollado con el framework **Spring Boot 3.3 (Java 17)** y base de datos **MySQL 8**, con base en los artefactos del ciclo de software definidos en el *Documento Maestro de Contexto Técnico v0.3.2* (diagrama de casos de uso CU-01, modelo del dominio, diccionario de datos y políticas de seguridad).

---

## 1. Stack tecnológico

| Componente | Tecnología |
|---|---|
| Lenguaje | Java 17 |
| Framework | Spring Boot 3.3.4 (Web, Data JPA, Validation) |
| Base de datos | MySQL 8.0+ |
| Build | Maven 3.8+ |
| IDE sugerido | Visual Studio Code (Extensión *Spring Boot*) o NetBeans |
| Versionamiento | Git |

## 2. Estructura del proyecto

```
ohuu-hseq-usuarios/
├── pom.xml                              # Dependencias y build (Maven)
├── database/
│   └── script_creacion_bd.sql           # Script de creación de la BD MySQL
├── src/main/java/com/ohuu/hseq/usuarios/
│   ├── UsuariosModuleApplication.java   # Clase principal (punto de entrada)
│   ├── controller/UsuarioController.java   # Capa REST (endpoints CRUD)
│   ├── service/UsuarioService.java         # Capa de negocio (reglas CU-01)
│   ├── repository/UsuarioRepository.java   # Capa de persistencia (JPA)
│   ├── entity/Usuario.java                 # Entidad (tabla usuario)
│   ├── dto/                                # Objetos de transferencia + validaciones
│   └── exception/                          # Manejo global de errores
├── src/main/resources/
│   └── application.properties           # Configuración de conexión a MySQL
└── src/test/java/.../UsuarioServiceTest.java  # Pruebas unitarias (JUnit + Mockito)
```

## 3. Creación de la base de datos (MySQL)

Ejecutar el script en MySQL Workbench o por consola:

```bash
mysql -u root -p < database/script_creacion_bd.sql
```

El script crea la base de datos `ohuu_hseq_db` y la tabla `usuario`:

| Columna | Tipo | Descripción |
|---|---|---|
| `id_usuario` | INT AUTO_INCREMENT (PK) | Identificador único |
| `nombre` | VARCHAR(100) | Nombre completo |
| `celular` | VARCHAR(15) | Número de celular |
| `correo` | VARCHAR(120) UNIQUE | Correo electrónico (único) |
| `estado_activo` | TINYINT(1) | 1 = activo, 0 = inactivo (borrado lógico) |
| `fecha_registro` | DATETIME | Fecha de registro (automática) |

## 4. Configuración de la conexión

Las credenciales **no están codificadas en el código fuente** (política 8.9 de seguridad del Documento Maestro); se inyectan por variables de entorno:

```bash
# Windows (cmd)
set DB_URL=jdbc:mysql://localhost:3306/ohuu_hseq_db
set DB_USER=root
set DB_PASSWORD=tu_contraseña

# Linux / macOS
export DB_URL=jdbc:mysql://localhost:3306/ohuu_hseq_db
export DB_USER=root
export DB_PASSWORD=tu_contraseña
```

Si no se definen las variables, se usan los valores por defecto de `application.properties` (`root` / `root`).

## 5. Ejecución del módulo

```bash
# Compilar
mvn clean compile

# Ejecutar pruebas unitarias
mvn test

# Ejecutar la aplicación
mvn spring-boot:run
```

El servicio queda disponible en: `http://localhost:8080/api/usuarios`

## 6. Endpoints del CRUD

| Método | Endpoint | Descripción | Código |
|---|---|---|---|
| POST | `/api/usuarios` | **Añadir** un usuario | 201 |
| GET | `/api/usuarios` | **Visualizar** usuarios activos (`?todos=true` incluye inactivos) | 200 |
| GET | `/api/usuarios/{id}` | **Visualizar** un usuario por id | 200 / 404 |
| PUT | `/api/usuarios/{id}` | **Modificar** un usuario | 200 / 404 |
| DELETE | `/api/usuarios/{id}` | **Eliminar** un usuario (borrado lógico) | 200 / 404 |

### Ejemplos con cURL

```bash
# Crear (Añadir)
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d "{\"nombre\":\"Laura Torres\",\"celular\":\"3154442211\",\"correo\":\"laura.torres@ohuu.com\"}"

# Visualizar todos los activos
curl http://localhost:8080/api/usuarios

# Visualizar por id
curl http://localhost:8080/api/usuarios/1

# Modificar
curl -X PUT http://localhost:8080/api/usuarios/1 \
  -H "Content-Type: application/json" \
  -d "{\"nombre\":\"Laura Torres R.\",\"celular\":\"3154442211\",\"correo\":\"laura.torres@ohuu.com\"}"

# Eliminar
curl -X DELETE http://localhost:8080/api/usuarios/1
```

## 7. Reglas de negocio implementadas (según Documento Maestro)

- **Unicidad del correo (CU-01):** no se permite registrar ni modificar un usuario con un correo ya asignado a otro (HTTP 409).
- **Borrado lógico / Soft Delete (política 6.2):** al eliminar, el registro se marca `estado_activo = 0` y se conserva en la base de datos para auditoría; el listado por defecto solo muestra activos.
- **Validación y sanitización de entradas (política 6.2):** campos obligatorios, formato de correo válido y celular de 7 a 15 dígitos (HTTP 400 con detalle por campo).
- **Sin credenciales en el código (política 8.9):** conexión a la BD por variables de entorno.

## 8. Estándares de codificación aplicados

- Clases en **PascalCase**, métodos y variables en **camelCase**, constantes en **SCREAMING_SNAKE_CASE**.
- Documentación **Javadoc** en todas las clases y métodos públicos.
- Arquitectura por capas (Controller → Service → Repository → Entity) con DTOs, siguiendo la separación de responsabilidades de la Arquitectura Hexagonal del Documento Maestro.
- Inyección de dependencias por constructor (Lombok `@RequiredArgsConstructor`).
- Manejo centralizado de excepciones con `@RestControllerAdvice`.

## 9. Control de versiones (Git)

```bash
git log --oneline   # historial de commits por capa funcional
```
