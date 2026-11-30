# DS-ACC-004 Crear Perfil — especificación para la v16 (desde el código)

- **Fuente:** el código de la rama `claude/project-thread-6qkizx` (ADR-006): cada línea de vida es una clase o una interfaz real y cada mensaje, una llamada real, en el mismo orden.
- **Reemplaza** la sección de ACC-004 de `DS-ACC-004-y-ACC-006-cambios.md`.
- **Decisiones del usuario (2026-11-30):**
  - Q1 = a: los CU migrados usan PostgreSQL.
  - Q2 = a: el registro se cierra tras 3 rechazos de datos.
  - P1 = A de ACC-006: el correo se verifica antes de guardar.
- **Sin cambios respecto a la v15:** la parte de la GUI (`CrearPerfilPanel`, `FormularioPerfil`, `DatosPerfil`, `Mensajes`, `PanelAcceso`), es decir, los mensajes 1–6 y 7–20, salvo lo que se marca.
- Las implementaciones de los Repository (`RepositorioPersonasJpa` + `PersonasConEspejoGui`, `RepositorioRolesJpa`, `RepositorioParametrosJpa`) no se dibujan: el DS llega hasta la interfaz del dominio, igual que DS-ACC-005.

## Líneas de vida

| # | Línea de vida | Clase / interfaz | Estereotipo | Capa (ADR-005) | Existe antes del evento |
|---|---|---|---|---|---|
| 1 | Usuario | actor `Usuario` | actor | — | sí |
| 2 | crearPerfilPanel | `CrearPerfilPanel` | «boundary» | GUI | sí |
| 3 | formulario | `FormularioPerfil` | «boundary» | GUI | sí |
| 4 | servicio | `PuertoCrearPerfil` (implementado por `CrearPerfilControlador`, uno por formulario) | «interface» / «boundary» | GUI | sí |
| 5 | ValidacionMapper | `ValidacionMapper` | «utility» | GUI | estática |
| 6 | validarRegistro | `ValidarRegistroCliente` | «control» | Capa de Servicios | sí |
| 7 | registro | `RegistroEnCurso` | «control» (estado del formulario) | Capa de Servicios | nace con `nuevoRegistro()` (m. 0) |
| 8 | validarDatos | `ValidarDatos` | «control» | Capa de Servicios | sí (ref DS-ACC-005) |
| 9 | VerificacionCorreoDialog | `VerificacionCorreoDialog` | «utility» | GUI | estática (ref DS-ACC-006) |
| 10 | verificaciones | `VerificacionesRecientes` | «boundary» (apoyo del controlador) | GUI | sí |
| 11 | crearPerfil | `CrearPerfilCliente` | «control» | Capa de Servicios | sí |
| 12 | verificacion | `VerificacionEnCurso` | «control» | Capa de Servicios | sí (la creó ACC-006) |
| 13 | ensamblador | `EnsambladorPersona` | «control» | Capa de Servicios | sí |
| 14 | cliente | `Cliente` | «entity» | Dominio | nace en m. 33 |
| 15 | cuenta | `Usuario` | «entity» | Dominio | parte de `cliente` |
| 16 | parametros | `IRepositorioParametros` | «interface» Repository | Dominio | sí |
| 17 | roles | `IRepositorioRoles` | «interface» Repository | Dominio | sí |
| 18 | generadorSal | `GeneradorSal` | «interface» (puerto) | Capa de Servicios | sí |
| 19 | personas | `IRepositorioPersonas` | «interface» Repository | Dominio | sí |
| 20 | Mensajes / panelAcceso | `Mensajes`, `PanelAcceso` | «utility» / «boundary» | GUI | sí |

## Mensajes

