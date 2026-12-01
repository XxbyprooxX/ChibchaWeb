# Trazabilidad CU-TCK-002 Generar Ticket

- **Estado:** implementado; las diferencias marcadas Δ están registradas en `discrepancias.md` y las decide el equipo (v16).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** K1–K7 ([plan](../planes/plan-cu-tck.md)). Patrón del modelo: State (`Ticket` = Context; `EstadoTicket` con `EstadoPendiente`, `EstadoEnAtencion`, `EstadoNoResuelto` y `EstadoResuelto`).

## Matriz

| Paso de DA-TCK-002 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 «Generar ticket» / 3 Formulario (Enviar y Cancelar) / 4 Ingresar datos / 5 «Enviar» | — | `GenerarTicketPanel` → `SoporteControlador.generarTicket` | `SoporteDesdeLaGuiTest.cuTck002_fp_elTicketGeneradoQuedaEnPostgreSQLYEnLaGui` | ✓ |
| 6 Capturar datos | `repositorioPersonas.buscarPorCuenta` (Cliente reportante), `repositorioNivelesSoporte.buscarPorNumero(1)`, sitio del cliente | `GenerarTicket.generar` | `cuTck002_fe1_soloUnClienteGeneraTickets`, `cuTck002_fe1_sinSitioDelCliente` | ✓ |
| 7 Registrar ticket con la información complementaria | `crear Ticket` → `EstadoTicket.estadoInicial` (Pendiente), `Ticket.validarDatosObligatorios()`, `repositorioTickets.guardar` | `Ticket(...)`, `GenerarTicket.errorDeDatos`, `RepositorioTicketsJpa.guardar` | `cuTck002_fp_elTicketQuedaRegistradoPendienteEnElNivelUno`, `TicketEstadosTest.alCrearseQuedaPendienteEnElNivelUno`, `cuTck002_fe1_datosObligatoriosIncompletos`, `cuTck002_fe1_fechaDelIncidenteFutura`, `SoporteDesdeLaGuiTest.cuTck002_fe1_datosIncompletosLleganALaPantalla` | Δ AT1, AT2 (K4, K5) |
| 8 Ticket registrado (Aceptar) → 11 Menú de soporte | — | `GenerarTicketPanel` | — | ✓ |
| Evento «Error al conectar a la base de datos» → 13 | `ErrorAccesoDatos` | `ResultadoTicket.ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuTck002_fe2_errorAlConectarALaBaseDeDatos` | ✓ |
| Transición: tickets de la GUI presentada | — | `DatosInicialesDesdeGui.cargarTickets`, `SoporteControlador.sincronizarGui` | `SoporteDesdeLaGuiTest.cuTck002_fp_losTicketsDeLaGuiPresentadaEstanEnPostgreSQL` | ✓ (K6) |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AT1 | La fecha del incidente no futura y el sitio obligatorio son reglas de la GUI presentada; el modelo tiene el sitio [0..1]. | v16: `Ticket.fechaIncidenteValida` y confirmar la multiplicidad del sitio. |
| AT2 | `fechaCreacion` no está en el modelo; la GUI la muestra y filtra por ella. | v16: agregar `fechaCreacion` a `Ticket`. |

## Cambios 2026-12-01 (auditoría y modelo v16)

- Si falta el nivel 1 en el catálogo, `GenerarTicket` devuelve `ERROR_CONEXION_BD` (FE-2) en lugar de una `IllegalStateException`; test `cuTck002_fe2_sinElNivel1EnElCatalogoSaleComoErrorDeDatosSinExcepcion`.
- Ramas del DA cubiertas en `app/src/test/resources/trazabilidad/ramas-da.tsv` (`ConformidadDiagramasActividadesTest`).
