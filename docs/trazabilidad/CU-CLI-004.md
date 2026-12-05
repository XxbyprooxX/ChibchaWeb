# Trazabilidad CU-CLI-004 Ordenar Eliminación de Perfil Cliente

- **Estado:** implementado.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-11-30, por recomendación):** U2 = a, U4 = a ([plan](../planes/plan-cu-cli.md)).

## Matriz

| Paso de DA-CLI-004 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Ordenar Eliminación de Perfil» / 3 Mostrar confirmación (Confirmar y Cancelar) | `IRepositorioSolicitudesEliminacion.buscarPendientes` (U4 = a: si ya hay una, la pantalla lo indica) | `OrdenarEliminacionPanel.alMostrar` → `OrdenarEliminacionControlador.solicitudPendiente` → `ServicioEliminarPerfilCliente.listarSolicitudes` | `EliminacionPerfilClienteDesdeLaGuiTest.cuCli004_yCli003_*` | ✓ |
| 5 ¿Opción? [Cancelar] → 7 Mensaje de solicitud cancelada | — | `OrdenarEliminacionPanel.cancelar` (solo pantalla) | (GUI, sin cambios) | ✓ |
| 5 [Confirmar] → 6 Registrar Solicitud de Eliminación | `SolicitudEliminacion` (nace PENDIENTE; `motivo`, U4 = a), `IRepositorioSolicitudesEliminacion.guardar` | `OrdenarEliminacionPanel.confirmar` → `OrdenarEliminacionControlador.ordenarEliminacion` → `ServicioOrdenarEliminacionPerfilCliente.ordenarEliminacion` → `registrar` → `RepositorioSolicitudesEliminacionJpa.guardar`; espejo `EspejoSolicitudesGui.solicitud` | `cuCli004_fp_confirmarRegistraLaSolicitudPendienteYAvisaAlAdministrador` | Δ K2 |
| 8 Enviar notificación de la solicitud al Administrador | `INotificador.notificarSolicitudEliminacion` | `ServicioOrdenarEliminacionPerfilCliente.avisarAlAdministrador` → `BandejaCorreoSimulada.notificarSolicitudEliminacion` | `cuCli004_fp_*`, `cuCli004_fa1_siFallaElAvisoAlAdministradorLaSolicitudQuedaRegistrada` | Δ K3 |
| 10 Mensaje de solicitud registrada | — | `ResultadoSolicitudEliminacion(SOLICITUD_REGISTRADA)` → `Mensajes.exito` | `cuCli004_fp_*` | ✓ |
| (sin nodo) Ya hay una solicitud pendiente | regla U4 = a | `ServicioOrdenarEliminacionPerfilCliente.tieneSolicitudPendiente` → `SOLICITUD_YA_PENDIENTE` → `ExcepcionNegocio` | `cuCli004_fe1_unaSegundaSolicitudPendienteSeRechaza` | Δ K2 |
| (sin nodo) La sesión no es de un cliente | actor Cliente | `CLIENTE_NO_ENCONTRADO` | `cuCli004_fe3_soloUnClientePuedeOrdenarLaEliminacion` | ✓ |
| Evento «Error al conectar a la base de datos» → 14 | `ErrorAccesoDatos` | `ServicioOrdenarEliminacionPerfilCliente.ordenarEliminacion` (catch) → `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuCli004_fe2_errorAlConectarALaBaseDeDatos` | ✓ |

## Diferencias DA / modelo ↔ código

| ID | Diferencia | Salida |
|---|---|---|
| K1 | `ordenarEliminacion(idCliente)` recibe el id; el código recibe el nombre de usuario del cliente en sesión, porque durante la transición los ids de la GUI no son los de PostgreSQL. | Temporal; se revisa al retirar la GUI simulada. |
| K2 | La GUI pide un motivo y rechaza una segunda solicitud pendiente; el modelo no tiene `motivo` ni esa regla. | U4 = a. v16: `SolicitudEliminacion.motivo` y la decisión «¿Ya tiene una solicitud pendiente?». |
| K3 | El modelo avisa con `notificarSolicitudEliminacion(idSolicitud)`; el código pasa el nombre del cliente (es lo que dice el correo). Si el aviso falla, la solicitud queda registrada (el DA no tiene evento de red). | v16: parámetro `nombreCliente`. |
