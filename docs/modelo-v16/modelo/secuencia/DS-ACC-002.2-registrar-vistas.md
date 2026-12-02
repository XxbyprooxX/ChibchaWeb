<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-002.2 Registrar vistas

- **ID estable:** `DS-ACC-002.2` · **ea_guid:** `{5661DDB6-4C56-46FA-ADBF-A39303286D44}`
- **Caso de uso:** CU-ACC-002 Iniciar Sesion

PanelAplicacion.registrarVistas(): una pantalla por módulo que el Rol habilita (PanelAplicacion.java, Navegador.registrar).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | panelAplicacion | Sequence |  | PanelAplicacion | Campo panelAplicacion de VentanaPrincipal. |
| 2 |  | Sequence |  | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 3 | nav | Sequence |  | Navegador | Campo nav de PanelAplicacion. |
| 4 | contenedor | Sequence |  | JPanel | Campo contenedor de Navegador (CardLayout tarjetas). |
| 5 |  | Sequence |  | PanelInicio | new PanelInicio(nav) (sin variable). |
| 6 |  | Sequence |  | GestionClientePanel | new GestionClientePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 7 |  | Sequence |  | ModificarPerfilClientePanel | new ModificarPerfilClientePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 8 |  | Sequence |  | OrdenarEliminacionPanel | new OrdenarEliminacionPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 9 |  | Sequence |  | SolicitudesEliminacionPanel | new SolicitudesEliminacionPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 10 |  | Sequence |  | GestionEmpleadosPanel | new GestionEmpleadosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 11 |  | Sequence |  | CrearEmpleadoPanel | new CrearEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 12 |  | Sequence |  | ModificarEmpleadoPanel | new ModificarEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 13 |  | Sequence |  | EliminarEmpleadoPanel | new EliminarEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 14 |  | Sequence |  | GestionDistribuidoresPanel | new GestionDistribuidoresPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 15 |  | Sequence |  | CrearDistribuidorPanel | new CrearDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 16 |  | Sequence |  | ModificarDistribuidorPanel | new ModificarDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 17 |  | Sequence |  | EliminarDistribuidorPanel | new EliminarDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 18 |  | Sequence |  | GenerarChequePanel | new GenerarChequePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 19 |  | Sequence |  | GestionConsultasPanel | new GestionConsultasPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 20 |  | Sequence |  | ConsultarClientePanel | new ConsultarClientePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 21 |  | Sequence |  | ConsultarDistribuidorPanel | new ConsultarDistribuidorPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 22 |  | Sequence |  | ConsultarEmpleadoPanel | new ConsultarEmpleadoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 23 |  | Sequence |  | GestionPagosPanel | new GestionPagosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 24 |  | Sequence |  | CargarPagoPanel | new CargarPagoPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 25 |  | Sequence |  | HistorialCobrosPanel | new HistorialCobrosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 26 |  | Sequence |  | GestionDominiosPanel | new GestionDominiosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 27 |  | Sequence |  | SolicitarRegistroDominioPanel | new SolicitarRegistroDominioPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 28 |  | Sequence |  | TransferirDominioPanel | new TransferirDominioPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 29 |  | Sequence |  | SolicitudesDominioPanel | new SolicitudesDominioPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 30 |  | Sequence |  | GestionSoportePanel | new GestionSoportePanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 31 |  | Sequence |  | GenerarTicketPanel | new GenerarTicketPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 32 |  | Sequence |  | MisTicketsPanel | new MisTicketsPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 33 |  | Sequence |  | ConsultarTicketsPanel | new ConsultarTicketsPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 34 |  | Sequence |  | GestionMigracionPanel | new GestionMigracionPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 35 |  | Sequence |  | MigrarDatosPanel | new MigrarDatosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |
| 36 |  | Sequence |  | VerificarDatosPanel | new VerificarDatosPanel(nav) (sin variable). Sus widgets no se dibujan: no hay DS de su caso de uso (decisión D3). |

