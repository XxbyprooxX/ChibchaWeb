# DS-ACC-002 Iniciar Sesión — especificación para la v16 (desde el código)

Fuente: código de la rama `claude/project-thread-6qkizx`. Representa el código literalmente (ADR-006). Como en la
v15, todo el diagrama va dentro del `opt [el usuario pulsa «Iniciar sesión» en InicioAccesoPanel]` (punto de
extensión «Iniciar sesión» de ACC-001, «extend»). La parte de la GUI (mensajes 1–6 y 26–31) no cambió respecto a la v15.

## Líneas de vida

| # | Línea de vida | Clase / interfaz | Estereotipo | Capa (ADR-005) | Existe antes del evento |
|---|---|---|---|---|---|
| 1 | Usuario | actor `Usuario` | actor | — | sí |
| 2 | inicioAccesoPanel | `InicioAccesoPanel` | «boundary» | GUI | sí |
| 3 | panelAcceso | `PanelAcceso` | «boundary» | GUI | sí |
| 4 | iniciarSesionPanel | `IniciarSesionPanel` | «boundary» | GUI | sí |
| 5 | Mensajes | `Mensajes` | «utility» | GUI | estática |
| 6 | servicio | `PuertoIniciarSesion` (implementado por `IniciarSesionControlador`) | «interface» / «boundary» | GUI | sí |
| 7 | iniciarSesion | `IniciarSesion` | «control» | Capa de Servicios | sí |
| 8 | usuarios | `IRepositorioUsuarios` | «interface» Repository | Dominio | sí |
| 9 | cuenta | `Usuario` | «entity» | Dominio | la devuelve m. 9 |
| 10 | parametros | `IRepositorioParametros` | «interface» Repository | Dominio | sí |
| 11 | reloj | `Reloj` (`hoy()`, `ahora()`) | «interface» (puerto) | Capa de Servicios | sí |
| 12 | sesion | `Sesion` | «entity» | Dominio | nace en «create» (m. 19) |
| 13 | rol | `Rol` | «entity» (Composite: Client) | Dominio | lo trae la cuenta |
| 14 | personas | `IRepositorioPersonas` | «interface» Repository | Dominio | sí |
| 15 | sesionGui | `PuertoSesionGui` (implementado por `SesionSimulada`) | «interface» | GUI | sí |
| 16 | ventana | `VentanaPrincipal` | «boundary» | GUI | sí |
| 17 | panelAplicacion | `PanelAplicacion` | «boundary» | GUI | nace en «create» (m. 28) |

## Mensajes

