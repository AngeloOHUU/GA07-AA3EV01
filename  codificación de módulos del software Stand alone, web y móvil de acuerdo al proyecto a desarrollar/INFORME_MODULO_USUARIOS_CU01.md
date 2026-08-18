# Informe de Entrega — Módulo CU-01: Gestión de Usuarios (CRUD)

**Proyecto:** Core OHUU HSEQ — Sistema de Gestión de Seguridad y Salud en el Trabajo (SG-SST)
**Framework:** Spring Boot 3.3.4 (Java 17) · **Base de datos:** MySQL 8
**Artefacto entregado:** `OHUU_HSEQ_Modulo_Usuarios_SpringBoot.zip`

---

## 1. Alcance desarrollado

Se codificó el módulo **CU-01: Gestión de Usuarios** del Documento Maestro v0.3.2, implementando el **CRUD completo** (Añadir, Visualizar, Modificar y Eliminar) sobre la tabla `usuario` de MySQL, con los campos solicitados: **id autoincremental, nombre, celular y correo**, más `estado_activo` (borrado lógico) y `fecha_registro` (auditoría), coherentes con el diccionario de datos (sección 5.1).

## 2. Trazabilidad con los artefactos del ciclo de software

| Artefacto previo (Documento Maestro) | Implementación en el código |
|---|---|
| CU-01: Gestión de Usuarios (casos de uso) | Endpoints REST del CRUD en `UsuarioController` |
| Modelo del dominio — clase `Usuario` (Artefacto 01) | Entidad JPA `Usuario.java` |
| Diccionario de datos — tabla USUARIO (5.1) | `script_creacion_bd.sql` y mapeo `@Table/@Column` |
| Política 6.2 — Borrado lógico y validaciones | `eliminarUsuario()` (soft delete) + Bean Validation en DTOs |
| Política 8.9 — Sin credenciales en código | Conexión por variables de entorno (`DB_URL`, `DB_USER`, `DB_PASSWORD`) |
| Estándares de codificación (sección 8) | PascalCase/camelCase/SCREAMING_SNAKE_CASE, Javadoc, arquitectura por capas |

## 3. Arquitectura del módulo (por capas)

```
Controller (REST)  →  Service (reglas de negocio)  →  Repository (JPA)  →  MySQL
UsuarioController     UsuarioService                  UsuarioRepository     ohuu_hseq_db.usuario
        ↑
GlobalExceptionHandler (errores 400 / 404 / 409 con mensajes claros)
```

## 4. Endpoints del CRUD

| Operación | Método | Endpoint | Respuesta |
|---|---|---|---|
| Añadir | POST | `/api/usuarios` | 201 Created |
| Visualizar todos | GET | `/api/usuarios` (`?todos=true` incluye inactivos) | 200 OK |
| Visualizar uno | GET | `/api/usuarios/{id}` | 200 OK / 404 |
| Modificar | PUT | `/api/usuarios/{id}` | 200 OK / 404 / 409 |
| Eliminar | DELETE | `/api/usuarios/{id}` | 200 OK / 404 |

**Reglas de negocio:** correo único por usuario (HTTP 409 si se duplica); validación de campos obligatorios, formato de correo y celular numérico de 7–15 dígitos (HTTP 400 con detalle por campo); eliminación como borrado lógico para conservar la trazabilidad de auditoría.

## 5. Verificación técnica

- **Compilación:** `mvn clean compile` — exitosa (Java 17).
- **Pruebas unitarias:** `mvn test` — 3 pruebas aprobadas (JUnit 5 + Mockito): creación exitosa, rechazo por correo duplicado y usuario no encontrado.

## 6. Control de versiones (Git)

El proyecto incluye el repositorio Git inicializado (rama `main`) con 7 commits organizados por capas funcionales y `.gitignore` configurado para Maven/Java/IDEs:

```
d1c98fe docs: README con guia de instalacion, endpoints y estandares
f8371d3 feat: script SQL MySQL y pruebas unitarias del servicio
1c043a1 feat: controlador REST con endpoints CRUD /api/usuarios
4be64db feat: servicio de negocio con reglas CU-01 y manejo global de excepciones
450c6a9 feat: repositorio JPA para operaciones CRUD de usuarios
5f7e427 feat: entidad Usuario y DTOs con validaciones
dbfe39a chore: estructura inicial del proyecto Spring Boot (CU-01)
```

## 7. Guía rápida de puesta en marcha

1. Crear la base de datos: `mysql -u root -p < database/script_creacion_bd.sql`
2. Configurar credenciales como variables de entorno (o editar `application.properties`).
3. Abrir el proyecto en **VS Code** (con Extension Pack for Java + Spring Boot) o **NetBeans** como proyecto Maven.
4. Ejecutar: `mvn spring-boot:run`
5. Probar en: `http://localhost:8080/api/usuarios`

> **Nota para el sustento:** el DELETE implementa borrado lógico (el registro queda con `estado_activo = 0` y se conserva en la tabla), conforme a la política de integridad 6.2 del Documento Maestro. Si el instructor requiere borrado físico, basta reemplazar en `UsuarioService.eliminarUsuario()` el `save()` por `usuarioRepository.delete(usuarioExistente)`.
