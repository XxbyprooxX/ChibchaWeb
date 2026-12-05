# Trazabilidad CU-CLI-003 Eliminar Perfil Cliente

- **Estado:** implementado.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-11-30, por recomendación):** U2 = a, U3 = a, U5 = a ([plan](../planes/plan-cu-cli.md)).

## Matriz

| Paso de DA-CLI-003 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Solicitudes de Eliminación» / 3 Mostrar lista | `IRepositorioSolicitudesEliminacion.buscarPendientes`, `SolicitudEliminacion.estaPendiente` | `SolicitudesEliminacionPanel.alMostrar` → `EliminarPerfilClienteControlador.solicitudesEliminacion` → `ServicioEliminarPerfilCliente.listarSolicitudes` → `RepositorioSolicitudesEliminacionJpa.buscarPendientes`; espejo `EspejoSolicitudesGui` | `cuCli003_fp_laListaMuestraLasSolicitudesPendientes`, `EliminacionPerfilClienteDesdeLaGuiTest.cuCli003_*` | Δ L2 |
| 4 Seleccionar solicitud / 5 Mostrar detalle y datos del cliente | `SolicitudEliminacion.solicitante` | `SolicitudesEliminacionPanel` (datos del cliente de la GUI) | (GUI, sin cambios) | ✓ |
| 7 ¿Opción? [Cancelar] → 9 Operación cancelada | — | `SolicitudesEliminacionPanel.cancelar` (solo pantalla; la solicitud sigue pendiente) | (GUI, sin cambios) | Δ L3 (U5 = a) |
| 7 [Eliminar] → 8 Eliminar Registro del Cliente | `SolicitudEliminacion.marcarAtendida`, `Usuario.desactivar` (U3 = a), `IRepositorioSolicitudesEliminacion.guardar` (solicitud y estado de la cuenta en una transacción) | `SolicitudesEliminacionPanel.eliminar` → `EliminarPerfilClienteControlador.atenderEliminacion` → `ServicioEliminarPerfilCliente.eliminarPerfilCliente` → `eliminar`; espejo `EspejoSolicitudesGui.eliminarCliente` | `cuCli003_fp_eliminarAtiendeLaSolicitudYLaCuentaQuedaInactiva`, `EliminacionPerfilClienteDesdeLaGuiTest.cuCli004_yCli003_*` | Δ L1 |
| 10 Mensaje de eliminación exitosa | — | `PERFIL_ELIMINADO` → `Mensajes.exito` | `cuCli003_fp_*` | ✓ |
| (sin nodo) La solicitud ya fue atendida | `estaPendiente()` | `SOLICITUD_NO_PENDIENTE` → `ExcepcionNegocio` → `Mensajes.advertencia` y la lista se recarga | `cuCli003_fe1_unaSolicitudYaAtendidaNoSeVuelveAAtender` | ✓ |
| Evento «Error al conectar a la base de datos» → 15 | `ErrorAccesoDatos` | `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` | `cuCli003_fe2_errorAlConectarALaBaseDeDatos` | ✓ |

## Diferencias DA / modelo ↔ código

| ID | Diferencia | Salida |
|---|---|---|
| L1 | «Eliminar Registro del Cliente» es lógico: la cuenta queda INACTIVA y el cliente queda en PostgreSQL como solicitante [1] de la solicitud; sale de la GUI. | U3 = a. v16: nota en `eliminarCuenta` / `atenderSolicitudEliminacion`. |
| L2 | La lista muestra solo las pendientes (`buscarPendientes` del modelo); la GUI presentada mostraba también las atendidas. | Se sigue el modelo. |
| L3 | El modelo cancela la solicitud con `atenderSolicitudEliminacion(id, false)`; el DA y la GUI solo muestran «operación cancelada». | U5 = a (manda el DA). v16: quitar la rama `cancelar` de la nota o añadir la acción al DA. |

## Pendientes conocidos (no bloquean)

- La regla «una sola solicitud pendiente» (U4 = a) se comprueba antes de guardar, sin índice único parcial en la base; dos confirmaciones simultáneas del mismo cliente podrían crear dos. La pantalla desactiva «Confirmar» cuando ya hay una.
