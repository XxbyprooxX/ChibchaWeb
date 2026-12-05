# Trazabilidad CU-ACC-002 Iniciar Sesión

Estado: **implementado**. Las diferencias E1–E9 con DS-ACC-002 v15 se resolvieron con (b): el código coincide con la
especificación v16 [`docs/modelo-v16/DS-ACC-002-Iniciar-Sesion.md`](../modelo-v16/DS-ACC-002-Iniciar-Sesion.md),
Dibujado en el .qea v16 el 2026-12-02 desde el código ([`DS-ACC-002`](../modelo-v16/modelo/secuencia/DS-ACC-002-iniciar-sesion.md); desde el 2026-12-03 un solo diagrama en UML 2.x, con try/catch en marcos y `ref` con gates), pendiente de la revisión del usuario en EA.
Convenciones como en `CU-ACC-005.md`.

## Matriz

| Paso de DA-ACC-002 | Mensaje(s) de DS-ACC-002 | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar "Iniciar Sesión" / 3 Mostrar pantalla de inicio de sesión | 1–3 `clic en «Iniciar sesión»`, `panelAcceso.mostrar(LOGIN)`, `iniciarSesionPanel.alMostrar` (dentro del `opt` de ACC-001) | `InicioAccesoPanel` → `PanelAcceso.mostrar` → `IniciarSesionPanel.alMostrar` (sin cambios) | capturas 01/02 | ✓ |
| 5 Ingresar credenciales / 6 Confirmar envío / 7 Capturar credenciales | 4–6 `clic en «Ingresar»`, `ingresar`, `Mensajes.error("Datos incompletos")` (`break` campos vacíos) | `IniciarSesionPanel.ingresar` (sin cambios) | capturas 02 | ✓ |
| — | 7 `iniciarSesionPanel → servicio: iniciarSesion(nombreUsuario, clave: char[])` | `PuertoIniciarSesion.iniciarSesion` → `IniciarSesionControlador.iniciarSesion` → `ServicioIniciarSesion.iniciarSesion(String, String)` | `IniciarSesionDesdeLaGuiTest.*` | ✓ v16 (E1) |
| Evento "Error al conectar a la base de datos" → 15–17 | 8–14 `almacen.verificarConexion`, `«create» ExcepcionBaseDatos`, `Mensajes.errorBaseDatos` | Repository lanza `ErrorAccesoDatos` → `ServicioIniciarSesion.iniciarSesion` → `ResultadoInicioSesion(ERROR_CONEXION_BD)` → `IniciarSesionControlador` lanza `ExcepcionBaseDatos` | `cuAcc002_fe2_errorConexionBaseDatos`, `cuAcc002_fe2_errorDeBaseDeDatosSimulado`, `cuAcc002_fe2_faltaElParametroDeIntentosNoDejaLaPantallaSinRespuesta`, `cuAcc002_fe2_siFallaLaCargaDelPerfilNoSeRegistraElAcceso`, `PermisosYCuentaTest.unParametroNoNumericoEsUnCatalogoIncompleto` | ✓ v16 (E5) |
| 8 Validar credenciales (almacén Usuario) | 15–16 `almacen.buscarUsuario(nombreUsuario)` | `IRepositorioUsuarios.buscarPorNombreUsuario` | `cuAcc002_fe1_usuarioInexistente` | ✓ v16 (E1) |
| — (DS: estado de la cuenta) | 22–33 `u.getEstadoCuenta`, `break` BLOQUEADA / INACTIVA | `Usuario.estadoCuenta` → `IniciarSesion.rechazoPorEstado` (+ PENDIENTE_VERIFICACION) | `cuAcc002_fe1_cuentaBloqueadaNoSumaIntentos`, `cuAcc002_fe1_cuentaInactiva`, `cuAcc002_fe1_cuentaPendienteDeVerificarElCorreo` | ✓ v16 (E6) |
| 9 ¿Credenciales válidas? | 34–37 `u.getHashCredencial`, `Seguridad.hash(new String(clave))` | `Usuario.verificarCredencial` (SHA-256(sal + credencial), RNF-07) | `PermisosYCuentaTest.laCredencialSeVerificaConLaSalDeLaCuenta` | ✓ v16 (E2) |
| 9 = No → 10 Mostrar mensaje de error / 12 Aceptar (FE-1) | 38–49 `getIntentosFallidos`, `setIntentosFallidos(n + 1)`, `alt [intentos >= MAX_INTENTOS]` → `setEstadoCuenta(BLOQUEADA)` | `Usuario.registrarIntentoFallido`, `superaMaximoIntentos`, `bloquear`, `IRepositorioUsuarios.guardar`; máximo desde `ParametroSistema` | `cuAcc002_fe1_credencialInvalidaSumaUnIntento`, `cuAcc002_fe1_alLlegarAlMaximoDeIntentosSeBloqueaLaCuenta` | ✓ v16 (E3, E4) |
| 9 = Sí → 11 Cargar perfil y rol del usuario autenticado | 50–53 `setIntentosFallidos(0)`, `setFechaUltimoAcceso(now)`, `Sesion.iniciar(u)` | `Reloj.ahora`, `new Sesion`, `Usuario.rol`, `IRepositorioPersonas.buscarPorCuenta`, `Rol.obtenerModulosHabilitados` y, al final, `Usuario.registrarAcceso` + `IRepositorioUsuarios.guardar` (DS v16 m. 18–23.1); en la GUI `PuertoSesionGui.abrir` → `Sesion.iniciar(u, modulos)` | `cuAcc002_fp_credencialesValidasCarganPerfilRolYModulos` | ✓ v16 (E3, E4, E9) |
| 13 Mostrar ventana principal con los módulos habilitados según el rol | 54–… `alIniciarSesion`, `«create» PanelAplicacion`, `Navegador`, `registrarVistas`, `loop` con `m.permite(rol)` | `Rol.obtenerModulosHabilitados` (Composite) → `DatosSesion.modulos` → `Sesion.permite(m)` en `PanelAplicacion`, `BarraLateral`, `PanelInicio` | `cuAcc002_fp_cadaRolVeLosMismosModulosQueAntes`, `PermisosYCuentaTest.*`, `RepositoriosJpaTest.cuAcc002_losPermisosYModulosInactivosNoHabilitanNada` | ✓ v16 (E7) |

