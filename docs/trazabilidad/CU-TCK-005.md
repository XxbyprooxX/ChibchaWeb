# Trazabilidad CU-TCK-005 Resolver Ticket

- **Estado:** implementado; las diferencias marcadas Δ están registradas en `discrepancias.md` y las decide el equipo (v16).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** K1–K7 ([plan](../planes/plan-cu-tck.md)). Patrón del modelo: State (`Ticket` = Context; `EstadoTicket` con `EstadoPendiente`, `EstadoEnAtencion`, `EstadoNoResuelto` y `EstadoResuelto`).

## Matriz

| Paso de DA-TCK-005 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 «Resolver Ticket» → 3 Asignar el ticket al técnico (En atención) | `ServicioSoporte.atenderTicket` → `Ticket.tomar(empleado)` (State; el técnico debe atender el nivel actual) | `SoporteControlador.resolver` → `ServicioResolverTicket.tomarTicket` | `cuTck005_fp_alAtenderQuedaEnAtencionConElTecnico`, `cuTck005_fa2_volverAAbrirResolverNoLoTomaDeNuevo`, `cuTck005_fe1_unTecnicoDeOtroNivelNoLoAtiende`, `TicketEstadosTest.pendiente_*` | Δ AT5 (K1, K2) |
| 9 Formulario de solución (Guardar y Cancelar) / 5 Descripción / 8 Estado (Resuelto / No resuelto) y «Guardar» / 10 Capturar | — | `ResolverTicketDialog` | `SoporteDesdeLaGuiTest.cuTck005_fe1_sinElegirEstadoNoSeResuelve` | ✓ |
| 4 Actualizar estado y solución del ticket en el almacén Ticket | `Ticket.registrarSolucion` (→ Resuelto) / `Ticket.registrarNoResuelto` (→ No resuelto), `repositorioTickets.guardar` | `ServicioResolverTicket.resolverTicket` → `RepositorioTicketsJpa.guardar` | `cuTck005_fp_resueltoGuardaLaSolucionYLaFecha`, `cuTck005_fa1_noResueltoGuardaLoIntentado`, `cuTck005_fe1_sinSolucionNoSeActualizaYQuedaEnAtencion`, `cuTck005_fe1_sinAtenderNoSeResuelve`, `SoporteDesdeLaGuiTest.cuTck004_y_cuTck005_escalarYResolverPorElTecnicoDelNivel` | Δ AT6 (K7) |
| 7 Ticket actualizado (Aceptar) → 12 Lista de tickets | — | `ConsultarTicketsPanel.resolver` | — | ✓ |
| Evento «Error al conectar a la base de datos» → 6 | `ErrorAccesoDatos` | `ResultadoTicket.ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuTck005_fe2_errorAlConectarALaBaseDeDatos` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AT5 | La GUI presentada no tiene el estado En atención ni un paso para tomar el ticket. «Guardar» toma el ticket y registra el resultado. Si falla la solución, el ticket queda En atención y asignado, como el «Cancelar» del modelo. En la GUI, En atención se ve como Pendiente con técnico. | Confirmar con el equipo. |
| AT6 | `registrarSolucion(solucion)` del modelo guarda la fecha; aquí la recibe (`registrarSolucion(solucion, momento)`), porque el dominio no lee el reloj (CLAUDE.md 5.5). | v16: agregar el parámetro. |

## Cambios 2026-12-01 (auditoría y modelo v16)

- La regla "el técnico atiende el nivel del ticket" pasó a `Empleado.atiendeNivel(NivelSoporte)` (operación de la v16), usada por `EstadoPendiente.tomar`; tests `TicketEstadosTest#atiendeNivel_*`.
- Ramas del DA cubiertas en `app/src/test/resources/trazabilidad/ramas-da.tsv` (`ConformidadDiagramasActividadesTest`).