| # | Desde → hacia | Mensaje (parámetros) : retorno | Fragmento |
|---|---|---|---|
| 0 | crearPerfilPanel → servicio | `nuevoRegistro()` → «create» `RegistroEnCurso.nuevo()` (al mostrar el formulario, `alMostrar`) | — |
| 1–6 | Usuario → crearPerfilPanel → formulario | clic en «Confirmar»; `confirmar()`; `obtenerDatos() : DatosPerfil` (sin cambios) | — |
| 7 | crearPerfilPanel → servicio | `validar(datos, Rol.CLIENTE, null) : ResultadoValidacion` | — |
| 8 | servicio → ValidacionMapper | `aSolicitud(datos, rol, null) : SolicitudValidacion` | — |
| 9 | servicio → validarRegistro | `ejecutar(registro, solicitud) : ResultadoValidacion` | — |
| 10 | validarRegistro → validarDatos | `ejecutar(solicitud)` | **ref DS-ACC-005** |
| 11 | validarRegistro → registro | `registrarRechazo()` | `opt [!valido && codigo != ERROR_CONEXION_BD]` **FE-1** |
| 12 | servicio → ValidacionMapper → crearPerfilPanel | `aPantalla(resultado)` : `r` | — |
| 13 | crearPerfilPanel → Mensajes | `errorBaseDatos(this, r.getMensaje())` | `alt [ERROR_CONEXION_BD]` **FE-4** |
| 14 | crearPerfilPanel → Mensajes | `error(this, "Error en los datos · " + etiqueta, r.getMensaje())` | `alt [!valido]` **FE-1** |
| 15 | crearPerfilPanel → servicio → registro | `registroCerrado() : boolean` → `cerrado()` | dentro de `alt [!valido]` |
| 16 | crearPerfilPanel → panelAcceso | `mostrar(PanelAcceso.INICIO)` | `opt [registroCerrado]` **FE-2** (Q2) |
| 17 | crearPerfilPanel → VerificacionCorreoDialog | `verificar(this, datos.correo, acceso.servicios().verificacionCorreo(datos.correo)) : boolean` (la fábrica registra la `VerificacionEnCurso` en `verificaciones`) | **ref DS-ACC-006** |
| 18 | crearPerfilPanel → Mensajes, panelAcceso | `advertencia(this, "Correo no verificado", …)`; `mostrar(INICIO)` | `alt [!verificado]` **FE-3** |
| 19 | crearPerfilPanel → servicio | `crearCliente(datos) : Cliente` | `try` |
| 20 | servicio → ValidacionMapper | `aSolicitud(datos, Rol.CLIENTE, null)` | — |
| 21 | servicio → verificaciones | `ultimaPara(datos.correo) : Optional<VerificacionEnCurso>` | — |
| 22 | servicio → crearPerfil | `ejecutar(solicitud, verificacion) : ResultadoCrearPerfil` | `break [ErrorAccesoDatos \| CatalogoIncompleto]` → `ERROR_CONEXION_BD` |
| 23 | crearPerfil → verificacion | `correoVerificado() : boolean`, `correo()` | — |
| 24 | crearPerfil → servicio | `ResultadoCrearPerfil(CORREO_NO_VERIFICADO, "No se creó el perfil porque el correo electrónico no fue verificado.")` | `break [!correoVerificado \|\| otro correo]` **FE-3** |
| 25 | crearPerfil → validarDatos | `ejecutar(solicitud)` (el modelo vuelve a validar antes de guardar) | **ref DS-ACC-005** |
| 26 | crearPerfil → servicio | `ResultadoCrearPerfil(ERROR_CONEXION_BD \| DATOS_NO_VALIDOS, mensaje)` | `break [!valido]` |
| 27–33 | crearPerfil → ensamblador | `ensamblar(solicitud) : Candidata` → `persona()`. Dentro, los mensajes 5–17 de DS-ACC-005 v16: «create» `Cliente`, `Direccion`, `Usuario` candidata, sitio y tarjeta sin CVV | **ref DS-ACC-005 (ensamblar)** |
| 34 | crearPerfil → parametros | `buscarPorCodigo(ROL_CLIENTE)` → `valor()` (vía `LectorParametros.texto`) | — |
| 35 | crearPerfil → roles | `buscarPorCodigo(codigoRol) : Optional<Rol>` | — |
| 36 | crearPerfil → cliente | `cuenta() : Usuario` | — |
| 37 | crearPerfil → generadorSal | `generar() : String` | — |
| 38 | crearPerfil → cuenta | `cambiarCredencial(datos.credencial, sal)`; `asignarRol(rolCliente)`; `activar()` | DA 10 «Guardar credenciales» |
| 39 | crearPerfil → personas | `guardar(cliente)`: una transacción para persona, cuenta, tarjeta y sitio | DA 10 + 15 |
| 40 | crearPerfil → servicio | `ResultadoCrearPerfil(PERFIL_CREADO, "Su perfil fue creado. …")` | **FP** |
| 41 | servicio → crearPerfilPanel | devuelve el `Cliente` de la GUI (copia de transición), o lanza `ExcepcionBaseDatos` (FE-4) / `ExcepcionNegocio` (FE-3) | `alt` |
| 42 | crearPerfilPanel → Mensajes, panelAcceso | `exito(this, "Registro exitoso", …)`; `mostrar(INICIO)` / `errorBaseDatos(…)` / `error(this, "No se creó el perfil", …)` | `alt` |

## Diferencias con DS-ACC-004 v15 y con el modelo estructural (decisión (b) → v16)

| ID | Cambio | Motivo |
|---|---|---|
| G1 | Salen `servicio : ServicioPerfiles`, `AlmacenDatos` (`verificarConexion`, `siguienteId`, `registrarUsuario`), `Seguridad` y los setters del `Cliente` simulado. Entran `CrearPerfilControlador`, `ValidarRegistroCliente`, `RegistroEnCurso`, `CrearPerfilCliente`, `EnsambladorPersona`, `Usuario` y los Repository. | ADR-005 |
| G2 | Se añaden `nuevoRegistro()`, `registroCerrado()` y la rama «tercer rechazo → inicio». | DA-ACC-004 nodo 25 (decisión Q2 = a) |
| G3 | ACC-005 se incluye dos veces: al confirmar (m. 10) y antes de guardar (m. 25), como `ServicioPerfilCliente.crearPerfil` del modelo. | Modelo estructural |
| G4 | La cuenta recibe una sal aleatoria (`GeneradorSal`, `Usuario.cambiarCredencial(credencial, sal)`), el rol del parámetro `ROL_CLIENTE` (`IRepositorioRoles`) y queda ACTIVA. La tarjeta no guarda el CVV. | RNF-07 y el modelo (`TarjetaCredito`: «no se almacena») |
| G5 | Credenciales y cliente se guardan en **una** llamada (`IRepositorioPersonas.guardar`, cuenta en cascada). El DA los muestra como dos acciones (10 y 15). | Una transacción: si falla no queda nada a medias |
| G6 | El guardado recibe la `VerificacionEnCurso` de ACC-006 por `VerificacionesRecientes`. | Decisión P1 = A de ACC-006 |
| G7 | Operaciones nuevas en el dominio: `Usuario.asignarRol(rol)` y `cambiarCredencial` con la sal como parámetro (el modelo la genera adentro). | CLAUDE.md 5.5: la aleatoriedad se inyecta |
