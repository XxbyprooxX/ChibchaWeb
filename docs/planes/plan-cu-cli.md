# Plan CU-CLI-001…004 Gestión del Cliente

- **Estado:** decisiones U1–U5 tomadas por recomendación (el usuario pidió avanzar sin esperar, 2026-11-30).
- **Trazabilidad:** ningún CLI tiene DS. Cadena **CU → DA → modelo de dominio → código → test** (ADR-006).
- **Paquetes:** ADR-007, orden estricto de capas (ADR-005).

## 1. Qué dice el modelo

| CU | DA | Operación del modelo v15 (`ServicioPerfilCliente`) |
|---|---|---|
| CLI-001 Gestionar Perfil Cliente | «Gestión del Cliente» → mostrar Modificar, Eliminar (admin) y Ordenar eliminación | — (menú; lo extienden CLI-002/003/004) |
| CLI-002 Modificar Perfil Cliente (incluye ACC-005) | formulario con datos actuales → editar datos personales y modo de pago → Guardar → ACC-005 → ¿Datos válidos? → guardar en la BD / error de datos; evento error de BD | `modificarPerfil(idCliente, datos)`: buscarPorId; set correo, teléfono, dirección; validar (ACC-005); guardar |
| CLI-003 Eliminar Perfil Cliente (Administrador) | lista de solicitudes → seleccionar → detalle → ¿Eliminar/Cancelar? → eliminar registro del cliente / operación cancelada; evento error de BD | `listarSolicitudesEliminacion()` (buscarPendientes); `atenderSolicitudEliminacion(id, confirmar)`: [sí] marcarAtendida + eliminarCuenta(cliente); [no] cancelar |
| CLI-004 Ordenar Eliminación (Cliente) | confirmación → ¿Confirmar/Cancelar? → registrar solicitud → notificar al Administrador / solicitud cancelada; evento error de BD | `ordenarEliminacion(idCliente)`: crear `SolicitudEliminacion` PENDIENTE; guardar; `notificador.notificarSolicitudEliminacion(id)` |

Dominio: `SolicitudEliminacion` (fechaSolicitud, estado, fechaAtencion, solicitante: Cliente [1]; `estaPendiente`,
`marcarAtendida`, `cancelar`), `EstadoSolicitudEliminacion` (PENDIENTE, ATENDIDA, CANCELADA),
`IRepositorioSolicitudesEliminacion` (buscarPorId, buscarPendientes, guardar), `INotificador.notificarSolicitudEliminacion`.

## 2. Decisiones (tomadas por recomendación)

| # | Hueco | Opciones | Decisión |
|---|---|---|---|
| U1 | **Qué edita CLI-002.** El modelo actualiza correo, teléfono y dirección; el DA dice «datos personales y modo de pago»; la GUI presentada deja editar además nombre, identificación, usuario, contraseña (opcional), paquete/plan y una tarjeta nueva (opcional). | (a) lo que deja la GUI presentada; (b) solo lo del modelo. | **(a)**: la pantalla no cambia y cubre el DA. Se registra para la v16. |
| U2 | **Transición.** Las pantallas aún simuladas (consultas, pagos, dominios, tickets) leen los clientes de la memoria de la GUI. | (a) guardar en PostgreSQL y reflejar el cambio en la copia de la GUI; (b) solo PostgreSQL. | **(a)**, como en ACC-004. |
| U3 | **Cómo se elimina (CLI-003).** `solicitante` es [1]: borrar el cliente dejaría la solicitud sin solicitante. | (a) eliminación lógica: la cuenta queda INACTIVA (no puede entrar ni recuperar la clave), el cliente sale de la GUI y queda en PostgreSQL como historial de la solicitud; (b) borrado físico del cliente y la cuenta. | **(a)**: respeta la multiplicidad del modelo. |
| U4 | **Motivo y solicitud repetida (CLI-004).** La GUI pide un motivo y rechaza una segunda solicitud pendiente; el modelo no tiene `motivo` ni esa regla. | (a) seguir la GUI: atributo `motivo` y una sola solicitud pendiente por cliente; (b) solo lo del modelo. | **(a)**. v16: `SolicitudEliminacion.motivo`. |
| U5 | **Cancelar en CLI-003.** El DA y la GUI solo muestran «operación cancelada»; el modelo (`atenderSolicitudEliminacion(id, false)`) cancela la solicitud. | (a) seguir el DA: cancelar no cambia la solicitud; (b) seguir el modelo. | **(a)**: el DA manda sobre la nota de la operación. La solicitud sigue pendiente. |

Además: la lista de CLI-003 muestra las solicitudes **pendientes** (`buscarPendientes` del modelo); la GUI mostraba
también las atendidas. Las operaciones reciben el **nombre de usuario** del cliente en sesión en lugar de `idCliente`,
porque durante la transición los ids de la GUI no son los de PostgreSQL. Si falla el aviso al Administrador, la
solicitud queda registrada (como en la GUI; el DA no tiene evento de red).

## 3. Archivos

| Capa | Cambio |
|---|---|
| modelo.dominio | `SolicitudEliminacion`, `EstadoSolicitudEliminacion`, `IRepositorioSolicitudesEliminacion`; `Persona.actualizarDatosPersonales`, `Usuario.cambiarNombreUsuario`/`desactivar`, `SitioWeb.cambiarPlan` |
| modelo.servicios | `ModificarPerfilCliente`, `OrdenarEliminacionPerfil`, `ListarSolicitudesEliminacion`, `EliminarPerfilCliente`; DTO; `INotificador.notificarSolicitudEliminacion` |
| modelo.persistencia | `SolicitudEliminacionJpa`, `RepositorioSolicitudesEliminacionJpa`; `RepositorioPersonasJpa.guardar` actualiza una persona existente |
| modelo.integracion | `BandejaCorreoSimulada.notificarSolicitudEliminacion` |
| controlador | `ModificarPerfilClienteControlador`, `EliminarPerfilClienteControlador`, `OrdenarEliminacionControlador` (con el espejo hacia la GUI) |
| vista | sin cambios de pantalla |
| tests | `CuCli002…`, `CuCli003…`, `CuCli004…` (aceptación) e integración con PostgreSQL |
| docs | `docs/trazabilidad/CU-CLI-00X.md`, `trazabilidad.md`, `discrepancias.md` |

CLI-001 es el menú del módulo (`GestionClientePanel`): no tiene lógica de negocio; su matriz enlaza el DA con la
pantalla y con los CU que lo extienden.
