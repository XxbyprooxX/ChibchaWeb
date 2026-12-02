<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-001.4 Ejemplificar CrearPerfilPanel

- **ID estable:** `DS-ACC-001.4` · **ea_guid:** `{6497746D-81D7-40C3-8780-5DB86488B32D}`
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

Constructor de CrearPerfilPanel con FormularioPerfil en modo REGISTRO_CLIENTE (CrearPerfilPanel.java, FormularioPerfil.java, EncabezadoVista.java, Componentes.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | registro | Sequence |  | CrearPerfilPanel | Campo registro de PanelAcceso. |
| 2 | panelAcceso | Sequence |  | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 3 | ventana | Sequence |  | VentanaPrincipal | JFrame principal de la aplicación. |
| 4 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 5 | simulados | Sequence |  | ServiciosSimulados | new ServiciosSimulados(), primer argumento de ServiciosConCasosDeUso. |
| 6 | servicio | Sequence |  | CrearPerfilControlador | Campo servicio (PuertoCrearPerfil) de CrearPerfilPanel; lo ejemplifica el Supplier crearPerfil de App.componerServicios al llamar ServiciosConCasosDeUso.crearPe |
| 7 | catalogos | Sequence |  | AlmacenSimulado | PuertoCatalogos que recibe FormularioPerfil (ServiciosSimulados.catalogos() devuelve new AlmacenSimulado()). |
| 8 | formulario | Sequence |  | FormularioPerfil | Campo formulario de CrearPerfilPanel. |
| 9 | identificacion | Sequence |  | CampoTexto | Campo identificacion de FormularioPerfil. |
| 10 | nombre | Sequence |  | CampoTexto | Campo nombre de FormularioPerfil. |
| 11 | telefono | Sequence |  | CampoTexto | Campo telefono de FormularioPerfil. |
| 12 | correo | Sequence |  | CampoTexto | Campo correo de FormularioPerfil. |
| 13 | direccion | Sequence |  | CampoTexto | Campo direccion de FormularioPerfil. |
| 14 | ciudad | Sequence |  | CampoTexto | Campo ciudad de FormularioPerfil. |
| 15 | departamento | Sequence |  | CampoTexto | Campo departamento de FormularioPerfil. |
| 16 | pais | Sequence |  | CampoTexto | Campo pais de FormularioPerfil. |
| 17 | codigoPostal | Sequence |  | CampoTexto | Campo codigoPostal de FormularioPerfil. |
| 18 | usuario | Sequence |  | CampoTexto | Campo usuario de FormularioPerfil. |
| 19 | codigoEmpleado | Sequence |  | CampoTexto | Campo codigoEmpleado de FormularioPerfil. |
| 20 | codigoDistribuidor | Sequence |  | CampoTexto | Campo codigoDistribuidor de FormularioPerfil. |
| 21 | actualizarTarjeta | Sequence |  | JCheckBox | Campo actualizarTarjeta de FormularioPerfil. |
| 22 | numeroTarjeta | Sequence |  | CampoTexto | Campo numeroTarjeta de FormularioPerfil. |
| 23 | titular | Sequence |  | CampoTexto | Campo titular de FormularioPerfil. |
| 24 | cvv | Sequence |  | CampoClave | Campo cvv de FormularioPerfil. |
| 25 |  | Sequence |  | Componentes | Clase con métodos estáticos. |
| 26 | tipoId | Sequence |  | JComboBox | Campo tipoId de FormularioPerfil (Componentes.combo). |
| 27 | area | Sequence |  | JComboBox | Campo area de FormularioPerfil (Componentes.combo). |
| 28 | nivel | Sequence |  | JComboBox | Campo nivel de FormularioPerfil (Componentes.combo). |
| 29 | plan | Sequence |  | JComboBox | Campo plan de FormularioPerfil (Componentes.combo). |
| 30 | periodo | Sequence |  | JComboBox | Campo periodo de FormularioPerfil (Componentes.combo). |
| 31 | franquicia | Sequence |  | JComboBox | Campo franquicia de FormularioPerfil (Componentes.combo). |
| 32 | mes | Sequence |  | JComboBox | Campo mes de FormularioPerfil (Componentes.combo). |
| 33 | anio | Sequence |  | JComboBox | Campo anio de FormularioPerfil (Componentes.combo). |
| 34 | clave | Sequence |  | CampoClave | Campo clave de FormularioPerfil. |
| 35 | confirmacion | Sequence |  | CampoClave | Campo confirmacion de FormularioPerfil. |
| 36 | f | Sequence |  | FormularioBuilder | Variable local de FormularioPerfil.construir. |
| 37 | panel | Sequence |  | JPanel | Campo panel de FormularioBuilder (GridBagLayout). |
| 38 | venc | Sequence |  | JPanel | Variable local de FormularioPerfil.construir (mes y año). |
| 39 |  | Sequence |  | EncabezadoVista | new EncabezadoVista(...) en CrearPerfilPanel (sin variable). |
| 40 | textos | Sequence |  | JPanel | Variable local del constructor de EncabezadoVista. |
| 41 | volver | Sequence |  | Boton | Botón «← Volver» de EncabezadoVista (variable local). |
| 42 | tarjeta | Sequence |  | PanelTarjeta | Variable local del constructor de CrearPerfilPanel. |
| 43 |  | Sequence |  | PanelDesplazable | new PanelDesplazable(contenido) en Componentes.desplazable. |
| 44 | desplazamiento | Sequence |  | JScrollPane | Campo desplazamiento de CrearPerfilPanel (variable s en Componentes.desplazable). |
| 45 | confirmar | Sequence |  | Boton | Botón «Confirmar» de CrearPerfilPanel (variable local). |
| 46 | cancelar | Sequence |  | Boton | Botón «Cancelar» de CrearPerfilPanel (variable local). |
| 47 | p | Sequence |  | JPanel | Fila de botones que devuelve Componentes.filaBotones (cancelar, confirmar). |

## Fragmentos combinados

- **opt** [modo.esDistribuidor()] — 
- **opt** [modo.esEmpleado()] — 
- **opt** [modo.esDistribuidor()] — 
- **opt** [modo.esCliente()] — 
- **alt** [temporal] | [else] — fila : JPanel y el Boton «Generar» se ejemplifican solo en CREAR_EMPLEADO y CREAR_DISTRIBUIDOR (EMP-002, DIST-002).
- **opt** [modo.esCliente()] — 
- **opt** [modo == Modo.EDICION_CLIENTE] — 
- **loop** [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] — 
- **opt** [alVolver != null] — 
- **loop** [b : botones] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 2 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 3 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 4 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | servicios: ServiciosPresentacion | retorno |  |
| 5 | registro : CrearPerfilPanel | servicios : ServiciosConCasosDeUso | crearPerfil() | Synchronous |  |
| 6 | servicios : ServiciosConCasosDeUso | servicio : CrearPerfilControlador | «create» CrearPerfilControlador(validarRegistroCliente, crearPerfil, verificaciones, nombre -> …) | Synchronous · new |  |
| 7 | servicios : ServiciosConCasosDeUso | registro : CrearPerfilPanel | servicio: PuertoCrearPerfil | retorno |  |
| 8 | registro : CrearPerfilPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 9 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 10 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 11 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | servicios: ServiciosPresentacion | retorno |  |
| 12 | registro : CrearPerfilPanel | servicios : ServiciosConCasosDeUso | catalogos() | Synchronous |  |
| 13 | servicios : ServiciosConCasosDeUso | simulados : ServiciosSimulados | catalogos() | Synchronous |  |
| 14 | simulados : ServiciosSimulados | catalogos : AlmacenSimulado | «create» AlmacenSimulado() | Synchronous · new |  |
| 15 | simulados : ServiciosSimulados | servicios : ServiciosConCasosDeUso | PuertoCatalogos | retorno |  |
| 16 | servicios : ServiciosConCasosDeUso | registro : CrearPerfilPanel | catalogos: PuertoCatalogos | retorno |  |
| 17 | registro : CrearPerfilPanel | formulario : FormularioPerfil | «create» FormularioPerfil(FormularioPerfil.Modo.REGISTRO_CLIENTE, acceso.servicios().catalogos()) | Synchronous · new |  |
| 18 | formulario : FormularioPerfil | identificacion : CampoTexto | «create» CampoTexto("Ej. 1020304050") | Synchronous · new |  |
| 19 | formulario : FormularioPerfil | nombre : CampoTexto | «create» CampoTexto("Nombres y apellidos / razón social") | Synchronous · new |  |
| 20 | formulario : FormularioPerfil | telefono : CampoTexto | «create» CampoTexto("Ej. 3104567890") | Synchronous · new |  |
| 21 | formulario : FormularioPerfil | correo : CampoTexto | «create» CampoTexto("nombre@dominio.com") | Synchronous · new |  |
| 22 | formulario : FormularioPerfil | direccion : CampoTexto | «create» CampoTexto("Calle / Carrera, número") | Synchronous · new |  |
| 23 | formulario : FormularioPerfil | ciudad : CampoTexto | «create» CampoTexto("Ciudad") | Synchronous · new |  |
| 24 | formulario : FormularioPerfil | departamento : CampoTexto | «create» CampoTexto("Departamento") | Synchronous · new |  |
| 25 | formulario : FormularioPerfil | pais : CampoTexto | «create» CampoTexto("País") | Synchronous · new |  |
| 26 | formulario : FormularioPerfil | codigoPostal : CampoTexto | «create» CampoTexto("Código postal") | Synchronous · new |  |
| 27 | formulario : FormularioPerfil | usuario : CampoTexto | «create» CampoTexto("Usuario o nickname") | Synchronous · new |  |
| 28 | formulario : FormularioPerfil | codigoEmpleado : CampoTexto | «create» CampoTexto("EMP-000") | Synchronous · new |  |
| 29 | formulario : FormularioPerfil | codigoDistribuidor : CampoTexto | «create» CampoTexto("DIS-000") | Synchronous · new |  |
| 30 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | «create» JCheckBox("Registrar una nueva tarjeta de crédito como modo de pago") | Synchronous · new |  |
| 31 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | «create» CampoTexto("Número de la tarjeta") | Synchronous · new |  |
| 32 | formulario : FormularioPerfil | titular : CampoTexto | «create» CampoTexto("Como aparece en la tarjeta") | Synchronous · new |  |
| 33 | formulario : FormularioPerfil | cvv : CampoClave | «create» CampoClave("CVV") | Synchronous · new |  |
| 34 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | tiposIdentificacion() | Synchronous |  |
| 35 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<TipoIdentificacion> | retorno |  |
| 36 | formulario : FormularioPerfil | : Componentes | combo(almacen.tiposIdentificacion().toArray(new TipoIdentificacion[0])) | Synchronous |  |
| 37 | : Componentes | tipoId : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 38 | : Componentes | formulario : FormularioPerfil | tipoId: JComboBox<TipoIdentificacion> | retorno |  |
| 39 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | areas() | Synchronous |  |
| 40 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<AreaEmpleado> | retorno |  |
| 41 | formulario : FormularioPerfil | : Componentes | combo(almacen.areas().toArray(new AreaEmpleado[0])) | Synchronous |  |
| 42 | : Componentes | area : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 43 | : Componentes | formulario : FormularioPerfil | area: JComboBox<AreaEmpleado> | retorno |  |
| 44 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | niveles() | Synchronous |  |
| 45 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<NivelSoporte> | retorno |  |
| 46 | formulario : FormularioPerfil | : Componentes | combo(almacen.niveles().toArray(new NivelSoporte[0])) | Synchronous |  |
| 47 | : Componentes | nivel : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 48 | : Componentes | formulario : FormularioPerfil | nivel: JComboBox<NivelSoporte> | retorno |  |
| 49 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | planes() | Synchronous |  |
| 50 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<PlanHosting> | retorno |  |
| 51 | formulario : FormularioPerfil | : Componentes | combo(almacen.planes().toArray(new PlanHosting[0])) | Synchronous |  |
| 52 | : Componentes | plan : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 53 | : Componentes | formulario : FormularioPerfil | plan: JComboBox<PlanHosting> | retorno |  |
| 54 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | periodos() | Synchronous |  |
| 55 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<PeriodoPago> | retorno |  |
| 56 | formulario : FormularioPerfil | : Componentes | combo(almacen.periodos().toArray(new PeriodoPago[0])) | Synchronous |  |
| 57 | : Componentes | periodo : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 58 | : Componentes | formulario : FormularioPerfil | periodo: JComboBox<PeriodoPago> | retorno |  |
| 59 | formulario : FormularioPerfil | catalogos : AlmacenSimulado | franquicias() | Synchronous |  |
| 60 | catalogos : AlmacenSimulado | formulario : FormularioPerfil | List<FranquiciaTarjeta> | retorno |  |
| 61 | formulario : FormularioPerfil | : Componentes | combo(almacen.franquicias().toArray(new FranquiciaTarjeta[0])) | Synchronous |  |
| 62 | : Componentes | franquicia : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 63 | : Componentes | formulario : FormularioPerfil | franquicia: JComboBox<FranquiciaTarjeta> | retorno |  |
| 64 | formulario : FormularioPerfil | : Componentes | combo(meses) | Synchronous |  |
| 65 | : Componentes | mes : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 66 | : Componentes | formulario : FormularioPerfil | mes: JComboBox<Integer> | retorno |  |
| 67 | formulario : FormularioPerfil | : Componentes | combo(anios) | Synchronous |  |
| 68 | : Componentes | anio : JComboBox | «create» JComboBox(valores) | Synchronous · new |  |
| 69 | : Componentes | formulario : FormularioPerfil | anio: JComboBox<Integer> | retorno |  |
| 70 | formulario : FormularioPerfil | clave : CampoClave | «create» CampoClave(claveOpcional ? "Dejar vacío para conservar" : temporal ? "Contraseña temporal" : "Mínimo 8 caracteres") | Synchronous · new |  |
| 71 | formulario : FormularioPerfil | confirmacion : CampoClave | «create» CampoClave("Repita la contraseña") | Synchronous · new |  |
| 72 | formulario : FormularioPerfil | tipoId : JComboBox | setSelectedItem(almacen.tiposIdentificacion().get(1)) | Synchronous | opt [modo.esDistribuidor()] |
| 73 | formulario : FormularioPerfil | formulario : FormularioPerfil | construir(claveOpcional, temporal) | Synchronous |  |
| 74 | formulario : FormularioPerfil | f : FormularioBuilder | «create» FormularioBuilder(2) | Synchronous · new |  |
| 75 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 76 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Datos personales", modo.esDistribuidor() ? "Información de la empresa distribuidora" : null) | Synchronous |  |
| 77 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Tipo de identificación", tipoId) | Synchronous |  |
| 78 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 79 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 80 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio(modo.esDistribuidor() \|\| modo.esCliente() ? "Cédula / NIT" : "Cédula", identificacion) | Synchronous |  |
| 81 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 82 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 83 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Nombre completo", nombre, true) | Synchronous |  |
| 84 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous |  |
| 85 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 86 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("ID empleado", codigoEmpleado) | Synchronous | opt [modo.esEmpleado()] |
| 87 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Rol dentro de la empresa", area) | Synchronous | opt [modo.esEmpleado()] |
| 88 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Nivel de soporte (solo área de soporte)", nivel) | Synchronous | opt [modo.esEmpleado()] |
| 89 | formulario : FormularioPerfil | f : FormularioBuilder | espacioVacio() | Synchronous | opt [modo.esEmpleado()] |
| 90 | formulario : FormularioPerfil | area : JComboBox | addActionListener(e -> actualizarNivel()) | Synchronous | opt [modo.esEmpleado()] |
| 91 | formulario : FormularioPerfil | formulario : FormularioPerfil | actualizarNivel() | Synchronous | opt [modo.esEmpleado()] |
| 92 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("ID distribuidor", codigoDistribuidor) | Synchronous | opt [modo.esDistribuidor()] |
| 93 | formulario : FormularioPerfil | f : FormularioBuilder | espacioVacio() | Synchronous | opt [modo.esDistribuidor()] |
| 94 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Correo electrónico", correo) | Synchronous |  |
| 95 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 96 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 97 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Número de teléfono", telefono) | Synchronous |  |
| 98 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 99 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 100 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Ubicación", "Dirección de facturación del cliente") | Synchronous | opt [modo.esCliente()] |
| 101 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Dirección", direccion, true) | Synchronous | opt [modo.esCliente()] |
| 102 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous | opt [modo.esCliente()] |
| 103 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 104 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Ciudad", ciudad) | Synchronous | opt [modo.esCliente()] |
| 105 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 106 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 107 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Departamento", departamento) | Synchronous | opt [modo.esCliente()] |
| 108 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 109 | formulario : FormularioPerfil | f : FormularioBuilder | campo("País", pais) | Synchronous | opt [modo.esCliente()] |
| 110 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 111 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Código postal", codigoPostal) | Synchronous | opt [modo.esCliente()] |
| 112 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 113 | formulario : FormularioPerfil | pais : CampoTexto | setText("Colombia") | Synchronous | opt [modo.esCliente()] |
| 114 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Credenciales de acceso", temporal ? "…" : claveOpcional ? "…" : null) | Synchronous |  |
| 115 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Usuario / Nickname", usuario) | Synchronous |  |
| 116 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 117 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 118 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Contraseña temporal", fila, 1, true) | Synchronous | alt [temporal] |
| 119 | formulario : FormularioPerfil | f : FormularioBuilder | campo(claveOpcional ? "Nueva contraseña" : "Contraseña", clave, 1, !claveOpcional) | Synchronous | alt [else] |
| 120 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | alt [else] |
| 121 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Confirmar contraseña", confirmacion, 1, !claveOpcional) | Synchronous |  |
| 122 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 123 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Servicio de hosting", "Tipo de paquete a comprar y plan de pago") | Synchronous | opt [modo.esCliente()] |
| 124 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Tipo de paquete", plan) | Synchronous | opt [modo.esCliente()] |
| 125 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 126 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 127 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Plan de pago", periodo) | Synchronous | opt [modo.esCliente()] |
| 128 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 129 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 130 | formulario : FormularioPerfil | plan : JComboBox | addActionListener(e -> actualizarCosto()) | Synchronous | opt [modo.esCliente()] |
| 131 | formulario : FormularioPerfil | periodo : JComboBox | addActionListener(e -> actualizarCosto()) | Synchronous | opt [modo.esCliente()] |
| 132 | formulario : FormularioPerfil | formulario : FormularioPerfil | actualizarCosto() | Synchronous | opt [modo.esCliente()] |
| 133 | formulario : FormularioPerfil | plan : JComboBox | getSelectedItem() | Synchronous | opt [modo.esCliente()] |
| 134 | formulario : FormularioPerfil | periodo : JComboBox | getSelectedItem() | Synchronous | opt [modo.esCliente()] |
| 135 | formulario : FormularioPerfil | f : FormularioBuilder | seccion("Modo de pago", "Tarjeta de crédito VISA, MASTERCARD o DINERS") | Synchronous | opt [modo.esCliente()] |
| 136 | formulario : FormularioPerfil | actualizarTarjeta : JCheckBox | addActionListener(e -> habilitarTarjeta(actualizarTarjeta.isSelected())) | Synchronous | opt [modo.esCliente()] › opt [modo == Modo.EDICION_CLIENTE] |
| 137 | formulario : FormularioPerfil | f : FormularioBuilder | componente(actualizarTarjeta) | Synchronous | opt [modo.esCliente()] › opt [modo == Modo.EDICION_CLIENTE] |
| 138 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Franquicia", franquicia) | Synchronous | opt [modo.esCliente()] |
| 139 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 140 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 141 | formulario : FormularioPerfil | f : FormularioBuilder | obligatorio("Número de tarjeta", numeroTarjeta) | Synchronous | opt [modo.esCliente()] |
| 142 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous | opt [modo.esCliente()] |
| 143 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 144 | formulario : FormularioPerfil | f : FormularioBuilder | campoAncho("Nombre del titular", titular, true) | Synchronous | opt [modo.esCliente()] |
| 145 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, columnas, requerido) | Synchronous | opt [modo.esCliente()] |
| 146 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 147 | formulario : FormularioPerfil | venc : JPanel | «create» JPanel(new java.awt.GridLayout(1, 2, 8, 0)) | Synchronous · new | opt [modo.esCliente()] |
| 148 | formulario : FormularioPerfil | venc : JPanel | add(mes) | Synchronous | opt [modo.esCliente()] |
| 149 | formulario : FormularioPerfil | venc : JPanel | add(anio) | Synchronous | opt [modo.esCliente()] |
| 150 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Vencimiento (mes / año)", venc, 1, true) | Synchronous | opt [modo.esCliente()] |
| 151 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 152 | formulario : FormularioPerfil | f : FormularioBuilder | campo("Código de seguridad", cvv, 1, true) | Synchronous | opt [modo.esCliente()] |
| 153 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous | opt [modo.esCliente()] |
| 154 | formulario : FormularioPerfil | formulario : FormularioPerfil | habilitarTarjeta(modo == Modo.REGISTRO_CLIENTE) | Synchronous | opt [modo.esCliente()] |
| 155 | formulario : FormularioPerfil | franquicia : JComboBox | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 156 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 157 | formulario : FormularioPerfil | titular : CampoTexto | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 158 | formulario : FormularioPerfil | mes : JComboBox | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 159 | formulario : FormularioPerfil | anio : JComboBox | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 160 | formulario : FormularioPerfil | cvv : CampoClave | setEnabled(activo) | Synchronous | opt [modo.esCliente()] › loop [c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}] |
| 161 | formulario : FormularioPerfil | f : FormularioBuilder | construir() | Synchronous |  |
| 162 | f : FormularioBuilder | formulario : FormularioPerfil | panel: JPanel | retorno |  |
| 163 | formulario : FormularioPerfil | formulario : FormularioPerfil | add(f.construir(), BorderLayout.CENTER) | Synchronous |  |
| 164 | registro : CrearPerfilPanel | : EncabezadoVista | «create» EncabezadoVista("Crear perfil de cliente", "ACC-004 · Complete sus datos personales, el paquete de hosting y la tarjeta de crédito.", e -> cancelar()) | Synchronous · new |  |
| 165 | : EncabezadoVista | textos : JPanel | «create» JPanel() | Synchronous · new |  |
| 166 | : EncabezadoVista | volver : Boton | «create» Boton("← Volver", Boton.Variante.FANTASMA, alVolver) | Synchronous · new | opt [alVolver != null] |
| 167 | : EncabezadoVista | textos : JPanel | add(volver) | Synchronous | opt [alVolver != null] |
| 168 | : EncabezadoVista | : EncabezadoVista | add(textos, BorderLayout.CENTER) | Synchronous |  |
| 169 | registro : CrearPerfilPanel | registro : CrearPerfilPanel | add(new EncabezadoVista(…), BorderLayout.NORTH) | Synchronous |  |
| 170 | registro : CrearPerfilPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout()) | Synchronous · new |  |
| 171 | registro : CrearPerfilPanel | tarjeta : PanelTarjeta | add(formulario, BorderLayout.CENTER) | Synchronous |  |
| 172 | registro : CrearPerfilPanel | : Componentes | desplazable(tarjeta) | Synchronous |  |
| 173 | : Componentes | : PanelDesplazable | «create» PanelDesplazable(contenido) | Synchronous · new |  |
| 174 | : PanelDesplazable | : PanelDesplazable | add(contenido, BorderLayout.NORTH) | Synchronous |  |
| 175 | : Componentes | desplazamiento : JScrollPane | «create» JScrollPane(new PanelDesplazable(contenido)) | Synchronous · new |  |
| 176 | : Componentes | registro : CrearPerfilPanel | desplazamiento: JScrollPane | retorno |  |
| 177 | registro : CrearPerfilPanel | registro : CrearPerfilPanel | add(desplazamiento, BorderLayout.CENTER) | Synchronous |  |
| 178 | registro : CrearPerfilPanel | confirmar : Boton | «create» Boton("Confirmar", Boton.Variante.PRIMARIO, e -> confirmar()) | Synchronous · new |  |
| 179 | registro : CrearPerfilPanel | cancelar : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> cancelar()) | Synchronous · new |  |
| 180 | registro : CrearPerfilPanel | : Componentes | filaBotones(FlowLayout.RIGHT, cancelar, confirmar) | Synchronous |  |
| 181 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 182 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 183 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 184 | : Componentes | registro : CrearPerfilPanel | p: JPanel | retorno |  |
| 185 | registro : CrearPerfilPanel | registro : CrearPerfilPanel | add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, confirmar), BorderLayout.SOUTH) | Synchronous |  |
