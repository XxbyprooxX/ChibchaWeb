# ADR-001 Stack tecnológico y arquitectura limpia

- **Fecha:** 2026-11-29
- **Estado:** aceptada

## Contexto

ChibchaWeb es el proyecto de Ingeniería de Software modelado en Enterprise Architect
(`docs/modelo/fuente/Nuevo_Modelado_and-CL_29_11_2026_v15.qea`). El repositorio partió de un proyecto Gradle
generado por `gradle init` con toolchain Java 25. El modelo ya incluye un paquete
"Modelo de Persistencia" con implementaciones JPA (repositorios, convertidores y mapeo O-R).
`CLAUDE.md` exige arquitectura limpia (sección 4) y SOLID (sección 5).

## Decisión

1. **Lenguaje:** Java 25 (JDK Temurin 25.0.3 instalado), con el toolchain Gradle fijado en 25. El commit inicial de GitHub (`495835d`) tenía `JavaLanguageVersion.of(27)`; se bajó a 25 porque es el JDK instalado y el acordado. Volver a 27 solo exige cambiar esa línea (foojay descargaría el JDK 27).
2. **Build:** Gradle 9.9.3 por medio del wrapper (`gradlew.bat`), sin Gradle global.
3. **Persistencia:** JPA con Hibernate ORM 7.4.17.Final, **sin Spring**. Driver PostgreSQL 42.7.15 (`runtimeOnly`).
   No se usó Hibernate 8.0 porque en esta fecha solo hay versiones CR.
4. **Base de datos:** PostgreSQL 17 en Docker (contenedor `chibchaweb-db`, BD `chibchaweb`, puerto 5432 o 5433 si
   el 5432 está ocupado, volumen `chibchaweb-pgdata`).
5. **Arquitectura:** capas `domain`, `application`, `infrastructure` y `presentation` bajo el paquete
   `edu.udistrital.ChibchaWeb`, con la regla de dependencia de `CLAUDE.md` 4.1. Las anotaciones JPA y Hibernate
   solo se permiten en `infrastructure.persistence`. Las entidades de dominio se mapean a entidades JPA
   propias de esa capa, como en el "Modelo de Persistencia" del modelo.
6. **Composition root:** `edu.udistrital.ChibchaWeb.App`.
7. **Convenciones Java:** los nombres de carpeta de `CLAUDE.md` 4.2 se adaptan a paquetes Java sin guiones bajos
   (`value_objects` → `valueobjects`, `use_cases` → `usecases`). Los tests viven en
   `app/src/test/java/edu/udistrital/ChibchaWeb/{unit/domain, unit/application, integration, acceptance}`.

## Alternativas consideradas

- **Spring Boot + Spring Data JPA:** más productivo, pero introduce un framework que tiende a filtrarse al dominio y
  no es necesario para el alcance del curso.
- **JDBC puro:** sin dependencias, pero obliga a reescribir a mano el mapeo O-R que el modelo ya define para JPA.
- **PostgreSQL instalado nativo:** necesita permisos de administrador y un servicio de Windows; Docker deja el
  entorno reproducible.

## Consecuencias

- `domain` y `application` no pueden importar `jakarta.persistence` ni `org.hibernate`. Hay que vigilarlo en la revisión
  (no se añadió ArchUnit para no sumar dependencias sin aprobación).
- Hace falta Docker Desktop en marcha para las pruebas de integración de persistencia.
- La dependencia Guava que dejó `gradle init` sigue en el build; se puede quitar si ningún CU la necesita.
