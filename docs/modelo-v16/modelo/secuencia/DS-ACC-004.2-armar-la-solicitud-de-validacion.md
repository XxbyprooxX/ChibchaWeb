<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-004.2 Armar la solicitud de validacion

- **ID estable:** `DS-ACC-004.2` · **ea_guid:** `{BD3FD42A-2A1F-4FC4-BEC1-B891096B30D3}`
- **Caso de uso:** CU-ACC-004 Crear Perfil

ValidacionMapper.aSolicitud(datos, rol, existente) y aDatos(f) (ValidacionMapper.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | servicio | Sequence |  | CrearPerfilControlador | Campo servicio (PuertoCrearPerfil) de CrearPerfilPanel; lo ejemplifica el Supplier crearPerfil de App.componerServicios al llamar ServiciosConCasosDeUso.crearPe |
| 2 |  | Sequence |  | ValidacionMapper | Clase con métodos estáticos (controlador.mappers). |
| 3 | d | Sequence |  | DatosPerfil | DatosPerfil de la GUI (controlador.simulado.modelo), variable local. |
| 4 |  | Sequence |  | TipoIdentificacion | f.tipoIdentificacion (ítem del combo tipoId). |
| 5 |  | Sequence |  | Direccion | new Direccion(…) de la GUI, asignada a d.direccion. |
| 6 |  | Sequence |  | AreaEmpleado | f.area (ítem del combo area). |
| 7 |  | Sequence |  | NivelSoporte | f.nivelSoporte (ítem del combo nivel). |
| 8 |  | Sequence |  | PlanHosting | f.plan (ítem del combo plan). |
| 9 |  | Sequence |  | PeriodoPago | f.periodoPago (ítem del combo periodo). |
| 10 |  | Sequence |  | FranquiciaTarjeta | f.franquicia (ítem del combo franquicia). |
| 11 | d | Sequence |  | DatosPerfil | DatosPerfil de la Capa de Servicios (solicitud.datos()). |
| 12 | solicitud | Sequence |  | SolicitudValidacion | Record que arma ValidacionMapper.aSolicitud (DS-ACC-004.2). |

## Fragmentos combinados

- **opt** [f.tipoIdentificacion != null] — 
- **opt** [f.direccion != null] — 
- **opt** [f.area != null] — 
- **opt** [f.nivelSoporte != null] — 
- **opt** [f.plan != null] — 
- **opt** [f.periodoPago != null] — 
- **opt** [f.franquicia != null] — 
- **alt** [existente == null] | [else] — En ACC-004 siempre existente == null (TipoPerfil.CLIENTE).

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | servicio : CrearPerfilControlador | : ValidacionMapper | aSolicitud(datos, rol, excluir) | Synchronous |  |
| 2 | : ValidacionMapper | : ValidacionMapper | aDatos(f) | Synchronous |  |
| 3 | : ValidacionMapper | d : DatosPerfil | «create» DatosPerfil() | Synchronous · new |  |
| 4 | : ValidacionMapper | : TipoIdentificacion | getCodigo() | Synchronous | opt [f.tipoIdentificacion != null] |
| 5 | : ValidacionMapper | : Direccion | getLinea() | Synchronous | opt [f.direccion != null] |
| 6 | : ValidacionMapper | : Direccion | getCiudad() | Synchronous | opt [f.direccion != null] |
| 7 | : ValidacionMapper | : Direccion | getDepartamento() | Synchronous | opt [f.direccion != null] |
| 8 | : ValidacionMapper | : Direccion | getPais() | Synchronous | opt [f.direccion != null] |
| 9 | : ValidacionMapper | : Direccion | getCodigoPostal() | Synchronous | opt [f.direccion != null] |
| 10 | : ValidacionMapper | : AreaEmpleado | getCodigo() | Synchronous | opt [f.area != null] |
| 11 | : ValidacionMapper | : NivelSoporte | getNumero() | Synchronous | opt [f.nivelSoporte != null] |
| 12 | : ValidacionMapper | : PlanHosting | getCodigo() | Synchronous | opt [f.plan != null] |
| 13 | : ValidacionMapper | : PeriodoPago | getCodigo() | Synchronous | opt [f.periodoPago != null] |
| 14 | : ValidacionMapper | : FranquiciaTarjeta | getCodigo() | Synchronous | opt [f.franquicia != null] |
| 15 | : ValidacionMapper | : ValidacionMapper | d: DatosPerfil | retorno |  |
| 16 | : ValidacionMapper | solicitud : SolicitudValidacion | «create» SolicitudValidacion.alCrear(tipo, d) | Synchronous · new | alt [existente == null] |
| 17 | : ValidacionMapper | solicitud : SolicitudValidacion | «create» SolicitudValidacion.alModificar(tipo, d, existente.getId()) | Synchronous · new | alt [else] |
| 18 | : ValidacionMapper | servicio : CrearPerfilControlador | solicitud: SolicitudValidacion | retorno |  |
