# Trazabilidad CU-ACC-003 Recuperar Contraseña

- **Estado:** implementado.
- **Cadena:** CU → DA → DS → código → test (ADR-006). Desde el 2026-12-03 ACC-003 tiene DS (decisión del usuario: es
  uno de los 5 DS de la entrega, porque DS-ACC-005 y DS-ACC-006 son «include» y no cuentan). Antes no tenía DS.
- **Operaciones del modelo v15:** `ServicioAutenticacion.solicitarRecuperacion(correoOUsuario)` y
  `ServicioAutenticacion.restablecerCredencial(nombreUsuario, codigo, nueva, confirmacion)`, implementadas como los
  interactores `ServicioRecuperarContrasena` y `ServicioRecuperarContrasena` (un interactor por operación).
- **Decisiones del usuario (2026-11-30):** R1 = a, R2 = a ([plan](../planes/plan-cu-acc-003.md)).

## Matriz

| Paso de DA-ACC-003 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Recuperar Contraseña» / 3 Mostrar formulario (Enviar y Cancelar) | — (pantalla) | `PanelAcceso` → `RecuperarContrasenaPanel.alMostrar` | (GUI presentada, sin cambios) | ✓ |
| 4 Ingresar correo o usuario y seleccionar «Enviar» | parámetro `correoOUsuario` | `RecuperarContrasenaPanel.enviar` → `PuertoRecuperarContrasena.solicitarRecuperacion` → `RecuperarContrasenaControlador.solicitarRecuperacion` → `ServicioRecuperarContrasena.solicitarRecuperacion` | `RecuperarContrasenaDesdeLaGuiTest.cuAcc003_fp_*` | ✓ |
| 5 Buscar cuenta asociada | `IRepositorioUsuarios.buscarPorNombreUsuario`, `buscarPorCorreo`; `IRepositorioPersonas.buscarPorCuenta` | `ServicioRecuperarContrasena.enviarEnlace` → `RepositorioUsuariosJpa.buscarPorNombreUsuario/buscarPorCorreo` (transición: `UsuariosEnTransicion`) | `cuAcc003_fp_tambienSeBuscaPorCorreo` | ✓ |
| 6 ¿Cuenta encontrada? [No] → 7 Mensaje de cuenta no encontrada | `Usuario.estaHabilitado()` | `ServicioRecuperarContrasena.puedeRecuperar` → `ResultadoRecuperacion(CUENTA_NO_ENCONTRADA)` → `ExcepcionNegocio` | `cuAcc003_fe1_cuentaNoEncontrada`, `cuAcc003_fe1_unaCuentaInactivaNoRecibeEnlace`, `RecuperarContrasenaDesdeLaGuiTest.cuAcc003_fe1_cuentaNoEncontrada` | ✓ (H2) |
| 6 [Sí] → 8 Generar enlace de recuperación | `ParametroSistema.VIGENCIA_TOKEN_MINUTOS`, `Usuario.emitirToken(RECUPERACION_CREDENCIAL, hash, vigencia)`, `TokenSeguridad` | `ServicioRecuperarContrasena.enviarEnlace` → `GeneradorCodigo.generar` (`GeneradorEnlaceAleatorio`, 32 bytes aleatorios) → `TokenSeguridad.hashDe` → `Usuario.emitirToken` → `IRepositorioUsuarios.guardar` (tabla `token_seguridad`) | `cuAcc003_fp_elEnlaceLlegaAlCorreoYLaNuevaClaveQuedaGuardada`, `RecuperarContrasenaDesdeLaGuiTest.cuAcc003_fe4_alPedirOtroEnlaceElAnteriorDejaDeValer` | ✓ |
| 10 Enviar enlace al correo registrado | `INotificador.enviarEnlaceRecuperacion(correo, enlace)` | `BandejaCorreoSimulada.enviarEnlaceRecuperacion` | `cuAcc003_fp_elEnlaceLlegaAlCorreoYLaNuevaClaveQuedaGuardada` | ✓ (H3) |
| Evento 27 «Error de red al enviar el correo» → 22 | `ErrorRed` | `ServicioRecuperarContrasena.solicitarRecuperacion` (catch) → `ResultadoRecuperacion(ERROR_RED)` → `ExcepcionRed` | `cuAcc003_fe2_errorDeRedAlEnviarElEnlace` | ✓ |
| Eventos 25/26 «Error al conectar a la base de datos» → 21 | `ErrorAccesoDatos` | `ServicioRecuperarContrasena.solicitarRecuperacion` y `ServicioRecuperarContrasena.restablecerCredencial` (catch) → `ResultadoRecuperacion(ERROR_CONEXION_BD)` → `ExcepcionBaseDatos` | `cuAcc003_fe3_errorDeBaseDeDatos` | ✓ |
| 12 Abrir el enlace recibido / 14 Formulario de nueva contraseña | `TokenSeguridad.estaVigente`, `coincide` | Simulado con el enlace de la bandeja que muestra `RecuperarContrasenaPanel`; `ServicioRecuperarContrasena.actualizar` → `Usuario.buscarTokenVigente` → `TokenSeguridad.coincide` | `cuAcc003_fe4_unEnlaceUsadoVencidoOAjenoNoSirve` | ✓ (H4) |
| 16 Ingresar / 17 Confirmar nueva contraseña / 18 «Guardar» | `restablecerCredencial`: `nueva = confirmacion`; `Usuario.esCredencialSegura` | `RecuperarContrasenaPanel.guardar` → `RecuperarContrasenaControlador.cambiarContrasena` → `ServicioRecuperarContrasena.restablecerCredencial` | `cuAcc003_fe5_laConfirmacionDebeCoincidir`, `cuAcc003_fe5_laNuevaClaveDebeSerSegura`, `RecuperarContrasenaDesdeLaGuiTest.cuAcc003_fe5_*` | Δ H1 (R1 = a) |
| 19 Actualizar contraseña en el almacén Usuario | `Usuario.cambiarCredencial`, `TokenSeguridad.marcarUsado`, `Usuario.reiniciarIntentos`, `Usuario.activar`, `IRepositorioUsuarios.guardar` | `ServicioRecuperarContrasena.actualizar` → `GeneradorSal.generar` → `RepositorioUsuariosJpa.guardar` | `cuAcc003_fp_*`, `cuAcc003_fa1_unaCuentaBloqueadaQuedaActivaConLaNuevaClave`, `RecuperarContrasenaDesdeLaGuiTest.cuAcc003_fa1_unaCuentaBloqueadaPorAcc002VuelveAEntrar` | Δ H1 (R1 = a) |
| 20 Mensaje de cambio exitoso | — | `ResultadoRecuperacion(CLAVE_ACTUALIZADA)` → `RecuperarContrasenaPanel.guardar` | `RecuperarContrasenaDesdeLaGuiTest.cuAcc003_fp_conElEnlaceDelCorreoLaNuevaClaveSirveParaIniciarSesion` | ✓ |
| «datastore» Usuario (31, 32) | `IRepositorioUsuarios`, composición `Usuario` → `TokenSeguridad` | `RepositorioUsuariosJpa`, `UsuarioJpa.tokens`, `TokenSeguridadJpa`, `MapeadorJpa.usuario` | `RecuperarContrasenaDesdeLaGuiTest.*` | ✓ |

