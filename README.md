# ChibchaWeb

Sistema de gestión de ChibchaWeb (hosting y registro de dominios). Java 25 + JPA/Hibernate + PostgreSQL 17, con GUI
Swing. Reglas del proyecto en `CLAUDE.md`.

## Requisitos

- JDK 25 (Gradle lo usa como toolchain).
- Docker Desktop encendido.

## Levantar la base de datos

La primera vez, desde la carpeta del proyecto:

```
docker compose up -d
```

Crea el contenedor `chibchaweb-db` con PostgreSQL 17 en el puerto 5432: base `chibchaweb`, usuario `chibcha`, clave
`chibcha`. Las veces siguientes basta con:

```
docker start chibchaweb-db
```

Si ya tienes otro PostgreSQL en el puerto 5432, detenlo o cambia el puerto en `docker-compose.yml` y define
`CHIBCHAWEB_DB_URL` (por ejemplo `jdbc:postgresql://localhost:5433/chibchaweb`). También existen
`CHIBCHAWEB_DB_USUARIO` y `CHIBCHAWEB_DB_CLAVE`.

## Ejecutar

```
.\gradlew.bat run
```

Al arrancar, la aplicación crea sus tablas y carga los datos iniciales en el esquema `chibchaweb`.

### Desde NetBeans

1. Arranca la base (`docker start chibchaweb-db`, o `docker compose up -d` la primera vez).
2. *File → Open Project* y elige la carpeta `ChibchaWeb` (la raíz, la que tiene `settings.gradle`). NetBeans la abre
   como proyecto Gradle y descarga las dependencias, Hibernate incluido, la primera vez.
3. Clic derecho sobre el proyecto → *Run* (ejecuta la tarea `run` de `app`).

Requisitos: NetBeans 25 o superior y JDK 25 instalado (Gradle lo usa como toolchain). Si NetBeans muestra un error
de Gradle al abrir, en *Tools → Options → Java → Gradle* elige un JDK 21 o superior para ejecutar Gradle.

La consola ya no muestra los avisos de arranque de Hibernate (versión, «built-in connection pool», «No JTA
platform»): eran informativos, no errores. Si la base no está levantada, la app muestra un mensaje y se cierra.

## Ver los datos

PostgreSQL no es una página web: `http://localhost:5432` en el navegador no muestra nada. Para ver las tablas usa
pgAdmin, DBeaver o:

```
docker exec -it chibchaweb-db psql -U chibcha -d chibchaweb
```

Las tablas están en el esquema **`chibchaweb`**, no en `public` (por ejemplo `select * from chibchaweb.usuario;`).
Los esquemas `pruebas_*` los crean las pruebas.

## Pruebas

```
.\gradlew.bat test
```

Necesitan la base levantada.
