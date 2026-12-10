# FerreGestión

Sistema de gestión para una ferretería de barrio en Bogotá, desarrollado con Java 21, Spring Boot y Maven. Es un proyecto de práctica: lo construyo módulo a módulo mientras aprendo Spring Boot, y las decisiones de diseño y el primer intento de cada tema los hago yo.

> **Estado:** en construcción. Bloque 4 cerrado (persistencia con Spring Data JPA). Siguiente: Bloque 5 (conexión a PostgreSQL).

## Qué quiere resolver

Una ferretería de barrio necesita controlar su día a día. La meta del proyecto es cubrir:

- Inventario de productos y alertas de stock bajo.
- Ventas.
- Proveedores y clientes.
- Ventas a crédito ("fiado") con seguimiento de cartera, que es la funcionalidad diferencial del proyecto.

Hoy el proyecto solo tiene la base de la arquitectura; las funcionalidades se irán sumando bloque a bloque.

## Tecnologías

- Java 21
- Spring Boot
- Maven (con Maven Wrapper incluido, no hace falta instalar Maven)
- Spring Data JPA y PostgreSQL 17
- Docker Compose (solo para la base de datos) y GitHub Actions (CI)

## Estructura actual

El código vive en `src/main/java/com/ferregestion/ferreGestion/` y sigue una arquitectura en capas (Controller, Service, Repository):

| Paquete | Contenido actual |
| --- | --- |
| `model` | Siete entidades JPA (`Product`, `Supplier`, `Category`, `Customer`, `CreditAccount`, `Sale`, `SaleDetail`) y el enum `SaleState`. |
| `repository` | Una interfaz `JpaRepository` por entidad. |
| `service` | `CalculateIVA`, `PriceGenerator` y `SaleDraft`: cálculo de IVA y precios, y borrador de venta. |
| `controller` | Pendiente: se construirá en el Bloque 6 (API REST). |

Todavía no hay endpoints.

## Cómo ejecutarlo

Requisitos: JDK 21 y Docker Desktop.

En Windows (PowerShell), desde la raíz del repositorio:

```powershell
cp .env.example .env              # una sola vez; cambia la contraseña si quieres
docker compose up -d              # enciende PostgreSQL (puerto 5435, solo local)
.\mvnw spring-boot:run            # arranca la aplicación
.\mvnw test                       # pruebas (necesitan la base encendida)
```

En Linux o macOS se usa `./mvnw` en lugar de `.\mvnw`. El archivo `.env` no se sube a Git.

## Ruta de aprendizaje

El proyecto avanza en paralelo con un plan de 16 bloques de Spring Boot:

| Bloque | Tema | Estado |
| --- | --- | --- |
| 1 | Framework, Spring, Spring Boot, Inversión de Control, Bean, `ApplicationContext` | Cerrado |
| 2 | Ciclo de vida de un Bean, `@Autowired`, `@Configuration` y `@Bean`, scopes | Cerrado |
| 3 | Creación del proyecto y arquitectura en capas | Cerrado |
| 4 | Persistencia con Spring Data JPA | Cerrado |
| 5 | Conexión a base de datos real | En curso |
| 6 | API REST | Pendiente |
| 7 | Validaciones | Pendiente |
| 8 | Manejo global de excepciones | Pendiente |
| 9 | Transacciones y consistencia de datos | Pendiente |
| 10 | Seguridad con Spring Security | Pendiente |
| 11 | Paginación, filtrado y ordenamiento | Pendiente |
| 12 | Testing | Pendiente |
| 13 | Documentación de la API (Swagger/OpenAPI) | Pendiente |
| 14 | Sistema de fiado y cartera | Pendiente |
| 15 | Buenas prácticas y perfiles de configuración | Pendiente |
| 16 | Cierre y preparación para portafolio | Pendiente |

## Cómo trabajo en este repositorio

- **Ramas:** `main` siempre contiene código que compila. Cada bloque o tarea se desarrolla en una rama propia (por ejemplo `feat/product-service`) y se integra a `main` mediante un Pull Request.
- **Commits:** en inglés, con prefijo de tipo (`feat:`, `fix:`, `docs:`, `chore:`), por ejemplo `feat: add product model, in-memory repository and pricing services`.
- **Pruebas:** por ahora se ejecutan de forma local con `.\mvnw test` antes de abrir un Pull Request. Cada Pull Request hacia `main` corre `mvnw verify` en GitHub Actions (`.github/workflows/ci.yml`) con una base PostgreSQL temporal.

## Sobre cómo se construye

Uso la IA como mentor y revisor: me explica conceptos y revisa mis cambios. Yo hago el primer intento de cada tema y las decisiones de diseño; la IA escribe el código repetitivo (getters y setters, configuración, Docker, CI) y lo comenta. El objetivo es entender cada pieza y poder depurarla de forma autónoma.

## Autor

[Yilmerher12](https://github.com/Yilmerher12)