## DS-ACC-003 (un solo diagrama en el .qea v16, generado con `scripts/ds_acc_003.py`)

| Paso de DA-ACC-003 | Mensajes de DS-ACC-003 | Código (clase.método) | Test |
|---|---|---|---|
| 2-3 Seleccionar «Recuperar» / formulario | clic en «¿Olvidó su contraseña? Recuperarla» → `mostrar(RECUPERAR)` → `alMostrar` → `irPaso(PASO_SOLICITAR, 0)` | `InicioAccesoPanel` (botón), `PanelAcceso.mostrar`, `RecuperarContrasenaPanel.alMostrar` | (GUI presentada) |
| 4 Ingresar correo o usuario y «Enviar» | `enviar` → `break [cuenta.valor().isEmpty()]` → Boundary `try` → `solicitarRecuperacion` → `ejecutar` | `RecuperarContrasenaPanel.enviar`, `RecuperarContrasenaControlador.solicitarRecuperacion`, `ServicioRecuperarContrasena.solicitarRecuperacion` | `RecuperarContrasenaDesdeLaGuiTest.cuAcc003_fp_*` |
| 5-7 Buscar cuenta / ¿Cuenta encontrada? | `buscarPorNombreUsuario`, `opt` `buscarPorCorreo`, `puedeRecuperar`, `buscarPorCuenta`, `break [correo.isEmpty()] FE-1` | `ServicioRecuperarContrasena.enviarEnlace`, `puedeRecuperar` | `cuAcc003_fe1_*` |
| 8 Generar enlace | `ahora`, `LectorParametros.entero(VIGENCIA_TOKEN_MINUTOS)`, `generar`, `hashDe`, `emitirToken` (`alt` renovarCodigo / «create» TokenSeguridad), `guardar` | `GeneradorEnlaceAleatorio.generar`, `TokenSeguridad.hashDe`, `Usuario.emitirToken`, `UsuariosEnTransicion.guardar` | `cuAcc003_fp_elEnlaceLlegaAlCorreoYLaNuevaClaveQuedaGuardada` |
| 10 Enviar enlace / evento 27 | `enviarEnlaceRecuperacion` (`break` ErrorRed), catch `ErrorRed` FE-2 y `ErrorAccesoDatos \| CatalogoIncompleto` FE-3; `lanzarSiFalla`; `bandeja.ultimoPara` | `BandejaCorreoSimulada.enviarEnlaceRecuperacion`, `RecuperarContrasenaControlador.lanzarSiFalla` | `cuAcc003_fe2_*`, `cuAcc003_fe3_*` |
| 12-14 Abrir el enlace | clic en «Abrir enlace de recuperación» → `setText("")` ×2 → `irPaso(PASO_NUEVA, 2)` | lambda del botón de `RecuperarContrasenaPanel.pasoEnlace` | (GUI presentada) |
| 16-19 Nueva contraseña, «Guardar», actualizar | `guardar` → Boundary `try` → `cambiarContrasena` → `ejecutar` → `break` FE-5 ×2 → Boundary `try` `actualizar` → `buscarTokenVigente`, `coincide`, `break [enlace.isEmpty()] FE-4`, `cambiarCredencial`, `marcarUsado`, `reiniciarIntentos`, `opt [BLOQUEADA] FA-1 activar`, `guardar` | `RecuperarContrasenaPanel.guardar`, `RecuperarContrasenaControlador.cambiarContrasena`, `ServicioRecuperarContrasena.restablecerCredencial/actualizar` | `cuAcc003_fe4_*`, `cuAcc003_fe5_*`, `cuAcc003_fa1_*` |
| 20 Mensaje de cambio exitoso | `Mensajes.exito` → `mostrar(PanelAcceso.INICIO)`; catch `ExcepcionNegocio` (FE-4/FE-5) y `ExcepcionBaseDatos` (FE-3) | `RecuperarContrasenaPanel.guardar` | `RecuperarContrasenaDesdeLaGuiTest.cuAcc003_fp_*` |

