<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-005 Validar Datos

- **ID estable:** `DS-ACC-005` · **ea_guid:** `{52A31514-8E73-49B3-B7BA-709A22B9DFD5}`
- **Caso de uso:** CU-ACC-005 Validar Datos

Diagrama de secuencia de ACC-005 Validar Datos obtenido del codigo fuente (chibchaweb-gui).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | crearPerfilPanel : CrearPerfilPanel | Sequence |  |  | CrearPerfilPanel (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 2 | servicio : ServicioPerfiles | Sequence |  |  | ServicioPerfiles (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 3 | validador : ValidadorDatos | Sequence |  |  | ValidadorDatos (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 4 | errores : ArrayList<String> | Sequence |  |  | ArrayList<String> (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 3). |
| 5 | tipoIdentificacion : TipoIdentificacion | Sequence |  |  | TipoIdentificacion (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 6 | direccion : Direccion | Sequence |  |  | Direccion (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 7 | rol : Rol | Sequence |  |  | Rol (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 8 | almacen : AlmacenDatos | Sequence |  |  | AlmacenDatos (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 9 | e : ExcepcionBaseDatos | Sequence |  |  | ExcepcionBaseDatos (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 36). |
| 10 | duplicados : ArrayList<String> | Sequence |  |  | ArrayList<String> (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 43). |
| 11 | p : Persona | Sequence |  |  | Persona (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 12 | e : Empleado | Sequence |  |  | Empleado (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 13 | ds : Distribuidor | Sequence |  |  | Distribuidor (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 14 | franquicia : FranquiciaTarjeta | Sequence |  |  | FranquiciaTarjeta (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 15 | ResultadoValidacion | Sequence | utility |  | ResultadoValidacion (codigo fuente). Clase con metodos estaticos (clase cargada en la JVM; no se instancia). |
| 16 | r : ResultadoValidacion | Sequence |  |  | ResultadoValidacion (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 32). |

## Fragmentos combinados

- **alt** [d.tipoIdentificacion == null] | [else] — Fragmento combinado alt con guarda(s) [d.tipoIdentificacion == null], [else].
- **opt** [!valida] — Fragmento combinado opt con guarda(s) [!valida].
- **opt** [!NOMBRE.matcher(d.nombreCompleto.trim()).matches()] — Fragmento combinado opt con guarda(s) [!NOMBRE.matcher(d.nombreCompleto.trim()).matches()].
- **opt** [!CORREO.matcher(d.correo.trim()).matches()] — Fragmento combinado opt con guarda(s) [!CORREO.matcher(d.correo.trim()).matches()].
- **opt** [!TELEFONO.matcher(d.telefono.trim()).matches()] — Fragmento combinado opt con guarda(s) [!TELEFONO.matcher(d.telefono.trim()).matches()].
- **opt** [!USUARIO.matcher(d.nombreUsuario.trim()).matches()] — Fragmento combinado opt con guarda(s) [!USUARIO.matcher(d.nombreUsuario.trim()).matches()].
- **opt** [d.incluyeCredencial] — Fragmento combinado opt con guarda(s) [d.incluyeCredencial].
- **alt** [!claveSegura(d.credencial)] | [!d.credencial.equals(d.confirmacionCredencial)] — Fragmento combinado alt con guarda(s) [!claveSegura(d.credencial)], [!d.credencial.equals(d.confirmacionCredencial)].
- **opt** [rol == Rol.CLIENTE] — Fragmento combinado opt con guarda(s) [rol == Rol.CLIENTE].
- **opt** [!linea.isBlank()] (evaluacion en cortocircuito de ||) — Fragmento combinado opt con guarda(s) [!linea.isBlank()] (evaluacion en cortocircuito de ||).
- **opt** [linea.isBlank() || ciudad.isBlank()] — Fragmento combinado opt con guarda(s) [linea.isBlank() || ciudad.isBlank()].
- **opt** [d.plan == null || d.periodoPago == null] — Fragmento combinado opt con guarda(s) [d.plan == null || d.periodoPago == null].
- **opt** [rol.esEmpleado()] — Fragmento combinado opt con guarda(s) [rol.esEmpleado()].
- **opt** [!d.codigoEmpleado.trim().matches("^EMP-\\d{3}$")] — Fragmento combinado opt con guarda(s) [!d.codigoEmpleado.trim().matches("^EMP-\\d{3}$")].
- **opt** [d.area == null] — Fragmento combinado opt con guarda(s) [d.area == null].
- **opt** [rol == Rol.DISTRIBUIDOR && !d.codigoDistribuidor.trim().matches("^DIS-\\d{3}$")] — Fragmento combinado opt con guarda(s) [rol == Rol.DISTRIBUIDOR && !d.codigoDistribuidor.trim().matches("^DIS-\\d{3}$")].
- **break** [!errores.isEmpty()] — Fragmento combinado break con guarda(s) [!errores.isEmpty()].
- **break** [Boolean.getBoolean("chibchaweb.simularErrorBD")] catch (ExcepcionBaseDatos e) — Fragmento combinado break con guarda(s) [Boolean.getBoolean("chibchaweb.simularErrorBD")] catch (ExcepcionBaseDatos e).
- **loop** [para cada Persona p : todasLasPersonas()] — Fragmento combinado loop con guarda(s) [para cada Persona p : todasLasPersonas()].
- **opt** [p != excluir] — Fragmento combinado opt con guarda(s) [p != excluir].
- **opt** [identificacion.equalsIgnoreCase(d.identificacion.trim())] — Fragmento combinado opt con guarda(s) [identificacion.equalsIgnoreCase(d.identificacion.trim())].
- **opt** [correo.equalsIgnoreCase(d.correo.trim())] — Fragmento combinado opt con guarda(s) [correo.equalsIgnoreCase(d.correo.trim())].
- **opt** [nombreUsuario.equalsIgnoreCase(d.nombreUsuario.trim())] — Fragmento combinado opt con guarda(s) [nombreUsuario.equalsIgnoreCase(d.nombreUsuario.trim())].
- **loop** [para cada Empleado e : almacen.empleados] — Fragmento combinado loop con guarda(s) [para cada Empleado e : almacen.empleados].
- **opt** [e != excluir] — Fragmento combinado opt con guarda(s) [e != excluir].
- **opt** [codigo.equalsIgnoreCase(d.codigoEmpleado.trim()) && rol.esEmpleado()] — Fragmento combinado opt con guarda(s) [codigo.equalsIgnoreCase(d.codigoEmpleado.trim()) && rol.esEmpleado()].
- **loop** [para cada Distribuidor ds : almacen.distribuidores] — Fragmento combinado loop con guarda(s) [para cada Distribuidor ds : almacen.distribuidores].
- **opt** [ds != excluir] — Fragmento combinado opt con guarda(s) [ds != excluir].
- **opt** [codigo.equalsIgnoreCase(d.codigoDistribuidor.trim()) && rol == Rol.DISTRIBUIDOR] — Fragmento combinado opt con guarda(s) [codigo.equalsIgnoreCase(d.codigoDistribuidor.trim()) && rol == Rol.DISTRIBUIDOR].
- **break** [!duplicados.isEmpty()] — Fragmento combinado break con guarda(s) [!duplicados.isEmpty()].
- **opt** [rol == Rol.CLIENTE && d.incluyeTarjeta] — Fragmento combinado opt con guarda(s) [rol == Rol.CLIENTE && d.incluyeTarjeta].
- **break** [d.franquicia == null] — Fragmento combinado break con guarda(s) [d.franquicia == null].
- **break** [!numero.matches("\\d+")] — Fragmento combinado break con guarda(s) [!numero.matches("\\d+")].
- **break** [!longitudOk] — Fragmento combinado break con guarda(s) [!longitudOk].
- **break** [!prefijoOk] — Fragmento combinado break con guarda(s) [!prefijoOk].
- **break** [!luhn(numero)] — Fragmento combinado break con guarda(s) [!luhn(numero)].
- **break** [d.nombreTitular.isBlank()] — Fragmento combinado break con guarda(s) [d.nombreTitular.isBlank()].
- **break** [d.mesVencimiento < 1 || d.mesVencimiento > 12] — Fragmento combinado break con guarda(s) [d.mesVencimiento < 1 || d.mesVencimiento > 12].
- **break** [YearMonth.of(anio, mes).isBefore(YearMonth.now())] — Fragmento combinado break con guarda(s) [YearMonth.of(anio, mes).isBefore(YearMonth.now())].
- **break** [!d.codigoSeguridad.matches("\\d{n}")] — Fragmento combinado break con guarda(s) [!d.codigoSeguridad.matches("\\d{n}")].
- **break** [tarjeta != null] — Fragmento combinado break con guarda(s) [tarjeta != null].

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | crearPerfilPanel : CrearPerfilPanel | servicio : ServicioPerfiles | validar(datos: DatosPerfil, Rol.CLIENTE, null) | Synchronous |  |
| 2 | servicio : ServicioPerfiles | validador : ValidadorDatos | validar(d: DatosPerfil, rol: Rol, excluir: Persona) | Synchronous |  |
| 3 | validador : ValidadorDatos | errores : ArrayList<String> | «create» ArrayList<String> | Synchronous · new |  |
| 4 | validador : ValidadorDatos | errores : ArrayList<String> | add("Seleccione el tipo de identificación.") | Synchronous | alt [d.tipoIdentificacion == null] |
| 5 | validador : ValidadorDatos | tipoIdentificacion : TipoIdentificacion | esValida(d.identificacion) | Synchronous | alt [else] |
| 6 | tipoIdentificacion : TipoIdentificacion | validador : ValidadorDatos | valida: boolean | retorno | alt [else] |
| 7 | validador : ValidadorDatos | errores : ArrayList<String> | add("La identificación no cumple el formato de …") | Synchronous | alt [else] › opt [!valida] |
| 8 | validador : ValidadorDatos | validador : ValidadorDatos | NOMBRE.matcher(d.nombreCompleto.trim()).matches() | Synchronous |  |
| 9 | validador : ValidadorDatos | errores : ArrayList<String> | add("El nombre completo debe tener entre 3 y 80 letras.") | Synchronous | opt [!NOMBRE.matcher(d.nombreCompleto.trim()).matches()] |
| 10 | validador : ValidadorDatos | validador : ValidadorDatos | CORREO.matcher(d.correo.trim()).matches() | Synchronous |  |
| 11 | validador : ValidadorDatos | errores : ArrayList<String> | add("El correo electrónico no tiene un formato válido.") | Synchronous | opt [!CORREO.matcher(d.correo.trim()).matches()] |
| 12 | validador : ValidadorDatos | validador : ValidadorDatos | TELEFONO.matcher(d.telefono.trim()).matches() | Synchronous |  |
| 13 | validador : ValidadorDatos | errores : ArrayList<String> | add("El teléfono debe contener entre 7 y 13 dígitos.") | Synchronous | opt [!TELEFONO.matcher(d.telefono.trim()).matches()] |
| 14 | validador : ValidadorDatos | validador : ValidadorDatos | USUARIO.matcher(d.nombreUsuario.trim()).matches() | Synchronous |  |
| 15 | validador : ValidadorDatos | errores : ArrayList<String> | add("El usuario debe iniciar con una letra…") | Synchronous | opt [!USUARIO.matcher(d.nombreUsuario.trim()).matches()] |
| 16 | validador : ValidadorDatos | validador : ValidadorDatos | claveSegura(d.credencial) | Synchronous | opt [d.incluyeCredencial] |
| 17 | validador : ValidadorDatos | errores : ArrayList<String> | add(MENSAJE_CLAVE) | Synchronous | opt [d.incluyeCredencial] › alt [!claveSegura(d.credencial)] |
| 18 | validador : ValidadorDatos | errores : ArrayList<String> | add("La confirmación de la contraseña no coincide.") | Synchronous | opt [d.incluyeCredencial] › alt [!d.credencial.equals(d.confirmacionCredencial)] |
| 19 | validador : ValidadorDatos | direccion : Direccion | getLinea | Synchronous | opt [rol == Rol.CLIENTE] |
| 20 | direccion : Direccion | validador : ValidadorDatos | linea: String | retorno | opt [rol == Rol.CLIENTE] |
| 21 | validador : ValidadorDatos | direccion : Direccion | getCiudad | Synchronous | opt [rol == Rol.CLIENTE] › opt [!linea.isBlank()] (evaluacion en cortocircuito de \|\|) |
| 22 | direccion : Direccion | validador : ValidadorDatos | ciudad: String | retorno | opt [rol == Rol.CLIENTE] › opt [!linea.isBlank()] (evaluacion en cortocircuito de \|\|) |
| 23 | validador : ValidadorDatos | errores : ArrayList<String> | add("La dirección y la ciudad son obligatorias…") | Synchronous | opt [rol == Rol.CLIENTE] › opt [linea.isBlank() \|\| ciudad.isBlank()] |
| 24 | validador : ValidadorDatos | errores : ArrayList<String> | add("Seleccione el paquete de hosting y el plan de pago.") | Synchronous | opt [rol == Rol.CLIENTE] › opt [d.plan == null \|\| d.periodoPago == null] |
| 25 | validador : ValidadorDatos | rol : Rol | esEmpleado | Synchronous |  |
| 26 | rol : Rol | validador : ValidadorDatos | esEmpleado: boolean | retorno |  |
| 27 | validador : ValidadorDatos | errores : ArrayList<String> | add("El ID de empleado debe tener el formato EMP-000.") | Synchronous | opt [rol.esEmpleado()] › opt [!d.codigoEmpleado.trim().matches("^EMP-\\d{3}$")] |
| 28 | validador : ValidadorDatos | errores : ArrayList<String> | add("Seleccione el rol dentro de la empresa.") | Synchronous | opt [rol.esEmpleado()] › opt [d.area == null] |
| 29 | validador : ValidadorDatos | errores : ArrayList<String> | add("El ID de distribuidor debe tener el formato DIS-000.") | Synchronous | opt [rol == Rol.DISTRIBUIDOR && !d.codigoDistribuidor.trim().matches("^DIS-\\d{3}$")] |
| 30 | validador : ValidadorDatos | errores : ArrayList<String> | isEmpty | Synchronous |  |
| 31 | errores : ArrayList<String> | validador : ValidadorDatos | sinErrores: boolean | retorno |  |
| 32 | validador : ValidadorDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, String.join("\n", errores)) | Synchronous · new | break [!errores.isEmpty()] |
| 33 | validador : ValidadorDatos | servicio : ServicioPerfiles | r: ResultadoValidacion | retorno | break [!errores.isEmpty()] |
| 34 | servicio : ServicioPerfiles | crearPerfilPanel : CrearPerfilPanel | r: ResultadoValidacion | retorno | break [!errores.isEmpty()] |
| 35 | validador : ValidadorDatos | almacen : AlmacenDatos | verificarConexion | Synchronous |  |
| 36 | almacen : AlmacenDatos | e : ExcepcionBaseDatos | «create» ExcepcionBaseDatos("No fue posible establecer conexión con la base de datos.") | Synchronous · new | break [Boolean.getBoolean("chibchaweb.simularErrorBD")] catch (ExcepcionBaseDatos e) |
| 37 | almacen : AlmacenDatos | validador : ValidadorDatos | throw ExcepcionBaseDatos | retorno | break [Boolean.getBoolean("chibchaweb.simularErrorBD")] catch (ExcepcionBaseDatos e) |
| 38 | validador : ValidadorDatos | e : ExcepcionBaseDatos | getMessage | Synchronous | break [Boolean.getBoolean("chibchaweb.simularErrorBD")] catch (ExcepcionBaseDatos e) |
| 39 | e : ExcepcionBaseDatos | validador : ValidadorDatos | mensaje: String | retorno | break [Boolean.getBoolean("chibchaweb.simularErrorBD")] catch (ExcepcionBaseDatos e) |
| 40 | validador : ValidadorDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.ERROR_CONEXION_BD, e.getMessage()) | Synchronous · new | break [Boolean.getBoolean("chibchaweb.simularErrorBD")] catch (ExcepcionBaseDatos e) |
| 41 | validador : ValidadorDatos | servicio : ServicioPerfiles | r: ResultadoValidacion | retorno | break [Boolean.getBoolean("chibchaweb.simularErrorBD")] catch (ExcepcionBaseDatos e) |
| 42 | servicio : ServicioPerfiles | crearPerfilPanel : CrearPerfilPanel | r: ResultadoValidacion | retorno | break [Boolean.getBoolean("chibchaweb.simularErrorBD")] catch (ExcepcionBaseDatos e) |
| 43 | validador : ValidadorDatos | duplicados : ArrayList<String> | «create» ArrayList<String> | Synchronous · new |  |
| 44 | validador : ValidadorDatos | almacen : AlmacenDatos | todasLasPersonas | Synchronous |  |
| 45 | almacen : AlmacenDatos | validador : ValidadorDatos | todas: List<Persona> | retorno |  |
| 46 | validador : ValidadorDatos | p : Persona | getIdentificacion | Synchronous | loop [para cada Persona p : todasLasPersonas()] › opt [p != excluir] |
| 47 | p : Persona | validador : ValidadorDatos | identificacion | retorno | loop [para cada Persona p : todasLasPersonas()] › opt [p != excluir] |
| 48 | validador : ValidadorDatos | duplicados : ArrayList<String> | add("identificación") | Synchronous | loop [para cada Persona p : todasLasPersonas()] › opt [p != excluir] › opt [identificacion.equalsIgnoreCase(d.identificacion.trim())] |
| 49 | validador : ValidadorDatos | p : Persona | getCorreo | Synchronous | loop [para cada Persona p : todasLasPersonas()] › opt [p != excluir] |
| 50 | p : Persona | validador : ValidadorDatos | correo | retorno | loop [para cada Persona p : todasLasPersonas()] › opt [p != excluir] |
| 51 | validador : ValidadorDatos | duplicados : ArrayList<String> | add("correo electrónico") | Synchronous | loop [para cada Persona p : todasLasPersonas()] › opt [p != excluir] › opt [correo.equalsIgnoreCase(d.correo.trim())] |
| 52 | validador : ValidadorDatos | p : Persona | getNombreUsuario | Synchronous | loop [para cada Persona p : todasLasPersonas()] › opt [p != excluir] |
| 53 | p : Persona | validador : ValidadorDatos | nombreUsuario | retorno | loop [para cada Persona p : todasLasPersonas()] › opt [p != excluir] |
| 54 | validador : ValidadorDatos | duplicados : ArrayList<String> | add("usuario") | Synchronous | loop [para cada Persona p : todasLasPersonas()] › opt [p != excluir] › opt [nombreUsuario.equalsIgnoreCase(d.nombreUsuario.trim())] |
| 55 | validador : ValidadorDatos | e : Empleado | getCodigoEmpleado | Synchronous | loop [para cada Empleado e : almacen.empleados] › opt [e != excluir] |
| 56 | e : Empleado | validador : ValidadorDatos | codigo | retorno | loop [para cada Empleado e : almacen.empleados] › opt [e != excluir] |
| 57 | validador : ValidadorDatos | duplicados : ArrayList<String> | add("ID de empleado") | Synchronous | loop [para cada Empleado e : almacen.empleados] › opt [e != excluir] › opt [codigo.equalsIgnoreCase(d.codigoEmpleado.trim()) && rol.esEmpleado()] |
| 58 | validador : ValidadorDatos | ds : Distribuidor | getCodigoDistribuidor | Synchronous | loop [para cada Distribuidor ds : almacen.distribuidores] › opt [ds != excluir] |
| 59 | ds : Distribuidor | validador : ValidadorDatos | codigo | retorno | loop [para cada Distribuidor ds : almacen.distribuidores] › opt [ds != excluir] |
| 60 | validador : ValidadorDatos | duplicados : ArrayList<String> | add("ID de distribuidor") | Synchronous | loop [para cada Distribuidor ds : almacen.distribuidores] › opt [ds != excluir] › opt [codigo.equalsIgnoreCase(d.codigoDistribuidor.trim()) && rol == Rol.DISTRIBUIDOR] |
| 61 | validador : ValidadorDatos | duplicados : ArrayList<String> | isEmpty | Synchronous |  |
| 62 | duplicados : ArrayList<String> | validador : ValidadorDatos | sinDuplicados: boolean | retorno |  |
| 63 | validador : ValidadorDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.DATOS_YA_REGISTRADOS, "Ya existe un perfil registrado con: …") | Synchronous · new | break [!duplicados.isEmpty()] |
| 64 | validador : ValidadorDatos | servicio : ServicioPerfiles | r: ResultadoValidacion | retorno | break [!duplicados.isEmpty()] |
| 65 | servicio : ServicioPerfiles | crearPerfilPanel : CrearPerfilPanel | r: ResultadoValidacion | retorno | break [!duplicados.isEmpty()] |
| 66 | validador : ValidadorDatos | validador : ValidadorDatos | validarTarjeta(d) | Synchronous | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] |
| 67 | validador : ValidadorDatos | validador : ValidadorDatos | return "Seleccione la franquicia de la tarjeta…" | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [d.franquicia == null] |
| 68 | validador : ValidadorDatos | validador : ValidadorDatos | return "El número de tarjeta solo debe contener dígitos." | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [!numero.matches("\\d+")] |
| 69 | validador : ValidadorDatos | franquicia : FranquiciaTarjeta | longitudValida(numero.length()) | Synchronous | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] |
| 70 | franquicia : FranquiciaTarjeta | validador : ValidadorDatos | longitudOk: boolean | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] |
| 71 | validador : ValidadorDatos | validador : ValidadorDatos | return "La longitud del número no corresponde a la franquicia." | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [!longitudOk] |
| 72 | validador : ValidadorDatos | franquicia : FranquiciaTarjeta | prefijoValido(numero) | Synchronous | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] |
| 73 | franquicia : FranquiciaTarjeta | validador : ValidadorDatos | prefijoOk: boolean | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] |
| 74 | validador : ValidadorDatos | validador : ValidadorDatos | return "El número no corresponde a una tarjeta de la franquicia." | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [!prefijoOk] |
| 75 | validador : ValidadorDatos | validador : ValidadorDatos | luhn(numero) | Synchronous | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] |
| 76 | validador : ValidadorDatos | validador : ValidadorDatos | return "El número de tarjeta no supera la verificación de dígito de control." | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [!luhn(numero)] |
| 77 | validador : ValidadorDatos | validador : ValidadorDatos | return "Ingrese el nombre del titular de la tarjeta." | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [d.nombreTitular.isBlank()] |
| 78 | validador : ValidadorDatos | validador : ValidadorDatos | return "Mes de vencimiento inválido." | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [d.mesVencimiento < 1 \|\| d.mesVencimiento > 12] |
| 79 | validador : ValidadorDatos | validador : ValidadorDatos | return "La tarjeta está vencida." | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [YearMonth.of(anio, mes).isBefore(YearMonth.now())] |
| 80 | validador : ValidadorDatos | franquicia : FranquiciaTarjeta | getLongitudCodigoSeguridad | Synchronous | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] |
| 81 | franquicia : FranquiciaTarjeta | validador : ValidadorDatos | n: int | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] |
| 82 | validador : ValidadorDatos | validador : ValidadorDatos | return "El código de seguridad debe tener n dígitos." | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [!d.codigoSeguridad.matches("\\d{n}")] |
| 83 | validador : ValidadorDatos | validador : ValidadorDatos | return null | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] |
| 84 | validador : ValidadorDatos | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, tarjeta) | Synchronous · new | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [tarjeta != null] |
| 85 | validador : ValidadorDatos | servicio : ServicioPerfiles | r: ResultadoValidacion | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [tarjeta != null] |
| 86 | servicio : ServicioPerfiles | crearPerfilPanel : CrearPerfilPanel | r: ResultadoValidacion | retorno | opt [rol == Rol.CLIENTE && d.incluyeTarjeta] › break [tarjeta != null] |
| 87 | validador : ValidadorDatos | ResultadoValidacion | valido | Synchronous |  |
| 88 | ResultadoValidacion | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.DATOS_VALIDOS, "Los datos son válidos.") | Synchronous · new |  |
| 89 | ResultadoValidacion | validador : ValidadorDatos | r: ResultadoValidacion | retorno |  |
| 90 | validador : ValidadorDatos | servicio : ServicioPerfiles | r: ResultadoValidacion | retorno |  |
| 91 | servicio : ServicioPerfiles | crearPerfilPanel : CrearPerfilPanel | r: ResultadoValidacion | retorno |  |
