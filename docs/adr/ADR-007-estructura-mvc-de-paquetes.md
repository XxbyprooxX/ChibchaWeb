# ADR-007 Estructura de paquetes MVC (vista, controlador, modelo)

- **Fecha:** 2026-11-30
- **Estado:** aceptada (pedido del usuario); `modelo.integracion` pasó a `modelo.servicios.integracion` en ADR-008
- **Relacionado con:** ADR-003 (GUI reutilizada), ADR-005 (orden estricto de capas), ADR-006 (DS = código)

## Contexto

El proyecto es Java orientado a objetos con GUI Swing. Los paquetes seguían la nomenclatura de arquitectura limpia:
`presentation`, `application`, `domain` e `infrastructure`. Esa nomenclatura no deja ver a simple vista el patrón
**MVC** que el equipo explica en el curso. El usuario pidió dividir las carpetas para que el MVC se vea claro, sin
romper el orden GUI → Capa de Servicios → Modelo de negocio → Base de datos (ADR-005).

## Decisión

Los paquetes de `edu.udistrital.ChibchaWeb` se reorganizan así, con `git mv` para conservar el historial:

| Antes | Ahora | Rol en el MVC |
|---|---|---|
| `presentation.vistas`, `componentes`, `principal`, `navegacion`, `tema` | `vista.*` | **Vista**: pantallas, diálogos y componentes Swing |
| `presentation.controllers` | `controlador` | **Controlador**: adaptadores de entrada que llaman a la Capa de Servicios |
| `presentation.puertos` | `controlador.puertos` | Lo que la vista le pide al controlador |
| `presentation.mappers` | `controlador.mappers` | Pantalla ↔ DTO de la Capa de Servicios |
| `presentation.simulado` | `controlador.simulado` | Servicios simulados de la GUI para los CU aún no migrados (ADR-003) |
| `application` | `modelo.servicios` | **Modelo**: Capa de Servicios (Fowler, Service Layer) |
| `domain` | `modelo.dominio` | **Modelo**: Modelo de negocio (Fowler, Domain Model) y Repository |
| `infrastructure.persistence` (+ `config`) | `modelo.persistencia` (+ `config`) | **Modelo**: base de datos (JPA/PostgreSQL) |
| `infrastructure.external` | `modelo.integracion` | **Modelo**: Gateways y Adapter hacia sistemas externos |
| `transicion`, `App` | sin cambios | Puente temporal y composition root |

Los subpaquetes internos (`usecases`, `dto`, `ports`, `entities`…) no cambian, para no mezclar el cambio de
estructura con cambios de nombres de clases.

`ArquitecturaCapasTest` verifica las reglas:

- `vista` solo usa `controlador`: nunca `modelo.*`, `transicion` ni JPA.
- `controlador` solo usa `modelo.servicios`: nunca `vista`, `modelo.dominio`, `modelo.persistencia`, `modelo.integracion` ni `transicion`.
- `modelo.servicios` usa `modelo.dominio` y define puertos: nunca adaptadores ni JPA.
- `modelo.dominio` no depende de nada.
- `modelo.persistencia` depende solo de `modelo.dominio` (y de JPA).
- `modelo.integracion` implementa puertos de `modelo.servicios`.

## Alternativas consideradas

- **Dejar los nombres de arquitectura limpia:** no cumple el pedido. El MVC solo se vería en la documentación.
- **Traducir también los subpaquetes** (`usecases` → `casosdeuso`, …): se descartó por ahora para que el cambio sea solo de estructura. Se puede hacer después en un commit aparte.
- **Poner los puertos de la GUI en `vista`:** la vista los usa, pero los implementan los controladores. Con los puertos en `controlador` se cumple «la vista solo usa el controlador».

## Consecuencias

- El orden de capas de ADR-005 se mantiene; solo cambian los nombres. Las 122 pruebas siguen en verde y la GUI no cambia, porque no se tocó ninguna pantalla, solo `package` e `import`.
- Los DS v16 y las matrices de trazabilidad nombran clases, no paquetes, así que siguen valiendo. CLAUDE.md (§1, §4, §5.5, §6.4, §8) usa los nombres nuevos.
- Los ADR anteriores conservan los nombres de su fecha; este ADR da la equivalencia.