## Referencias (ref)

- ACC-002.4 Ejemplificar PanelInicio

## Fragmentos combinados

- **opt** [permite(Modulo.CLIENTES)] — 
- **opt** [rol == Rol.CLIENTE] — 
- **opt** [rol == Rol.ADMINISTRADOR] — 
- **opt** [permite(Modulo.EMPLEADOS)] — 
- **opt** [permite(Modulo.DISTRIBUIDORES)] — 
- **opt** [permite(Modulo.CONSULTAS)] — 
- **opt** [permite(Modulo.PAGOS)] — 
- **opt** [permite(Modulo.DOMINIOS)] — 
- **opt** [permite(Modulo.SOPORTE)] — 
- **alt** [rol == Rol.CLIENTE] | [else] — 
- **opt** [permite(Modulo.MIGRACION)] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | panelAplicacion : PanelAplicacion | : Sesion | rol() | Synchronous |  |
| 2 | : Sesion | panelAplicacion : PanelAplicacion | rol: Rol | retorno |  |
| 3 | panelAplicacion : PanelAplicacion | : PanelInicio | «create» PanelInicio(nav) | Synchronous · new |  |
| 4 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.INICIO, new PanelInicio(nav)) | Synchronous |  |
| 5 | nav : Navegador | : PanelInicio | setRuta(ruta) | Synchronous |  |
| 6 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous |  |
| 7 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.CLIENTES) | Synchronous |  |
| 8 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous |  |
| 9 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno |  |
| 10 | panelAplicacion : PanelAplicacion | : GestionClientePanel | «create» GestionClientePanel(nav) | Synchronous · new | opt [permite(Modulo.CLIENTES)] |
| 11 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLIENTES, new GestionClientePanel(nav)) | Synchronous | opt [permite(Modulo.CLIENTES)] |
| 12 | nav : Navegador | : GestionClientePanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.CLIENTES)] |
| 13 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.CLIENTES)] |
| 14 | panelAplicacion : PanelAplicacion | : ModificarPerfilClientePanel | «create» ModificarPerfilClientePanel(nav) | Synchronous · new | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 15 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLI_MODIFICAR, new ModificarPerfilClientePanel(nav)) | Synchronous | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 16 | nav : Navegador | : ModificarPerfilClientePanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 17 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 18 | panelAplicacion : PanelAplicacion | : OrdenarEliminacionPanel | «create» OrdenarEliminacionPanel(nav) | Synchronous · new | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 19 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLI_ORDENAR_ELIMINACION, new OrdenarEliminacionPanel(nav)) | Synchronous | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 20 | nav : Navegador | : OrdenarEliminacionPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 21 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.CLIENTE] |
| 22 | panelAplicacion : PanelAplicacion | : SolicitudesEliminacionPanel | «create» SolicitudesEliminacionPanel(nav) | Synchronous · new | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 23 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CLI_SOLICITUDES, new SolicitudesEliminacionPanel(nav)) | Synchronous | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 24 | nav : Navegador | : SolicitudesEliminacionPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 25 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.CLIENTES)] › opt [rol == Rol.ADMINISTRADOR] |
| 26 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.EMPLEADOS) | Synchronous |  |
| 27 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous |  |
| 28 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno |  |
| 29 | panelAplicacion : PanelAplicacion | : GestionEmpleadosPanel | «create» GestionEmpleadosPanel(nav) | Synchronous · new | opt [permite(Modulo.EMPLEADOS)] |
| 30 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMPLEADOS, new GestionEmpleadosPanel(nav)) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 31 | nav : Navegador | : GestionEmpleadosPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 32 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 33 | panelAplicacion : PanelAplicacion | : CrearEmpleadoPanel | «create» CrearEmpleadoPanel(nav) | Synchronous · new | opt [permite(Modulo.EMPLEADOS)] |
| 34 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMP_CREAR, new CrearEmpleadoPanel(nav)) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 35 | nav : Navegador | : CrearEmpleadoPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 36 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 37 | panelAplicacion : PanelAplicacion | : ModificarEmpleadoPanel | «create» ModificarEmpleadoPanel(nav) | Synchronous · new | opt [permite(Modulo.EMPLEADOS)] |
| 38 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMP_MODIFICAR, new ModificarEmpleadoPanel(nav)) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 39 | nav : Navegador | : ModificarEmpleadoPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 40 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 41 | panelAplicacion : PanelAplicacion | : EliminarEmpleadoPanel | «create» EliminarEmpleadoPanel(nav) | Synchronous · new | opt [permite(Modulo.EMPLEADOS)] |
| 42 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.EMP_ELIMINAR, new EliminarEmpleadoPanel(nav)) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 43 | nav : Navegador | : EliminarEmpleadoPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 44 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.EMPLEADOS)] |
| 45 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.DISTRIBUIDORES) | Synchronous |  |
| 46 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous |  |
| 47 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno |  |
| 48 | panelAplicacion : PanelAplicacion | : GestionDistribuidoresPanel | «create» GestionDistribuidoresPanel(nav) | Synchronous · new | opt [permite(Modulo.DISTRIBUIDORES)] |
| 49 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DISTRIBUIDORES, new GestionDistribuidoresPanel(nav)) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 50 | nav : Navegador | : GestionDistribuidoresPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 51 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 52 | panelAplicacion : PanelAplicacion | : CrearDistribuidorPanel | «create» CrearDistribuidorPanel(nav) | Synchronous · new | opt [permite(Modulo.DISTRIBUIDORES)] |
| 53 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_CREAR, new CrearDistribuidorPanel(nav)) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 54 | nav : Navegador | : CrearDistribuidorPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 55 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 56 | panelAplicacion : PanelAplicacion | : ModificarDistribuidorPanel | «create» ModificarDistribuidorPanel(nav) | Synchronous · new | opt [permite(Modulo.DISTRIBUIDORES)] |
| 57 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_MODIFICAR, new ModificarDistribuidorPanel(nav)) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 58 | nav : Navegador | : ModificarDistribuidorPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 59 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 60 | panelAplicacion : PanelAplicacion | : EliminarDistribuidorPanel | «create» EliminarDistribuidorPanel(nav) | Synchronous · new | opt [permite(Modulo.DISTRIBUIDORES)] |
| 61 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_ELIMINAR, new EliminarDistribuidorPanel(nav)) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 62 | nav : Navegador | : EliminarDistribuidorPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 63 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 64 | panelAplicacion : PanelAplicacion | : GenerarChequePanel | «create» GenerarChequePanel(nav) | Synchronous · new | opt [permite(Modulo.DISTRIBUIDORES)] |
| 65 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DIST_CHEQUES, new GenerarChequePanel(nav)) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 66 | nav : Navegador | : GenerarChequePanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 67 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.DISTRIBUIDORES)] |
| 68 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.CONSULTAS) | Synchronous |  |
| 69 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous |  |
| 70 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno |  |
| 71 | panelAplicacion : PanelAplicacion | : GestionConsultasPanel | «create» GestionConsultasPanel(nav) | Synchronous · new | opt [permite(Modulo.CONSULTAS)] |
| 72 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONSULTAS, new GestionConsultasPanel(nav)) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 73 | nav : Navegador | : GestionConsultasPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 74 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 75 | panelAplicacion : PanelAplicacion | : ConsultarClientePanel | «create» ConsultarClientePanel(nav) | Synchronous · new | opt [permite(Modulo.CONSULTAS)] |
| 76 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONS_CLIENTES, new ConsultarClientePanel(nav)) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 77 | nav : Navegador | : ConsultarClientePanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 78 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 79 | panelAplicacion : PanelAplicacion | : ConsultarDistribuidorPanel | «create» ConsultarDistribuidorPanel(nav) | Synchronous · new | opt [permite(Modulo.CONSULTAS)] |
| 80 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONS_DISTRIBUIDORES, new ConsultarDistribuidorPanel(nav)) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 81 | nav : Navegador | : ConsultarDistribuidorPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 82 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 83 | panelAplicacion : PanelAplicacion | : ConsultarEmpleadoPanel | «create» ConsultarEmpleadoPanel(nav) | Synchronous · new | opt [permite(Modulo.CONSULTAS)] |
| 84 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.CONS_EMPLEADOS, new ConsultarEmpleadoPanel(nav)) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 85 | nav : Navegador | : ConsultarEmpleadoPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 86 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.CONSULTAS)] |
| 87 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.PAGOS) | Synchronous |  |
| 88 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous |  |
| 89 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno |  |
| 90 | panelAplicacion : PanelAplicacion | : GestionPagosPanel | «create» GestionPagosPanel(nav) | Synchronous · new | opt [permite(Modulo.PAGOS)] |
| 91 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.PAGOS, new GestionPagosPanel(nav)) | Synchronous | opt [permite(Modulo.PAGOS)] |
| 92 | nav : Navegador | : GestionPagosPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.PAGOS)] |
| 93 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.PAGOS)] |
| 94 | panelAplicacion : PanelAplicacion | : CargarPagoPanel | «create» CargarPagoPanel(nav) | Synchronous · new | opt [permite(Modulo.PAGOS)] |
| 95 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.PAG_CARGAR, new CargarPagoPanel(nav)) | Synchronous | opt [permite(Modulo.PAGOS)] |
| 96 | nav : Navegador | : CargarPagoPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.PAGOS)] |
| 97 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.PAGOS)] |
| 98 | panelAplicacion : PanelAplicacion | : HistorialCobrosPanel | «create» HistorialCobrosPanel(nav) | Synchronous · new | opt [permite(Modulo.PAGOS)] |
| 99 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.PAG_HISTORIAL, new HistorialCobrosPanel(nav)) | Synchronous | opt [permite(Modulo.PAGOS)] |
| 100 | nav : Navegador | : HistorialCobrosPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.PAGOS)] |
| 101 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.PAGOS)] |
| 102 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.DOMINIOS) | Synchronous |  |
| 103 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous |  |
| 104 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno |  |
| 105 | panelAplicacion : PanelAplicacion | : GestionDominiosPanel | «create» GestionDominiosPanel(nav) | Synchronous · new | opt [permite(Modulo.DOMINIOS)] |
| 106 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOMINIOS, new GestionDominiosPanel(nav)) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 107 | nav : Navegador | : GestionDominiosPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 108 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 109 | panelAplicacion : PanelAplicacion | : SolicitarRegistroDominioPanel | «create» SolicitarRegistroDominioPanel(nav) | Synchronous · new | opt [permite(Modulo.DOMINIOS)] |
| 110 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOM_REGISTRO, new SolicitarRegistroDominioPanel(nav)) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 111 | nav : Navegador | : SolicitarRegistroDominioPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 112 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 113 | panelAplicacion : PanelAplicacion | : TransferirDominioPanel | «create» TransferirDominioPanel(nav) | Synchronous · new | opt [permite(Modulo.DOMINIOS)] |
| 114 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOM_TRANSFERIR, new TransferirDominioPanel(nav)) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 115 | nav : Navegador | : TransferirDominioPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 116 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 117 | panelAplicacion : PanelAplicacion | : SolicitudesDominioPanel | «create» SolicitudesDominioPanel(nav) | Synchronous · new | opt [permite(Modulo.DOMINIOS)] |
| 118 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.DOM_SOLICITUDES, new SolicitudesDominioPanel(nav)) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 119 | nav : Navegador | : SolicitudesDominioPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 120 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.DOMINIOS)] |
| 121 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.SOPORTE) | Synchronous |  |
| 122 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous |  |
| 123 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno |  |
| 124 | panelAplicacion : PanelAplicacion | : GestionSoportePanel | «create» GestionSoportePanel(nav) | Synchronous · new | opt [permite(Modulo.SOPORTE)] |
| 125 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.SOPORTE, new GestionSoportePanel(nav)) | Synchronous | opt [permite(Modulo.SOPORTE)] |
| 126 | nav : Navegador | : GestionSoportePanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.SOPORTE)] |
| 127 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.SOPORTE)] |
| 128 | panelAplicacion : PanelAplicacion | : GenerarTicketPanel | «create» GenerarTicketPanel(nav) | Synchronous · new | opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 129 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.TCK_GENERAR, new GenerarTicketPanel(nav)) | Synchronous | opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 130 | nav : Navegador | : GenerarTicketPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 131 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 132 | panelAplicacion : PanelAplicacion | : MisTicketsPanel | «create» MisTicketsPanel(nav) | Synchronous · new | opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 133 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.TCK_MIS_TICKETS, new MisTicketsPanel(nav)) | Synchronous | opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 134 | nav : Navegador | : MisTicketsPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 135 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.SOPORTE)] › alt [rol == Rol.CLIENTE] |
| 136 | panelAplicacion : PanelAplicacion | : ConsultarTicketsPanel | «create» ConsultarTicketsPanel(nav) | Synchronous · new | opt [permite(Modulo.SOPORTE)] › alt [else] |
| 137 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.TCK_CONSULTAR, new ConsultarTicketsPanel(nav)) | Synchronous | opt [permite(Modulo.SOPORTE)] › alt [else] |
| 138 | nav : Navegador | : ConsultarTicketsPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.SOPORTE)] › alt [else] |
| 139 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.SOPORTE)] › alt [else] |
| 140 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | permite(Modulo.MIGRACION) | Synchronous |  |
| 141 | panelAplicacion : PanelAplicacion | : Sesion | permite(m) | Synchronous |  |
| 142 | : Sesion | panelAplicacion : PanelAplicacion | boolean | retorno |  |
| 143 | panelAplicacion : PanelAplicacion | : GestionMigracionPanel | «create» GestionMigracionPanel(nav) | Synchronous · new | opt [permite(Modulo.MIGRACION)] |
| 144 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.MIGRACION, new GestionMigracionPanel(nav)) | Synchronous | opt [permite(Modulo.MIGRACION)] |
| 145 | nav : Navegador | : GestionMigracionPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.MIGRACION)] |
| 146 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.MIGRACION)] |
| 147 | panelAplicacion : PanelAplicacion | : MigrarDatosPanel | «create» MigrarDatosPanel(nav) | Synchronous · new | opt [permite(Modulo.MIGRACION)] |
| 148 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.MIG_MIGRAR, new MigrarDatosPanel(nav)) | Synchronous | opt [permite(Modulo.MIGRACION)] |
| 149 | nav : Navegador | : MigrarDatosPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.MIGRACION)] |
| 150 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.MIGRACION)] |
| 151 | panelAplicacion : PanelAplicacion | : VerificarDatosPanel | «create» VerificarDatosPanel(nav) | Synchronous · new | opt [permite(Modulo.MIGRACION)] |
| 152 | panelAplicacion : PanelAplicacion | nav : Navegador | registrar(Rutas.MIG_VERIFICAR, new VerificarDatosPanel(nav)) | Synchronous | opt [permite(Modulo.MIGRACION)] |
| 153 | nav : Navegador | : VerificarDatosPanel | setRuta(ruta) | Synchronous | opt [permite(Modulo.MIGRACION)] |
| 154 | nav : Navegador | contenedor : JPanel | add(vista, ruta) | Synchronous | opt [permite(Modulo.MIGRACION)] |