| # | Desde → hacia | Mensaje (parámetros) : retorno | Fragmento |
|---|---|---|---|
| 1 | Usuario → inicioAccesoPanel | clic en «Iniciar sesión» | — |
| 2 | inicioAccesoPanel → panelAcceso | `mostrar(PanelAcceso.LOGIN)` | — |
| 3 | panelAcceso → iniciarSesionPanel | `alMostrar()` | — |
| 4 | Usuario → iniciarSesionPanel | clic en «Ingresar» | — |
| 5 | iniciarSesionPanel → iniciarSesionPanel | `ingresar()` | — |
| 6 | iniciarSesionPanel → Mensajes | `error(this, "Datos incompletos", "Ingrese el usuario y la contraseña.")` | `break [faltaUsuario \|\| faltaClave]` |
| 7 | iniciarSesionPanel → servicio | `iniciarSesion(usuario.valor(), clave.getPassword()) : Usuario` | — |
| 8 | servicio → iniciarSesion | `ejecutar(nombreUsuario, new String(clave)) : ResultadoInicioSesion` | `break [ErrorAccesoDatos]` cubre 9–24 (ver m. 25) |
| 9 | iniciarSesion → usuarios | `buscarPorNombreUsuario(nombreUsuario.trim()) : Optional<Usuario>` | — |
| 10 | iniciarSesion → iniciarSesion | `ResultadoInicioSesion.rechazo(CREDENCIALES_INVALIDAS, "Usuario o contraseña incorrectos.")` | `break [cuenta no encontrada]` **FE-1** |
| 11 | iniciarSesion → cuenta | `estadoCuenta() : EstadoCuenta` | — |
| 12 | iniciarSesion → iniciarSesion | `rechazoPorEstado(estado)`: `rechazo(CUENTA_BLOQUEADA \| CUENTA_INACTIVA \| CUENTA_NO_VERIFICADA, mensaje)` | `break [estado != ACTIVA]` **FE-1** (`alt` BLOQUEADA / INACTIVA / PENDIENTE_VERIFICACION) |
| 13 | iniciarSesion → cuenta | `verificarCredencial(credencial) : boolean` (SHA-256(sal + credencial), RNF-07) | — |
| 14 | iniciarSesion → parametros | `buscarPorCodigo(ParametroSistema.MAX_INTENTOS_SESION) : Optional<ParametroSistema>` → `comoEntero()` vía `LectorParametros.entero` (sin parámetro: `throw CatalogoIncompleto`) | `break [!verificarCredencial]` **FE-1** cubre 14–17 |
| 15 | iniciarSesion → cuenta | `registrarIntentoFallido()`; `superaMaximoIntentos(maximo) : boolean` | — |
| 16 | iniciarSesion → cuenta | `bloquear()` | `opt [llegoAlMaximo]` |
| 17 | iniciarSesion → usuarios | `guardar(cuenta)`; retorno `rechazo(CUENTA_BLOQUEADA, "Se superó el número máximo de intentos…")` o `rechazo(CREDENCIALES_INVALIDAS, "… Intentos restantes: " + cuenta.intentosRestantes(maximo))` | `alt [llegoAlMaximo] / [else]` |
| 18 | iniciarSesion → reloj | `ahora() : LocalDateTime` | **FP** |
| 19 | iniciarSesion → sesion | «create» `Sesion(cuenta, ahora)` | — |
| 20 | iniciarSesion → sesion | `usuario() : Usuario` → `rol() : Optional<Rol>`; sin rol: `throw CatalogoIncompleto("La cuenta no tiene rol asignado.")` | `break [rol vacío]` (sale por FE-2, m. 25) |
| 21 | iniciarSesion → personas | `buscarPorCuenta(cuenta) : Optional<Persona>` → `nombreCompleto()` | — |
| 22 | iniciarSesion → rol | `obtenerModulosHabilitados() : List<ModuloSistema>` (Composite: recorre `AsignacionPermiso` → `Permiso.obtenerModulos()` de cada `PermisoSimple`/`GrupoPermisos`) | `loop [cada asignación del rol]` |
| 23 | iniciarSesion → iniciarSesion | «create» `DatosSesion(nombreUsuario, nombrePersona, codigoRol, nombreRol, modulos)` | — |
| 23.1 | iniciarSesion → cuenta, usuarios | `registrarAcceso(ahora)`; `guardar(cuenta)` (al final: si 19–23 fallan no se reinician los intentos) | — |
| 24 | iniciarSesion → servicio | `ResultadoInicioSesion(SESION_INICIADA, "", datos)` | — |
| 25 | (región) iniciarSesion → servicio | `catch (ErrorAccesoDatos \| CatalogoIncompleto e)` → `rechazo(ERROR_CONEXION_BD, e.getMessage())` | **FE-2** (también parámetro o rol ausente en la base) |
| 26 | servicio → sesionGui | `abrir(nombreUsuario, codigos de los módulos) : Usuario` (abre la sesión de la GUI con los módulos del Rol) | `alt [r.exitoso()]` |
| 27 | servicio → iniciarSesionPanel | `throw ExcepcionBaseDatos(r.mensaje())` / `throw ExcepcionNegocio(r.mensaje())` → `Mensajes.errorBaseDatos(...)` / `Mensajes.error(this, "Credenciales inválidas", mensaje)` | `alt [ERROR_CONEXION_BD] / [else]` |
| 28 | iniciarSesionPanel → panelAcceso → ventana | `getVentana()`, `alIniciarSesion()`; ventana → panelAplicacion: «create» `PanelAplicacion(this)` | `opt [sesión abierta]` |
| 29 | panelAplicacion → panelAplicacion | `registrarVistas()`; `permite(m)` → `Sesion.permite(m)` | `loop [para cada módulo m = CLIENTES … MIGRACION]` |
| 30 | panelAplicacion → nav | `registrar(ruta, vista)` | `opt [permitido]` |
| 31 | ventana → ventana | `setTitle("ChibchaWeb · " + persona + " (" + rol + ")")` | — |

## Cambios respecto a DS-ACC-002 v15 (E1–E9, decisión (b))

Salen `ServicioAutenticacion`, `AlmacenDatos`, `Seguridad` y los `«create» ExcepcionNegocio/ExcepcionBaseDatos` del
servicio; entran `IniciarSesionControlador` (como `servicio : PuertoIniciarSesion`), `IniciarSesion`, los Repository,
`Usuario` con sus operaciones de dominio, `Sesion`, `Rol` (Composite) y `PuertoSesionGui`. El `loop` de módulos usa
`Sesion.permite(m)` en lugar de `m.permite(rol)`.
