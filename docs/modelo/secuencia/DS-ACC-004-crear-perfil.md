<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-004 Crear Perfil

- **ID estable:** `DS-ACC-004` · **ea_guid:** `{9A8A9E73-19AD-4B00-A75C-05883A9AAD63}`
- **Caso de uso:** CU-ACC-004 Crear Perfil

Diagrama de secuencia de ACC-004 Crear Perfil obtenido del codigo fuente (chibchaweb-gui).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Instancia del actor Usuario que inicia ACC-004 Crear Perfil. |
| 2 | crearPerfilPanel : CrearPerfilPanel | Sequence |  |  | CrearPerfilPanel (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 3 | formulario : FormularioPerfil | Sequence |  |  | FormularioPerfil (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 4 | datos : DatosPerfil | Sequence |  |  | DatosPerfil (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 4). |
| 5 | direccion : Direccion | Sequence |  |  | Direccion (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 5). |
| 6 | servicio : ServicioPerfiles | Sequence |  |  | ServicioPerfiles (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 7 | validador : ValidadorDatos | Sequence |  |  | ValidadorDatos (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 8 | r : ResultadoValidacion | Sequence |  |  | ResultadoValidacion (codigo fuente). Se crea dentro de la interaccion referida (ref) que la precede; su cabecera aparece despues del ref. |
| 9 | VerificacionCorreoDialog | Sequence | utility |  | VerificacionCorreoDialog (codigo fuente). Clase con metodos estaticos (clase cargada en la JVM; no se instancia). |
| 10 | almacen : AlmacenDatos | Sequence |  |  | AlmacenDatos (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 11 | ex : ExcepcionBaseDatos | Sequence |  |  | ExcepcionBaseDatos (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 23). |
| 12 | c : Cliente | Sequence |  |  | Cliente (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 31). |
| 13 | copiaDireccion : Direccion | Sequence |  |  | Direccion (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 39). |
| 14 | tarjeta : TarjetaCredito | Sequence |  |  | TarjetaCredito (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 49). |
| 15 | Seguridad | Sequence | utility |  | Seguridad (codigo fuente). Clase con metodos estaticos (clase cargada en la JVM; no se instancia). |
| 16 | u : Usuario | Sequence |  |  | Usuario (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 55). |
| 17 | Mensajes | Sequence | utility |  | Mensajes (codigo fuente). Clase con metodos estaticos (clase cargada en la JVM; no se instancia). |
| 18 | panelAcceso : PanelAcceso | Sequence |  |  | PanelAcceso (codigo fuente). Existe en memoria antes de que empiece la interaccion. |

## Referencias (ref)

- ACC-005 Validar Datos
- ACC-006 Realizar Autenticacion en Dos Pasos

## Fragmentos combinados

- **alt** [r.getCodigo() == ERROR_CONEXION_BD] | [else] — Fragmento combinado alt con guarda(s) [r.getCodigo() == ERROR_CONEXION_BD], [else].
- **alt** [!valido] | [else] — Fragmento combinado alt con guarda(s) [!valido], [else].
- **alt** [!verificado] (valor que devuelve el ref ACC-006) | [else] try — Fragmento combinado alt con guarda(s) [!verificado] (valor que devuelve el ref ACC-006), [else] try.
- **break** [Boolean.getBoolean("chibchaweb.simularErrorBD")] throws ExcepcionBaseDatos — Fragmento combinado break con guarda(s) [Boolean.getBoolean("chibchaweb.simularErrorBD")] throws ExcepcionBaseDatos.

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | Usuario | crearPerfilPanel : CrearPerfilPanel | clic en «Confirmar» | Synchronous |  |
| 2 | crearPerfilPanel : CrearPerfilPanel | crearPerfilPanel : CrearPerfilPanel | confirmar | Synchronous |  |
| 3 | crearPerfilPanel : CrearPerfilPanel | formulario : FormularioPerfil | obtenerDatos | Synchronous |  |
| 4 | formulario : FormularioPerfil | datos : DatosPerfil | «create» DatosPerfil | Synchronous · new |  |
| 5 | formulario : FormularioPerfil | direccion : Direccion | «create» Direccion(direccion.valor(), ciudad.valor(), departamento.valor(), pais.valor(), codigoPostal.valor()) | Synchronous · new |  |
| 6 | formulario : FormularioPerfil | crearPerfilPanel : CrearPerfilPanel | datos: DatosPerfil | retorno |  |
| 7 | crearPerfilPanel : CrearPerfilPanel | r : ResultadoValidacion | getCodigo | Synchronous |  |
| 8 | r : ResultadoValidacion | crearPerfilPanel : CrearPerfilPanel | codigo: CodigoResultadoValidacion | retorno |  |
| 9 | crearPerfilPanel : CrearPerfilPanel | r : ResultadoValidacion | getMensaje | Synchronous | alt [r.getCodigo() == ERROR_CONEXION_BD] |
| 10 | r : ResultadoValidacion | crearPerfilPanel : CrearPerfilPanel | mensaje: String | retorno | alt [r.getCodigo() == ERROR_CONEXION_BD] |
| 11 | crearPerfilPanel : CrearPerfilPanel | Mensajes | errorBaseDatos(this, r.getMensaje()) | Synchronous | alt [r.getCodigo() == ERROR_CONEXION_BD] |
| 12 | crearPerfilPanel : CrearPerfilPanel | r : ResultadoValidacion | isValido | Synchronous | alt [else] |
| 13 | r : ResultadoValidacion | crearPerfilPanel : CrearPerfilPanel | valido: boolean | retorno | alt [else] |
| 14 | crearPerfilPanel : CrearPerfilPanel | r : ResultadoValidacion | getCodigo | Synchronous | alt [else] › alt [!valido] |
| 15 | r : ResultadoValidacion | crearPerfilPanel : CrearPerfilPanel | codigo: CodigoResultadoValidacion | retorno | alt [else] › alt [!valido] |
| 16 | crearPerfilPanel : CrearPerfilPanel | r : ResultadoValidacion | getMensaje | Synchronous | alt [else] › alt [!valido] |
| 17 | r : ResultadoValidacion | crearPerfilPanel : CrearPerfilPanel | mensaje: String | retorno | alt [else] › alt [!valido] |
| 18 | crearPerfilPanel : CrearPerfilPanel | Mensajes | error(this, "Error en los datos · " + etiqueta, r.getMensaje()) | Synchronous | alt [else] › alt [!valido] |
| 19 | crearPerfilPanel : CrearPerfilPanel | Mensajes | advertencia(this, "Correo no verificado", "No se creó el perfil…") | Synchronous | alt [else] › alt [else] › alt [!verificado] (valor que devuelve el ref ACC-006) |
| 20 | crearPerfilPanel : CrearPerfilPanel | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | alt [else] › alt [else] › alt [!verificado] (valor que devuelve el ref ACC-006) |
| 21 | crearPerfilPanel : CrearPerfilPanel | servicio : ServicioPerfiles | crearCliente(datos: DatosPerfil) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 22 | servicio : ServicioPerfiles | almacen : AlmacenDatos | verificarConexion | Synchronous | alt [else] › alt [else] › alt [else] try |
| 23 | almacen : AlmacenDatos | ex : ExcepcionBaseDatos | «create» ExcepcionBaseDatos("No fue posible establecer conexión con la base de datos.") | Synchronous · new | alt [else] › alt [else] › alt [else] try › break [Boolean.getBoolean("chibchaweb.simularErrorBD")] throws ExcepcionBaseDatos |
| 24 | almacen : AlmacenDatos | servicio : ServicioPerfiles | throw ExcepcionBaseDatos | retorno | alt [else] › alt [else] › alt [else] try › break [Boolean.getBoolean("chibchaweb.simularErrorBD")] throws ExcepcionBaseDatos |
| 25 | servicio : ServicioPerfiles | crearPerfilPanel : CrearPerfilPanel | throw ExcepcionBaseDatos | retorno | alt [else] › alt [else] › alt [else] try › break [Boolean.getBoolean("chibchaweb.simularErrorBD")] throws ExcepcionBaseDatos |
| 26 | crearPerfilPanel : CrearPerfilPanel | ex : ExcepcionBaseDatos | getMessage | Synchronous | alt [else] › alt [else] › alt [else] try › break [Boolean.getBoolean("chibchaweb.simularErrorBD")] throws ExcepcionBaseDatos |
| 27 | ex : ExcepcionBaseDatos | crearPerfilPanel : CrearPerfilPanel | detalle: String | retorno | alt [else] › alt [else] › alt [else] try › break [Boolean.getBoolean("chibchaweb.simularErrorBD")] throws ExcepcionBaseDatos |
| 28 | crearPerfilPanel : CrearPerfilPanel | Mensajes | errorBaseDatos(this, ex.getMessage()) | Synchronous | alt [else] › alt [else] › alt [else] try › break [Boolean.getBoolean("chibchaweb.simularErrorBD")] throws ExcepcionBaseDatos |
| 29 | servicio : ServicioPerfiles | almacen : AlmacenDatos | siguienteId | Synchronous | alt [else] › alt [else] › alt [else] try |
| 30 | almacen : AlmacenDatos | servicio : ServicioPerfiles | id: long | retorno | alt [else] › alt [else] › alt [else] try |
| 31 | servicio : ServicioPerfiles | c : Cliente | «create» Cliente(id: long) | Synchronous · new | alt [else] › alt [else] › alt [else] try |
| 32 | servicio : ServicioPerfiles | servicio : ServicioPerfiles | aplicarDatosPersona(c, d) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 33 | servicio : ServicioPerfiles | c : Cliente | setTipoIdentificacion(d.tipoIdentificacion) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 34 | servicio : ServicioPerfiles | c : Cliente | setIdentificacion(d.identificacion.trim()) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 35 | servicio : ServicioPerfiles | c : Cliente | setNombreCompleto(d.nombreCompleto.trim()) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 36 | servicio : ServicioPerfiles | c : Cliente | setCorreo(d.correo.trim()) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 37 | servicio : ServicioPerfiles | c : Cliente | setTelefono(d.telefono.trim()) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 38 | servicio : ServicioPerfiles | direccion : Direccion | copia | Synchronous | alt [else] › alt [else] › alt [else] try |
| 39 | direccion : Direccion | copiaDireccion : Direccion | «create» Direccion(linea, ciudad, departamento, pais, codigoPostal) | Synchronous · new | alt [else] › alt [else] › alt [else] try |
| 40 | direccion : Direccion | servicio : ServicioPerfiles | copiaDireccion: Direccion | retorno | alt [else] › alt [else] › alt [else] try |
| 41 | servicio : ServicioPerfiles | c : Cliente | setDireccion(copiaDireccion) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 42 | servicio : ServicioPerfiles | c : Cliente | setPlan(d.plan) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 43 | servicio : ServicioPerfiles | c : Cliente | setPeriodoPago(d.periodoPago) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 44 | servicio : ServicioPerfiles | c : Cliente | getTarjetas | Synchronous | alt [else] › alt [else] › alt [else] try |
| 45 | c : Cliente | servicio : ServicioPerfiles | tarjetas: List<TarjetaCredito> | retorno | alt [else] › alt [else] › alt [else] try |
| 46 | servicio : ServicioPerfiles | servicio : ServicioPerfiles | construirTarjeta(d) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 47 | servicio : ServicioPerfiles | almacen : AlmacenDatos | siguienteId | Synchronous | alt [else] › alt [else] › alt [else] try |
| 48 | almacen : AlmacenDatos | servicio : ServicioPerfiles | id: long | retorno | alt [else] › alt [else] › alt [else] try |
| 49 | servicio : ServicioPerfiles | tarjeta : TarjetaCredito | «create» TarjetaCredito(id, d.numeroTarjeta.replaceAll("[\s-]", ""), d.nombreTitular.trim().toUpperCase(), d.mesVencimiento, d.anioVencimiento, d.codigoSeguridad, d.franquicia, new BigDecimal("5000000")) | Synchronous · new | alt [else] › alt [else] › alt [else] try |
| 50 | servicio : ServicioPerfiles | servicio : ServicioPerfiles | tarjetas.add(tarjeta) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 51 | servicio : ServicioPerfiles | almacen : AlmacenDatos | registrarUsuario(d.nombreUsuario.trim(), d.credencial, Rol.CLIENTE, c) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 52 | almacen : AlmacenDatos | almacen : AlmacenDatos | siguienteId | Synchronous | alt [else] › alt [else] › alt [else] try |
| 53 | almacen : AlmacenDatos | Seguridad | hash(clave) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 54 | Seguridad | almacen : AlmacenDatos | hash: String | retorno | alt [else] › alt [else] › alt [else] try |
| 55 | almacen : AlmacenDatos | u : Usuario | «create» Usuario(id, nombreUsuario, hash, rol) | Synchronous · new | alt [else] › alt [else] › alt [else] try |
| 56 | almacen : AlmacenDatos | u : Usuario | setPersona(persona) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 57 | almacen : AlmacenDatos | u : Usuario | setCorreoVerificado(true) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 58 | almacen : AlmacenDatos | c : Cliente | setUsuario(u) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 59 | almacen : AlmacenDatos | almacen : AlmacenDatos | usuarios.add(u) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 60 | almacen : AlmacenDatos | servicio : ServicioPerfiles | u: Usuario | retorno | alt [else] › alt [else] › alt [else] try |
| 61 | servicio : ServicioPerfiles | u : Usuario | setEstadoCuenta(EstadoCuenta.ACTIVA) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 62 | servicio : ServicioPerfiles | almacen : AlmacenDatos | clientes.add(c) | Synchronous | alt [else] › alt [else] › alt [else] try |
| 63 | servicio : ServicioPerfiles | crearPerfilPanel : CrearPerfilPanel | c: Cliente | retorno | alt [else] › alt [else] › alt [else] try |
| 64 | crearPerfilPanel : CrearPerfilPanel | Mensajes | exito(this, "Registro exitoso", "Su perfil fue creado…") | Synchronous | alt [else] › alt [else] › alt [else] try |
| 65 | crearPerfilPanel : CrearPerfilPanel | panelAcceso : PanelAcceso | mostrar(PanelAcceso.INICIO) | Synchronous | alt [else] › alt [else] › alt [else] try |
