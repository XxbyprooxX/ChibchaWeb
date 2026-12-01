# Plan CU-CONS-001…004 Consultas

- **Estado:** el 2026-12-01 tomé las decisiones R1–R4 por recomendación; el usuario pidió avanzar sin esperar.
- **Trazabilidad:** ningún CONS tiene DS. Cadena **CU → DA → modelo de dominio → código → test** (ADR-006).
- **Patrón del modelo v15:** Proxy de protección (Kuchana, cap. 39 «Object Authenticator»). `IServicioConsultas` lo implementan `ProxyAutorizacionConsultas` (Proxy) y `ServicioConsultas` (RealSubject).

## 1. Qué dice el modelo

| CU | DA | Operaciones del modelo v15 |
|---|---|---|
| CONS-001 Gestionar Consultas | «Gestionar Consultas» → mostrar Consultar Cliente, Distribuidor y Empleado | — (menú) |
| CONS-002/003/004 Consultar Cliente / Distribuidor / Empleado | filtros (Buscar y Limpiar) → criterios → «Buscar» → capturar → ejecutar consulta → recuperar lista → **¿Hay algún elemento?** (No: sin resultados) → lista → seleccionar → datos básicos → **¿Opción?** (Más detalles / Salir) → consultar datos detallados → vista detallada. Evento: error de BD | **Proxy:** `consultarX(sesion, criterio)` hace `verificarAcceso(sesion, 'CONS-00n', null)`; si el alcance es **PROPIO**, `criterio.idPropietario = buscarPorCuenta(usuario)`; luego delega. `consultarDetalleX(sesion, id)` verifica el permiso y, si el alcance es PROPIO, exige que el id sea el de la persona en sesión. **RealSubject:** `repositorio.buscar(criterio)` → `ResumenPersona`; `buscarPorId` para el detalle |

## 2. Decisiones (tomadas por recomendación)

| # | Hueco | Decisión |
|---|---|---|
| R1 | **Matriz de permisos por rol.** El modelo pide permisos `CONS-002/003/004` con alcance, pero no dice qué rol tiene cuál. | Se toma de la GUI presentada (`ServicioConsultas` simulado). **CONS-002 Cliente:** CLIENTE con alcance PROPIO; ADMINISTRADOR, EMPLEADO, RRHH, SOPORTE y DISTRIBUIDOR con TODOS. **CONS-003 Distribuidor:** DISTRIBUIDOR con PROPIO; ADMINISTRADOR, EMPLEADO, RRHH y SOPORTE con TODOS; CLIENTE sin permiso. **CONS-004 Empleado:** EMPLEADO y SOPORTE con PROPIO; ADMINISTRADOR y RRHH con TODOS; CLIENTE y DISTRIBUIDOR sin permiso. Se siembran como `PermisoSimple` del módulo CONSULTAS con `AsignacionPermiso` y alcance (datos iniciales idempotentes). |
| R2 | **Dónde se consulta.** | En **PostgreSQL**: ya migraron todos los CU que escriben perfiles (ACC-004, CLI, EMP, DIST). La pantalla muestra la copia de la GUI de cada resultado, buscándola por nombre de usuario, porque la tabla y el diálogo de detalle usan los modelos de pantalla. |
| R3 | **Un interactor por CU (CLAUDE.md 4.3) frente al Proxy del modelo**, que agrupa seis operaciones en `IServicioConsultas`. | Manda el modelo (prioridad 2 sobre la convención): `IServicioConsultas`, `ProxyAutorizacionConsultas` y `ServicioConsultas` en `modelo.servicios`. El controlador solo conoce `IServicioConsultas`, así que el Proxy es transparente. |
| R4 | **«Consultar datos detallados» (DA paso 19).** La GUI abría el detalle directamente con el objeto de pantalla. | Antes de abrir el diálogo, el controlador llama a `consultarDetalleX` por el Proxy, que autoriza el acceso y lee la base. Si se niega, la pantalla muestra el mensaje. |

**Criterio de búsqueda:** son los campos de la GUI (Todos, Identificación, Usuario, Correo, Teléfono y Nombre), como `CriterioBusqueda` del modelo.

## 3. Archivos

| Capa | Cambio |
|---|---|
| modelo.dominio | `IRepositorioPersonas.listar(Class<T>)`. Ya existe `Rol.obtenerAlcance(codigo)`. |
| modelo.servicios | `IServicioConsultas`, `ProxyAutorizacionConsultas`, `ServicioConsultas`; DTO `CriterioBusqueda`, `ResumenPersona`; `AccesoDenegado` (dominio) |
| modelo.persistencia | `RepositorioPersonasJpa.listar` |
| transicion | permisos `CONS-002/003/004` por rol en `DatosInicialesDesdeGui` |
| controlador | `ConsultasControlador` (implementa `PuertoConsultas`, más la autorización del detalle) |
| vista | `ConsultaPersonasPanel` pide el detalle por el puerto antes de abrir el diálogo |
| tests | `CuCons002…`, `CuCons003…`, `CuCons004…` y `ConsultasDesdeLaGuiTest` |
