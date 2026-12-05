# Trazabilidad CU-TCK-004 Escalar Ticket

- **Estado:** implementado; las diferencias marcadas Δ están registradas en `discrepancias.md` y las decide el equipo (v16).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** K1–K7 ([plan](../planes/plan-cu-tck.md)). Patrón del modelo: State (`Ticket` = Context; `EstadoTicket` con `EstadoPendiente`, `EstadoEnAtencion`, `EstadoNoResuelto` y `EstadoResuelto`).

## Matriz

| Paso de DA-TCK-004 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 «Escalar Ticket» / 3 Niveles distintos al actual / 4 Elegir nivel | `ServicioSoporte.listarNivelesDisponibles` | `EscalarTicketDialog` (la pantalla presentada ofrece solo niveles superiores) | — | Δ AT4 (K3) |
| 5 Actualizar nivel de servicio del ticket | `Ticket.cambiarNivel` → `EstadoTicket.cambiarNivel` (State): Pendiente → Pendiente; En atención y No resuelto → Pendiente sin técnico; Resuelto no lo permite | `ServicioEscalarTicket.escalarTicket` → `RepositorioTicketsJpa.guardar` | `cuTck004_fp_elTicketPasaAlNivelElegidoYSiguePendiente`, `cuTck004_fp_unTicketEnAtencionQuedaPendienteSinTecnico`, `cuTck004_fe1_alMismoNivelNoSePermite`, `cuTck004_fe1_unTicketResueltoNoSeEscala`, `TicketEstadosTest.*cambiarNivel*` | ✓ |
| 6 Ticket escalado (Aceptar) → 9 Lista de tickets | — | `ConsultarTicketsPanel.escalar` | `SoporteDesdeLaGuiTest.cuTck004_y_cuTck005_escalarYResolverPorElTecnicoDelNivel` | ✓ |
| Evento «Error al conectar a la base de datos» → 11 | `ErrorAccesoDatos` | `ResultadoTicket.ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuTck004_fe2_errorAlConectarALaBaseDeDatos` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AT4 | El modelo y el DA permiten cualquier nivel distinto al actual; la pantalla presentada solo ofrece niveles superiores. El servicio sigue el modelo; la pantalla se conserva (ADR-003). | Confirmar con el equipo. |
