# DS-ACC-004 y DS-ACC-006 — cambios para la v16 (desde el código)

ACC-004 (crear perfil) y ACC-006 (verificación del correo) **todavía no están migrados** a la Capa de Servicios:
siguen con los servicios simulados de la GUI (ADR-003). Solo cambian en la v16 los mensajes que el código ya cambió.

## DS-ACC-004 Crear Perfil (`CrearPerfilPanel.confirmar`)

| # v15 | Mensaje v15 | Mensaje v16 (código actual) | Motivo |
|---|---|---|---|
| ref ACC-005 | `crearPerfilPanel → servicio : ServicioPerfiles: validar(datos, Rol.CLIENTE, null)` | `crearPerfilPanel → servicio : PuertoCrearPerfil: validar(datos, Rol.CLIENTE, null)`; el `ref` apunta al **DS-ACC-005 v16** | Fase 2 (puertos) y D1 de ACC-005 |
| ref ACC-006 | `VerificacionCorreoDialog.verificar(this, datos.correo)` | `crearPerfilPanel → acceso : PanelAcceso: servicios() : ServiciosPresentacion` → `verificacionCorreo(datos.correo) : PuertoVerificacionCorreo` → `VerificacionCorreoDialog.verificar(this, datos.correo, servicioVerificacion)` | D11: el diálogo ya no crea el servicio |
| — | `crearPerfilPanel → servicio : ServicioPerfiles: crearCliente(datos)` | `crearPerfilPanel → servicio : PuertoCrearPerfil: crearCliente(datos)` (sigue simulado) | Fase 2 |

Las líneas de vida `ServicioPerfiles` y `ValidadorDatos` salen del DS-ACC-004; entra `servicio : PuertoCrearPerfil`
(«interface»). El resto del diagrama (formulario, mensajes de error, `Mensajes.*`) no cambia.

## DS-ACC-006 Realizar Autenticación en Dos Pasos (`VerificacionCorreoDialog`)

> **Reemplazado** por la especificación completa [DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.md](DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.md) (ACC-006 ya migrado). Se conserva como historia de la fase 2.

| # v15 | Mensaje v15 | Mensaje v16 (código actual) | Motivo |
|---|---|---|---|
| 1 | `crearPerfilPanel → VerificacionCorreoDialog: verificar(padre, correo)` | `verificar(padre, correo, servicio : PuertoVerificacionCorreo)` | D11 |
| 5 | `d → servicio: «create» ServicioVerificacionCorreo(correo)` | se elimina: `servicio : PuertoVerificacionCorreo` existe antes del evento (lo crea `ServiciosPresentacion.verificacionCorreo(correo)`) y el constructor `VerificacionCorreoDialog(w, correo, servicio)` lo recibe | D11 |
| resto | `servicio : ServicioVerificacionCorreo` | `servicio : PuertoVerificacionCorreo` («interface»; los mensajes `enviarCodigo`, `validar`, `getEnviosRealizados`, `getIntentosRestantes` no cambian) | Fase 2 |

Cuando ACC-006 se migre a la Capa de Servicios se generará su DS v16 completo, como el de ACC-005.
