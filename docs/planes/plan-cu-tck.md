# Plan CU-TCK-001…005 Soporte Técnico

- **Estado:** decisiones K1–K7 tomadas por recomendación el 2026-12-01 (el usuario pidió avanzar sin esperar).
- **Trazabilidad:** sin DS. La cadena es **CU → DA → modelo de dominio → código → test** (ADR-006).
- **Patrón del modelo:** State (Gamma et al.; Kuchana p. 379): `Ticket` es el Context; `EstadoTicket` es la clase State, con los estados `EstadoPendiente`, `EstadoEnAtencion`, `EstadoNoResuelto` y `EstadoResuelto`.

## 1. Qué dice el modelo

| CU | DA | Modelo v15 (`ServicioSoporte`) |
|---|---|---|
| TCK-001 Gestionar Soporte Técnico | Menú del módulo | — |
| TCK-002 Generar Ticket | Pasos: formulario (Enviar y Cancelar) → «Capturar datos» → «Registrar ticket con la información complementaria» → ticket registrado. Evento: error de base de datos. | `generarTicket(sesion, datos)` hace, en orden: <br>1. `buscarPorCuenta` del cliente. <br>2. Nivel 1. <br>3. Sitio del cliente. <br>4. `crear Ticket` (Pendiente por `EstadoTicket.estadoInicial`). <br>5. `validarDatosObligatorios`. <br>6. `guardar`. |
| TCK-003 Consultar Tickets | Pasos: filtros (Buscar y Limpiar) → «Ejecutar consulta» → **¿Hay algún elemento?** (No: sin resultados; Sí: lista) → detalle con Escalar y Resolver. Evento: error de base de datos. | `consultarTickets(criterio)` → `repositorioTickets.buscarPorCriterio` (fecha, estado, ID y nivel). |
| TCK-004 Escalar Ticket | Pasos: niveles distintos al actual → elegir → «Actualizar nivel de servicio» → ticket escalado. Evento: error de base de datos. | `escalarTicket(idTicket, codigoNivel)` → `Ticket.cambiarNivel` (State) → `guardar`. |
| TCK-005 Resolver Ticket | Pasos: «Asignar el ticket al técnico (En atención)» → formulario de solución → estado Resuelto / No resuelto → «Actualizar estado y solución» → ticket actualizado. Evento: error de base de datos. | `atenderTicket(sesion, idTicket)` → `Ticket.tomar(empleado)`. <br>`resolverTicket(sesion, idTicket, solucion, resuelto)` → `registrarSolucion` o `registrarNoResuelto` (State) → `guardar`. |

## 2. Decisiones (tomadas por recomendación)

| # | Hueco | Decisión |
|---|---|---|
| K1 | **Estado En atención.** La GUI presentada tiene solo tres estados (Pendiente, Resuelto y No resuelto) y no tiene un paso para tomar el ticket. | Se implementa el State del modelo con sus cuatro estados. Al guardar la solución, el controlador llama primero a `AtenderTicket` (toma el ticket; no hace nada si ya lo tiene el mismo técnico) y después a `ResolverTicket`. Si la solución no es válida, el ticket queda En atención y asignado, como dice el modelo para «Cancelar». En la GUI, En atención se ve como Pendiente con técnico asignado. |
| K2 | **Quién puede tomar el ticket.** El modelo exige que el técnico atienda el nivel actual. | Se respeta: un técnico de nivel 1 no resuelve un ticket de nivel 2. La pantalla lo muestra como error de negocio. |
| K3 | **Escalar.** El modelo y el DA permiten cualquier nivel distinto al actual (subir o bajar); la GUI presentada solo ofrece niveles superiores. | El servicio sigue el modelo. La pantalla se conserva tal como se presentó (ADR-003). |
| K4 | **Reglas de la GUI.** La fecha del incidente no puede ser futura, el sitio es obligatorio, la solución es obligatoria y un cliente solo ve sus tickets. | Se aplican. Las de datos van al dominio (`Ticket`); la del cliente va en la consulta, como en CONS. Se registran para la v16. |
| K5 | **Fecha de creación.** La GUI la muestra y filtra por ella; el modelo solo tiene `fechaIncidente`. | Se agrega `fechaCreacion` a `Ticket`, para la v16. El filtro de fechas usa la de creación, como la GUI. |
| K6 | **Transición.** Los ids de la GUI no son los de PostgreSQL. | PostgreSQL es la fuente. Los tickets de la GUI se siembran una vez en PostgreSQL. La lista de tickets de la GUI se reconstruye desde PostgreSQL (con el id de PostgreSQL) al arrancar y después de cada operación. Así «Mis tickets» y los contadores del menú siguen funcionando. |
| K7 | **Reloj.** `registrarSolucion` guarda «la fecha de resolución», pero el dominio no lee el reloj (CLAUDE.md 5.5). | El momento llega como parámetro desde el servicio, que tiene el `Reloj` inyectado. |

## 3. Archivos

| Capa | Cambio |
|---|---|
| modelo.dominio | `Ticket`, `EstadoTicket` y sus 4 estados, `TransicionNoPermitida`, `IRepositorioTickets` (con `CriterioTickets`) |
| modelo.servicios | `GenerarTicket`, `ConsultarTickets`, `EscalarTicket`, `AtenderTicket` y `ResolverTicket`; DTO `DatosTicket`, `ResumenTicket` y `ResultadoTicket` |
| modelo.persistencia | `TicketJpa`, `RepositorioTicketsJpa`, siembra de tickets en `DatosInicialesDesdeGui` |
| controlador | `SoporteControlador` (los 4 puertos de la GUI) y el espejo de tickets |
| tests | `TicketEstadosTest` (State), `CuTck002…005` y `SoporteDesdeLaGuiTest` |
