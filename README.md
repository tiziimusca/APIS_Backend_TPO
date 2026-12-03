<div align="center">

# Marketplace de Arte — Backend API

**API RESTful desarrollada con Spring Boot 3, Spring Security (JWT), MySQL y documentación OpenAPI/Swagger**

</div>

---

## Descripción

Backend del **Marketplace de Arte**, construido bajo una arquitectura en capas (*Controllers → Services → Repositories → Entities/DTOs*). Provee autenticación stateless mediante JSON Web Tokens (JWT), control de permisos por rol, persistencia relacional en MySQL, almacenamiento de imágenes en la nube (Supabase Storage), documentación interactiva con Swagger UI y cobertura de pruebas unitarias sobre entidades y servicios.

---

## Características principales

- **Autenticación y Autorización JWT:** registro y login en `/api/v1/auth/**` con filtro de validación Bearer (`JwtAuthenticationFilter`) y sesiones stateless.
- **Control de acceso por roles:** permisos diferenciados para los roles `USER`, `CRITIC` y `ADMIN` configurados en `SecurityConfig`.
- **Gestión completa del dominio:** usuarios, autores, productos, publicaciones, comentarios, favoritos, verificaciones de obras, inventario y órdenes de compra con detalle.
- **Carga de imágenes en la nube:** subida de archivos multipart (`/images`) integrada con Supabase Storage.
- **Documentación interactiva:** Swagger UI y esquema OpenAPI 3 habilitados con soporte de autenticación Bearer JWT.
- **Entorno containerizado:** despliegue reproducible de la API y base de datos MySQL 8.0 mediante Docker Compose.
- **Suite de pruebas:** tests unitarios en `EntityTest` y `ServiceImplTests`.

---

## Stack tecnológico

- **Lenguaje y Framework:** Java 17 · Spring Boot `3.5.4`
- **Seguridad:** Spring Security · `jjwt` `0.12.5` (JWT)
- **Persistencia:** Spring Data JPA / Hibernate · MySQL `8.0`
- **Documentación y Monitoreo:** `springdoc-openapi-starter-webmvc-ui` `2.2.0` · Spring Boot Actuator
- **Utilidades y Build:** Maven Wrapper (`mvnw`) · Lombok
- **Infraestructura:** Docker Compose · DevContainer

---

## Endpoints principales

| Módulo | Ruta base | Acceso |
| :--- | :--- | :--- |
| **Autenticación** | `/api/v1/auth/**` | Público (`register`, `authenticate`) |
| **Documentación** | `/swagger-ui.html` · `/v3/api-docs/**` | Público |
| **Publicaciones** | `/publications/**` | `GET` público · `POST/PUT/DELETE` autenticado |
| **Productos** | `/products/**` | `GET` público · `POST/PUT/DELETE` por rol |
| **Autores** | `/authors/**` | `GET` público · escritura `CRITIC` / `ADMIN` |
| **Comentarios** | `/comments/**` | `GET` público · escritura autenticada |
| **Imágenes** | `/images/**` | `GET` público · carga/edición por rol |
| **Verificaciones** | `/verifications/**` | Lectura autenticada · gestión `CRITIC` / `ADMIN` |
| **Favoritos** | `/favourites/**` | `USER` / `ADMIN` |
| **Inventario** | `/inventory/**` | `USER` / `ADMIN` |
| **Compras y Detalles** | `/purchases/**` · `/purchase-details/**` | `USER` / `ADMIN` |
| **Usuarios** | `/users/**` | Autenticado / `ADMIN` |

---

## Estructura del proyecto

```text
APIS_Backend/
├── .devcontainer/
│   └── devcontainer.json
├── compose.yaml                              # Orquestación Docker (API en :3000 + MySQL en :3306)
└── marketplace/
    ├── pom.xml                               # Dependencias Maven y configuración de Java 17
    ├── mvnw / mvnw.cmd                       # Maven Wrapper
    └── src/
        ├── main/
        │   ├── java/com/api/tpo/marketplace/
        │   │   ├── MarketplaceApplication.java
        │   │   ├── SwaggerConfig.java
        │   │   ├── controllers/              # Endpoints REST, auth/ y config/ (JWT & Security)
        │   │   ├── entity/                   # Entidades JPA y dto/
        │   │   ├── exceptions/               # Manejo de excepciones personalizadas
        │   │   ├── repository/               # Interfaces Spring Data JPA
        │   │   └── service/                  # Interfaces e implementaciones de negocio
        │   └── resources/
        │       └── application.properties
        └── test/java/com/api/tpo/marketplace/
            ├── EntityTest/                   # Pruebas unitarias de entidades
            └── ServiceImplTests/             # Pruebas unitarias de servicios
```

---

## Instalación y ejecución

### Opción 1: Con Docker Compose (recomendada)

Desde la raíz del repositorio:

```bash
docker compose up
```

Esto levanta:
- **`api-backend`** en `http://localhost:3000`
- **`mysql`** (MySQL 8.0) en el puerto `3306` con la base `marketplace_db`

### Opción 2: Ejecución local con Maven

Requiere **JDK 17** y una instancia local de **MySQL** corriendo en el puerto `3306` con la base de datos configurada en `marketplace/src/main/resources/application.properties`.

```bash
cd marketplace

# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

### Documentación Swagger

Una vez iniciado el servidor en el puerto `3000`, podés explorar y probar todos los endpoints desde:

```text
http://localhost:3000/swagger-ui.html
```

### Ejecutar tests

```bash
cd marketplace

# Linux / macOS
./mvnw test

# Windows
mvnw.cmd test
```
