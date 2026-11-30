# ADR-005 Orden estricto de capas: GUI → Capa de Servicios → Modelo de dominio → Base de datos

- **Fecha:** 2026-11-30
- **Estado:** aceptada (decisión del equipo)

## Contexto

El modelo v15 sigue la arquitectura en capas de Fowler (*Patterns of Enterprise Application Architecture*,
cap. 1): Capa de Servicios → Entidades de Dominio; Repositories (interfaces) en el dominio; Modelo de
Persistencia (JPA) que implementa los Repositories; Modelo Relacional (PostgreSQL). Los patrones de diseño
siguen a Gamma et al. (1994) como origen y a Kuchana (2004) para su estructura (Template Method, Adapter,
Composite, State, Iterator, Proxy de protección, Strategy). El equipo exige que el programa real (sin datos
simulados) respete ese orden sin atajos.

## Decisión

Toda operación recorre las capas en este orden, **sin saltarse ninguna**:

```
GUI (presentation) ──► Capa de Servicios (application) ──► Modelo de dominio (domain) ──► Base de datos
                                                             (entidades + interfaces      (infrastructure.persistence:
                                                              Repository)                  JPA + PostgreSQL)
```

1. **GUI:** las pantallas solo hablan con la Capa de Servicios a través de sus puertos (ADR-003). Nunca crean
   entidades del dominio, nunca llaman a un repositorio y nunca usan JPA.
2. **Capa de Servicios** (Fowler, Service Layer, p. 133): un servicio o interactor por caso de uso. Orquesta: obtiene
   los objetos del dominio por las interfaces Repository, les delega las reglas de negocio y devuelve DTO
   (`ResultadoValidacion`, …). No contiene reglas de negocio de una entidad ni SQL/JPA.
3. **Modelo de dominio** (Fowler, Domain Model, p. 116): entidades con su comportamiento y las reglas atómicas
   (p. ej. `Persona.verificarEstructura()` como Template Method, las verificaciones de `TarjetaCredito`). Define las
   interfaces Repository (Fowler, Repository, p. 322); no conoce JPA.
4. **Base de datos:** `infrastructure.persistence` implementa los Repository con JPA/Hibernate sobre PostgreSQL
   (las anotaciones viven solo aquí, ADR-001). Los sistemas externos (franquicias, registrador, correo) se
   alcanzan con Adapter/Gateway desde la Capa de Servicios.
5. Los patrones del modelo se implementan con la estructura de Kuchana y llevan en su Javadoc el patrón y el papel
   de cada clase (p. ej. `Template Method: AbstractClass`).

## Correspondencia con los paquetes del modelo v15

| Paquete del modelo v15 | Capa | Paquete Java |
|---|---|---|
| (pantallas de `chibchaweb-gui`) | GUI | `presentation` (+ `presentation.puertos`, `presentation.controllers` = adaptadores hacia los servicios) |
| Capa de Servicios (Servicios de Aplicación, Validación de Perfiles, Contratos DTO) | Capa de Servicios | `application.usecases`, `application.dto` |
| Capa de Servicios / Integración Externa (IPasarelaPago, INotificador, IRegistradorDominios) | Capa de Servicios (puertos Gateway/Adapter) | `application.ports` |
| Modelo de Dominio (entidades, catálogos, objetos valor) | Modelo de negocio | `domain.entities`, `domain.valueobjects` |
| Repositories (interfaces) | Modelo de negocio | `domain.repositories` |
| Modelo de Persistencia (implementaciones JPA, convertidores, gateways) | Base de datos | `infrastructure.persistence`, `infrastructure.external` |
| Modelo Relacional (PostgreSQL) | Base de datos | esquema de `chibchaweb-db` |

## Contraste del plan de CU-ACC-005 con esta regla

| Punto del plan | ¿Respeta el orden? | Corrección |
|---|---|---|
| `presentation/mappers/DatosPerfilMapper` construía la `Persona` del subtipo según el rol | **No**: la GUI creaba entidades del dominio | El mapper solo traduce el formulario a un DTO de la Capa de Servicios (`DatosPerfil` + tipo de perfil + datos actuales cuando se modifica). La `Persona` la construye el servicio `ValidarDatos`. |
| `ValidarDatos` consulta `IRepositorioPersonas` / `IRepositorioUsuarios` | Sí: las interfaces Repository son del modelo de dominio (paquete "Repositories" del v15) | — |
| Repositorios JPA en `infrastructure.persistence` | Sí: implementan los Repository del dominio | — |
| La GUI resolvía catálogos (tipo de identificación, franquicia) como objetos propios | Sí, mientras use sus propios objetos de pantalla | El DTO lleva **códigos** de catálogo (como `DatosPerfil` del v15: `codigoTipoIdentificacion`, `codigoFranquicia`…); el servicio los resuelve con los Repository de catálogos. |
| Adaptador transitorio sobre el almacén en memoria de la GUI | Riesgo: si viviera en `presentation`, la GUI implementaría interfaces del dominio | Vive en `edu.udistrital.ChibchaWeb.transicion`, junto al composition root, y se elimina cuando migren los CU que guardan perfiles. |
| Exclusión de la propia persona al modificar (CLI-002, EMP-003, DIST-003) | Sí, si la carga la Capa de Servicios | La GUI envía solo el id de la persona; el servicio la carga con `IRepositorioPersonas.buscarPorId` (operación del modelo), conserva sus tarjetas y solo consulta los datos que cambiaron. |

## Alternativas consideradas

- **Que la GUI consulte el dominio o los repositorios para listas sencillas:** más corto, pero rompe el orden
  pedido y reparte reglas por la interfaz.

## Consecuencias

- Durante la migración (ADR-003) el "almacén" de la GUI simulada hace el papel de la base de datos: los
  adaptadores en memoria implementan las mismas interfaces Repository que luego implementa JPA, así que el orden
  de capas ya es el definitivo.
- `ArquitecturaCapasTest` comprueba que `presentation` no importe `domain` ni `infrastructure`, que `application` no
  importe `infrastructure` y que `infrastructure.persistence` (la base de datos) dependa solo del dominio.