Los widgets de `RecuperarContrasenaPanel`, `ServicioRecuperarContrasena`, `ServicioRecuperarContrasena`, `GeneradorEnlaceAleatorio`
y su `GeneradorSalAleatoria` se ejemplifican en DS-ACC-001 («Iniciar aplicación»).

## Diferencias DA / modelo ↔ código

| ID | Diferencia | Salida |
|---|---|---|
| H1 | El DA va directo de «Guardar» a «Actualizar contraseña». El código, como la GUI presentada, exige que la confirmación coincida (también lo pide `restablecerCredencial` del modelo) y que la clave sea segura (`Usuario.esCredencialSegura`), y al guardar reinicia los intentos y activa la cuenta si ACC-002 la había bloqueado. | Decisión del usuario R1 = a. v16: añadir al DA las decisiones «¿Confirmación coincide?» y «¿Contraseña segura?» y la acción «Desbloquear cuenta». |
| H2 | `estaHabilitado()`: una cuenta INACTIVA o PENDIENTE_VERIFICACION recibe el mensaje de «cuenta no encontrada» (no se revela su estado). Una BLOQUEADA sí recibe el enlace. | Decisión del plan (sección 3). Confirmar con el equipo. |
| H3 | `INotificador` del modelo no tiene operación para el enlace de recuperación. | v16: `INotificador.enviarEnlaceRecuperacion(correo, enlace)`. |
| H4 | «Abrir el enlace recibido» es una acción del actor fuera de la aplicación; en la demo la bandeja simulada muestra el enlace en la misma pantalla. | Sin cambio al DA. |

## Transición con las pantallas simuladas (revisión de código, 2026-11-30)

- Las cuentas que solo están en la GUI (creadas o cambiadas por pantallas simuladas) guardan su enlace en memoria
  (`RepositoriosAlmacenGui`) y también pueden recuperar la clave. La sal nueva solo vale mientras la GUI conserve ese
  hash. Pruebas: `TransicionGuiPostgreSQLTest.cuAcc003_*`.
- El correo del enlace sale de la copia de la GUI, que tiene los cambios de CLI-002 simulado (`PersonasConEspejoGui`).
- Las cuentas de PostgreSQL reflejan en la GUI los intentos, el estado y el último acceso, sin su hash con sal.

## Pendientes conocidos (no bloquean)

- Si falla el envío del correo (FE-2) al pedir un segundo enlace, el enlace anterior ya quedó reemplazado. Se mantiene
  el orden del modelo (`emitirToken` → `guardar` → `enviarEnlaceRecuperacion`); el usuario puede pedir otro enlace.
- `RepositorioUsuariosJpa.guardar` reescribe las filas de `token_seguridad` en cada guardado de la cuenta.