## Diferencias DS-ACC-002 ↔ código / plan

| ID | Diferencia | Propuesta | Decisión (2026-11-30) |
|---|---|---|---|
| E1 | Líneas de vida: el DS va `IniciarSesionPanel → ServicioAutenticacion → AlmacenDatos / Usuario / Seguridad / Sesion`; el código va `IniciarSesionPanel → IniciarSesionControlador → IniciarSesion (Capa de Servicios) → Usuario, Rol (dominio) → IRepositorioUsuarios/IRepositorioPersonas/IRepositorioParametros → JPA`. | **(b)** ADR-005. | **(b)** DS en la v16 |
| E2 | El DS compara `u.getHashCredencial()` con `Seguridad.hash(clave)` dentro del servicio; el código delega en `Usuario.verificarCredencial` con sal (operación y RNF-07 del modelo). | **(b)** | **(b)** DS en la v16 |
| E3 | El DS usa setters (`setIntentosFallidos`, `setEstadoCuenta`, `setFechaUltimoAcceso`); el código usa las operaciones del modelo (`registrarIntentoFallido`, `superaMaximoIntentos`, `bloquear`, `registrarAcceso`). | **(b)** | **(b)** DS en la v16 |
| E4 | El código guarda la cuenta con `IRepositorioUsuarios.guardar` (la GUI mutaba objetos en memoria); el DS no tiene ese mensaje. | **(b)** | **(b)** DS en la v16 |
| E5 | El DS verifica la conexión con `almacen.verificarConexion()` al inicio; el código la detecta al primer acceso de un Repository. | **(b)** | **(b)** DS en la v16 |
| E6 | El código añade la rama "cuenta pendiente de verificar el correo" (decisión 2 del plan, `Usuario.estaHabilitado` del modelo); el DS no la tiene. | **(b)** | **(b)** DS en la v16 |
| E7 | El DS decide los módulos con `m.permite(Sesion.rol())` en un `loop` sobre `Modulo`; el código obtiene los módulos del Composite `Rol → Permiso → ModuloSistema` y la GUI pregunta `Sesion.permite(m)`. | **(b)** (RF-31 y Composite del modelo; decisión 1 del plan). | **(b)** DS en la v16 |
| E8 | El máximo de intentos es la constante `MAX_INTENTOS (5)` en el DS; en el código es el parámetro `MAX_INTENTOS_SESION` de `ParametroSistema`. | **(b)** (ParametroSistema del modelo). | **(b)** DS en la v16 |
| E9 | El DS llama `Sesion.iniciar(u)` desde el servicio; el código abre la sesión de la GUI desde el controlador (`PuertoSesionGui.abrir`), porque la Capa de Servicios no conoce la GUI. | **(b)** | **(b)** DS en la v16 |
