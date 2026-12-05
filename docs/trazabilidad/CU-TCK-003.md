# Trazabilidad CU-TCK-003 Consultar Tickets

- **Estado:** implementado; las diferencias marcadas Δ están registradas en `discrepancias.md` y las decide el equipo (v16).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** K1–K7 ([plan](../planes/plan-cu-tck.md)). Patrón del modelo: State (`Ticket` = Context; `EstadoTicket` con `EstadoPendiente`, `EstadoEnAtencion`, `EstadoNoResuelto` y `EstadoResuelto`).

## Matriz

| Paso de DA-TCK-003 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 «Consultar Tickets» / 3 Filtros (Buscar y Limpiar) / 4 Criterios y «Buscar» / 5 Capturar datos | `CriterioBusqueda` (fecha, estado, ID y nivel) | `ConsultarTicketsPanel` / `MisTicketsPanel` → `SoporteControlador.buscar` → `CriterioConsultaTickets` | `cuTck003_fp_porIdConElCodigoQueMuestraLaPantalla`, `cuTck003_fp_porNivelYFecha` | ✓ |
| 6 Ejecutar consulta / 7 Recuperar lista | `repositorioTickets.buscarPorCriterio` | `ServicioConsultarTickets.consultarTickets` → `RepositorioTicketsJpa.buscarPorCriterio` | `cuTck003_fp_elTecnicoVeLosTicketsQueCumplenElCriterio`, `cuTck003_fa2_unClienteSoloVeSusTickets`, `SoporteDesdeLaGuiTest.cuTck003_fa2_elClienteSoloVeSusTickets` | Δ AT3 (K4) |
| 8 ¿Hay algún elemento? [No] → 9 Sin resultados (Finalizar) | — | lista vacía → mensaje de la pantalla | `cuTck003_fa1_busquedaSinResultados` | ✓ |
| 8 [Sí] → 10 Lista → 12 Seleccionar → 14 Detalle (Escalar y Resolver) | `Ticket.permiteModificacion()` | `ConsultarTicketsPanel.seleccionar` (botones según el estado) | `SoporteDesdeLaGuiTest.cuTck004_y_cuTck005_*` | ✓ |
| Evento «Error al conectar a la base de datos» → 16 | `ErrorAccesoDatos` | `ListadoTickets.errorConexionBd` → `ExcepcionBaseDatos` | `cuTck003_fe1_errorAlConectarALaBaseDeDatos`, `SoporteDesdeLaGuiTest.cuTck003_fe1_errorDeBaseDeDatosLlegaALaPantalla` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AT3 | Que el cliente solo vea sus tickets es regla de la GUI presentada; `consultarTickets(criterio)` no restringe. | v16: agregarlo al criterio o al Proxy de protección. |
