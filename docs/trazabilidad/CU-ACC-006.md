# Trazabilidad CU-ACC-006 Realizar Autenticación en Dos Pasos

- **Estado:** implementado.
- **Cadena:** CU → DA → DS → código → test (ADR-006).
- **DS de referencia:** el código coincide con la especificación v16 [`DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.md`](../modelo-v16/DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.md). Dibujado en el .qea v16 el 2026-12-02 desde el código ([`DS-ACC-006`](../modelo-v16/modelo/secuencia/DS-ACC-006-realizar-autenticacion-en-dos-pasos.md); desde el 2026-12-03 un solo diagrama en UML 2.x, con try/catch en marcos y `ref` con gates), pendiente de la revisión del usuario en EA.
- **Decisiones del usuario (2026-11-30):** P1 = A, P2 = a, P3 = i ([plan](../planes/plan-cu-acc-006.md)).

## Matriz

| Paso de DA-ACC-006 | Mensaje(s) del DS v16 | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 25→23 parámetro `correo` | 1–4, 7 | `CrearPerfilPanel` → `VerificacionCorreoDialog.verificar(this, correo, servicio)`; `VerificacionEnCurso.para(correo)` | `VerificacionCorreoDesdeLaGuiTest.*` | ✓ v16 (F1, F2) |
| 11 ¿Envíos realizados < 5? | 8–10, 10.1 | `ServicioAutenticacionEnDosPasos.enviar` → `Usuario.buscarTokenVigente`, `TokenSeguridad.superaMaximoEnvios(MAX_ENVIOS_CODIGO)` | `cuAcc006_fe2_alcanzarElLimiteDeEnviosNoEnviaMas`, `cuAcc006_fe2_elSextoEnvioEsElLimite` | ✓ v16 (F5) |
| 3 Generar Código de Verificación | 11–13 | `GeneradorCodigo.generar`, `Usuario.emitirToken` (hash del código), `TokenSeguridad.registrarEnvio` | `cuAcc006_fp_codigoCorrectoVerificaElCorreo`, `TokenSeguridadTest.*` | ✓ v16 (F4, F5) |
| 4 Enviar Código a Correo Electrónico | 14–17 | `INotificador.enviarCodigoVerificacion` (`BandejaCorreoSimulada`), `PuertoBandejaCorreo.ultimoPara` | `cuAcc006_fp_…`, `cuAcc006_fp_elCodigoDeLaBandejaVerificaElCorreo` | ✓ v16 (F1, F6) |
| 27→22 evento «Error de red al enviar el correo» | 18 | `ErrorRed` → `ResultadoVerificacionCorreo(ERROR_RED)` → `ExcepcionRed` → `Mensajes.errorRed`, `dispose` | `cuAcc006_fe4_errorDeRedAlEnviarElCorreo`, `cuAcc006_fe4_errorDeRedSimulado` | ✓ |
| 5 Mostrar formulario / 6–9 Ingresar código y seleccionar opción | 19–20, 30, 31 | `VerificacionCorreoDialog` (sin cambios) | `VerificacionCorreoDesdeLaGuiTest.*` | ✓ |
| 9 = Verificar → 10 Validar código ingresado | 21–24 | `VerificacionCorreoControlador.validar` → `ServicioAutenticacionEnDosPasos.verificar` → `Usuario.buscarTokenVigente` | `cuAcc006_fe1_codigoVencidoEsInvalido` | ✓ v16 (F2) |
| 13 ¿Código válido? = Sí → 16 Registrar correo como verificado → 24/26 `correoVerificado` | 26–27, 32 | `TokenSeguridad.coincide`, `marcarUsado`, `Usuario.activar`; `VerificacionEnCurso.correoVerificado` | `cuAcc006_fp_codigoCorrectoVerificaElCorreo`, `TokenSeguridadTest.activarDejaLaCuentaActiva` | ✓ |
| 13 = No → 17 Mostrar mensaje de código inválido → 20 Aceptar → 6 | 28–29 | `TokenSeguridad.registrarIntentoFallido`, `intentosRestantes` | `cuAcc006_fe1_codigoInvalidoPermiteReintentar`, `cuAcc006_fe1_codigoIncorrectoDescuentaUnIntento` | ✓ |
| — (DS: 3 intentos, decisión P2) | 25, 29 | `TokenSeguridad.superaMaximoIntentos(MAX_INTENTOS_CODIGO)` → `INTENTOS_AGOTADOS` → `ExcepcionNegocio` | `cuAcc006_fe5_tresIntentosFallidosAgotanLaVerificacion`, `cuAcc006_fe5_conLosIntentosAgotadosLaPantallaRecibeElMensaje` | ✓ v16 (F3) |
| 9 = Reenviar código → 11 = Sí → 2 | 30 (= 6–17) | `Usuario.emitirToken` → `TokenSeguridad.renovarCodigo` (conserva contadores) | `cuAcc006_fa1_reenviarGeneraUnCodigoNuevoYAnulaElAnterior`, `TokenSeguridadTest.reemitirConElTokenVigente…` | ✓ v16 (F4) |
| 11 = No → 14 Mostrar mensaje de límite → 21 Aceptar → 15 | 10.1 | `LIMITE_ENVIOS` → `ExcepcionNegocio` → `Mensajes.advertencia`, `dispose()` en `VerificacionCorreoDialog.enviar` | `cuAcc006_fe2_…` (el cierre del diálogo es Swing modal: sin test automático, revisado en código) | ✓ v16 (F7) |
| 9 = Cancelar → 12 → 15 Cerrar ventana (correo no verificado) | 31–32 | `dispose()` en la GUI (sin llamar a la Capa de Servicios); `VerificacionEnCurso.correoVerificado() == false` | `cuAcc006_fe3_sinValidarUnCodigoElCorreoQuedaSinVerificar` (el botón Cancelar es Swing: sin test automático) | ✓ |
| — (parámetros de la empresa no disponibles) | 7 (break) | `ErrorAccesoDatos \| CatalogoIncompleto` → `ERROR_DATOS` → el diálogo se cierra sin verificar | `cuAcc006_sinConexionALosParametrosNoSeEnviaNada`, `cuAcc006_sinBaseDeDatosAlVerificarLaPantallaRecibeElMensajeDeDatos` | ✓ v16 (F8), registrado en discrepancias.md |

## Diferencias DS-ACC-006 v15 ↔ código

F1–F8 (detalle en la especificación v16). La decisión para todas es **(b): DS en la v16**. F2 y F3 salen de las decisiones P1 = A y P2 = a del usuario.
