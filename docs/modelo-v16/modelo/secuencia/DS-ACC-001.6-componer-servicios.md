<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-001.6 Componer servicios

- **ID estable:** `DS-ACC-001.6` · **ea_guid:** `{857FCCD2-2754-4B46-AABD-5075BE75ECC5}`
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

App.componerServicios(fabrica): ejemplifica los Repository, los casos de uso y los controladores que usan los DS (App.java). Solo se dibujan los objetos que reciben mensajes en DS-ACC-001, DS-ACC-002, DS-ACC-004, DS-ACC-005 y DS-ACC-006.

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 |  | Sequence |  | App | Clase App (composition root): métodos estáticos main y componerServicios. |
| 2 | catalogosJpa | Sequence |  | RepositoriosCatalogoJpa | RepositoriosCatalogoJpa catalogosJpa = new RepositoriosCatalogoJpa(fabrica). |
| 3 |  | Sequence |  | IRepositorioTiposIdentificacion | Objeto lambda que devuelve catalogosJpa.tiposIdentificacion() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de r |
| 4 |  | Sequence |  | IRepositorioFranquicias | Objeto lambda que devuelve catalogosJpa.franquicias() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 5 |  | Sequence |  | IRepositorioPlanesHosting | Objeto lambda que devuelve catalogosJpa.planes() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 6 |  | Sequence |  | IRepositorioPeriodosPago | Objeto lambda que devuelve catalogosJpa.periodos() (RepositoriosCatalogoJpa); no tiene clase propia, por eso no tiene «create»: llega como valor de retorno. |
| 7 | catalogos | Sequence |  | CatalogosPerfil | CatalogosPerfil catalogos (record con los Repository de los catálogos). |
| 8 | personas | Sequence |  | PersonasConEspejoGui | IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas()). |
| 9 | usuarios | Sequence |  | UsuariosEnTransicion | UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen). |
| 10 | parametros | Sequence |  | RepositorioParametrosJpa | IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica). |
| 11 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 12 | franquicia | Sequence |  | PasarelaPagoSimulada | PasarelaPagoSimulada franquicia = new PasarelaPagoSimulada(). |
| 13 | verificarTarjeta | Sequence |  | VerificarTarjeta | VerificarTarjeta verificarTarjeta = new VerificarTarjeta(franquicia, reloj). |
| 14 | validarRegistro | Sequence |  | ValidarDatos | ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta): ACC-005 incluido por ACC-004 (valida contra PostgreSQL). |
| 15 | ensamblador | Sequence |  | EnsambladorPersona | Campo ensamblador de ValidarDatos (validarRegistro). |
| 16 | iniciarSesion | Sequence |  | IniciarSesion | IniciarSesion iniciarSesion = new IniciarSesion(usuarios, personas, parametros, reloj). |
| 17 | correo | Sequence |  | BandejaCorreoSimulada | BandejaCorreoSimulada correo = new BandejaCorreoSimulada(). |
| 18 |  | Sequence |  | GeneradorCodigoAleatorio | new GeneradorCodigoAleatorio(), argumento de EnviarCodigoVerificacion (campo generador). |
| 19 | enviarCodigo | Sequence |  | EnviarCodigoVerificacion | EnviarCodigoVerificacion enviarCodigo = new EnviarCodigoVerificacion(parametros, reloj, new GeneradorCodigoAleatorio(), correo). |
| 20 | verificarCodigo | Sequence |  | VerificarCodigo | VerificarCodigo verificarCodigo = new VerificarCodigo(parametros, reloj). |
| 21 | bandeja | Sequence |  | PuertoBandejaCorreo | PuertoBandejaCorreo bandeja = destinatario -> correo.ultimoPara(destinatario).map(…): lambda de App.componerServicios; no tiene clase propia, por eso no tiene « |
| 22 | verificaciones | Sequence |  | VerificacionesRecientes | VerificacionesRecientes verificaciones = new VerificacionesRecientes(). |
| 23 |  | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento roles de CrearPerfilCliente. |
| 24 |  | Sequence |  | GeneradorSalAleatoria | new GeneradorSalAleatoria(), argumento generadorSal de CrearPerfilCliente. |
| 25 | crearPerfil | Sequence |  | CrearPerfilCliente | CrearPerfilCliente crearPerfil = new CrearPerfilCliente(validarRegistro, catalogos, personas, new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAlea |
| 26 | ensamblador | Sequence |  | EnsambladorPersona | Campo ensamblador de CrearPerfilCliente (crearPerfil): otro objeto, distinto del de ValidarDatos. |
| 27 | validarRegistroCliente | Sequence |  | ValidarRegistroCliente | ValidarRegistroCliente validarRegistroCliente = new ValidarRegistroCliente(validarRegistro). |
| 28 | simulados | Sequence |  | ServiciosSimulados | new ServiciosSimulados(), primer argumento de ServiciosConCasosDeUso. |
| 29 |  | Sequence |  | SesionSimulada | new SesionSimulada(), argumento de IniciarSesionControlador (campo sesionGui). |
| 30 |  | Sequence |  | IniciarSesionControlador | new IniciarSesionControlador(iniciarSesion, new SesionSimulada()), argumento de ServiciosConCasosDeUso; IniciarSesionPanel lo guarda en su campo servicio. |
| 31 | roles | Sequence |  | RepositorioRolesJpa | new RepositorioRolesJpa(fabrica), argumento de CargarInterfaz. |
| 32 | cargarInterfaz | Sequence |  | CargarInterfaz | Interactor de CU-ACC-001. |
| 33 | cargarInterfazControlador | Sequence |  | CargarInterfazControlador | Implementa PuertoCargarInterfaz; ServiciosConCasosDeUso lo guarda en su campo cargarInterfaz. |
| 34 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |

## Fragmentos combinados

_No hay fragmentos._

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | : App | catalogosJpa : RepositoriosCatalogoJpa | «create» RepositoriosCatalogoJpa(fabrica) | Synchronous · new |  |
| 2 | : App | catalogosJpa : RepositoriosCatalogoJpa | tiposIdentificacion() | Synchronous |  |
| 3 | catalogosJpa : RepositoriosCatalogoJpa | : App | tiposIdentificacion: IRepositorioTiposIdentificacion | retorno |  |
| 4 | : App | catalogosJpa : RepositoriosCatalogoJpa | franquicias() | Synchronous |  |
| 5 | catalogosJpa : RepositoriosCatalogoJpa | : App | franquicias: IRepositorioFranquicias | retorno |  |
| 6 | : App | catalogosJpa : RepositoriosCatalogoJpa | planes() | Synchronous |  |
| 7 | catalogosJpa : RepositoriosCatalogoJpa | : App | planes: IRepositorioPlanesHosting | retorno |  |
| 8 | : App | catalogosJpa : RepositoriosCatalogoJpa | periodos() | Synchronous |  |
| 9 | catalogosJpa : RepositoriosCatalogoJpa | : App | periodos: IRepositorioPeriodosPago | retorno |  |
| 10 | : App | catalogos : CatalogosPerfil | «create» CatalogosPerfil(catalogosJpa.tiposIdentificacion(), catalogosJpa.franquicias(), …, catalogosJpa.periodos()) | Synchronous · new |  |
| 11 | : App | personas : PersonasConEspejoGui | «create» PersonasConEspejoGui(personasJpa, gui.personas()) | Synchronous · new |  |
| 12 | : App | usuarios : UsuariosEnTransicion | «create» UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen) | Synchronous · new |  |
| 13 | : App | parametros : RepositorioParametrosJpa | «create» RepositorioParametrosJpa(fabrica) | Synchronous · new |  |
| 14 | : App | reloj : RelojDelSistema | «create» RelojDelSistema() | Synchronous · new |  |
| 15 | : App | franquicia : PasarelaPagoSimulada | «create» PasarelaPagoSimulada() | Synchronous · new |  |
| 16 | : App | verificarTarjeta : VerificarTarjeta | «create» VerificarTarjeta(franquicia, reloj) | Synchronous · new |  |
| 17 | : App | validarRegistro : ValidarDatos | «create» ValidarDatos(catalogos, personas, usuarios, verificarTarjeta) | Synchronous · new |  |
| 18 | validarRegistro : ValidarDatos | ensamblador : EnsambladorPersona | «create» EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas) | Synchronous · new |  |
| 19 | : App | iniciarSesion : IniciarSesion | «create» IniciarSesion(usuarios, personas, parametros, reloj) | Synchronous · new |  |
| 20 | : App | correo : BandejaCorreoSimulada | «create» BandejaCorreoSimulada() | Synchronous · new |  |
| 21 | : App | : GeneradorCodigoAleatorio | «create» GeneradorCodigoAleatorio() | Synchronous · new |  |
| 22 | : App | enviarCodigo : EnviarCodigoVerificacion | «create» EnviarCodigoVerificacion(parametros, reloj, new GeneradorCodigoAleatorio(), correo) | Synchronous · new |  |
| 23 | : App | verificarCodigo : VerificarCodigo | «create» VerificarCodigo(parametros, reloj) | Synchronous · new |  |
| 24 | : App | verificaciones : VerificacionesRecientes | «create» VerificacionesRecientes() | Synchronous · new |  |
| 25 | : App | : RepositorioRolesJpa | «create» RepositorioRolesJpa(fabrica) | Synchronous · new |  |
| 26 | : App | : GeneradorSalAleatoria | «create» GeneradorSalAleatoria() | Synchronous · new |  |
| 27 | : App | crearPerfil : CrearPerfilCliente | «create» CrearPerfilCliente(validarRegistro, catalogos, personas, new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAleatoria()) | Synchronous · new |  |
| 28 | crearPerfil : CrearPerfilCliente | ensamblador : EnsambladorPersona | «create» EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas) | Synchronous · new |  |
| 29 | : App | validarRegistroCliente : ValidarRegistroCliente | «create» ValidarRegistroCliente(validarRegistro) | Synchronous · new |  |
| 30 | : App | simulados : ServiciosSimulados | «create» ServiciosSimulados() | Synchronous · new |  |
| 31 | : App | : SesionSimulada | «create» SesionSimulada() | Synchronous · new |  |
| 32 | : App | : IniciarSesionControlador | «create» IniciarSesionControlador(iniciarSesion, new SesionSimulada()) | Synchronous · new |  |
| 33 | : App | roles : RepositorioRolesJpa | «create» RepositorioRolesJpa(fabrica) | Synchronous · new |  |
| 34 | : App | cargarInterfaz : CargarInterfaz | «create» CargarInterfaz(parametros, new RepositorioRolesJpa(fabrica)) | Synchronous · new |  |
| 35 | : App | cargarInterfazControlador : CargarInterfazControlador | «create» CargarInterfazControlador(new CargarInterfaz(parametros, new RepositorioRolesJpa(fabrica))) | Synchronous · new |  |
| 36 | : App | servicios : ServiciosConCasosDeUso | «create» ServiciosConCasosDeUso(new ServiciosSimulados(), new ValidarDatosControlador(validarEnLaGui), new IniciarSesionControlador(…), destino -> { … }, () -> new CrearPerfilControlador(…), …, new CargarInterfazControlador(…), …, soporte) | Synchronous · new |  |
