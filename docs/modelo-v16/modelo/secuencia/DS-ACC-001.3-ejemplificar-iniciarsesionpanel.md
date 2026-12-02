<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-001.3 Ejemplificar IniciarSesionPanel

- **ID estable:** `DS-ACC-001.3` · **ea_guid:** `{C181F892-EFCB-4412-AE27-7A0F2BDD05DB}`
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

Constructor de IniciarSesionPanel (IniciarSesionPanel.java, MarcoAcceso.java, FormularioBuilder.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | login | Sequence |  | IniciarSesionPanel | Campo login de PanelAcceso. |
| 2 | tarjeta | Sequence |  | PanelTarjeta | Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta). |
| 3 | usuario | Sequence |  | CampoTexto | Campo usuario de IniciarSesionPanel. |
| 4 | clave | Sequence |  | CampoClave | Campo clave de IniciarSesionPanel. |
| 5 | mostrar | Sequence |  | JCheckBox | Campo mostrar de IniciarSesionPanel. |
| 6 | panelAcceso | Sequence |  | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 7 | ventana | Sequence |  | VentanaPrincipal | JFrame principal de la aplicación. |
| 8 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 9 | f | Sequence |  | FormularioBuilder | Variable local del constructor de IniciarSesionPanel. |
| 10 | panel | Sequence |  | JPanel | Campo panel de FormularioBuilder (GridBagLayout). |
| 11 | ingresar | Sequence |  | Boton | Botón «Ingresar» de IniciarSesionPanel (variable local). |
| 12 | cancelar | Sequence |  | Boton | Botón «Cancelar» de IniciarSesionPanel (variable local). |
| 13 | olvido | Sequence |  | Boton | Botón «¿Olvidó su contraseña?» de IniciarSesionPanel (variable local). |
| 14 | pie | Sequence |  | JPanel | Variable local del constructor. |
| 15 |  | Sequence |  | Componentes | Clase con métodos estáticos. |
| 16 | p | Sequence |  | JPanel | Fila de botones que devuelve Componentes.filaBotones (cancelar, ingresar). |

## Fragmentos combinados

- **loop** [b : botones] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | login : IniciarSesionPanel | login : IniciarSesionPanel | MarcoAcceso("ACC-002 · INICIAR SESIÓN", "Ingrese a su cuenta", "Use su usuario (o correo) y contraseña. Tras 5 intentos fallidos la cuenta se bloquea.", 440) | Synchronous |  |
| 2 | login : IniciarSesionPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout(0, 18)) | Synchronous · new |  |
| 3 | login : IniciarSesionPanel | login : IniciarSesionPanel | add(tarjeta) | Synchronous |  |
| 4 | login : IniciarSesionPanel | usuario : CampoTexto | «create» CampoTexto("Usuario o correo electrónico") | Synchronous · new |  |
| 5 | login : IniciarSesionPanel | clave : CampoClave | «create» CampoClave("Contraseña") | Synchronous · new |  |
| 6 | login : IniciarSesionPanel | mostrar : JCheckBox | «create» JCheckBox("Mostrar contraseña") | Synchronous · new |  |
| 7 | login : IniciarSesionPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 8 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 9 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 10 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | servicios: ServiciosPresentacion | retorno |  |
| 11 | login : IniciarSesionPanel | servicios : ServiciosConCasosDeUso | iniciarSesion() | Synchronous |  |
| 12 | servicios : ServiciosConCasosDeUso | login : IniciarSesionPanel | servicio: PuertoIniciarSesion | retorno |  |
| 13 | login : IniciarSesionPanel | mostrar : JCheckBox | addActionListener(e -> clave.mostrar(mostrar.isSelected())) | Synchronous |  |
| 14 | login : IniciarSesionPanel | f : FormularioBuilder | «create» FormularioBuilder(1) | Synchronous · new |  |
| 15 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 16 | login : IniciarSesionPanel | f : FormularioBuilder | obligatorio("Usuario", usuario) | Synchronous |  |
| 17 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 18 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 19 | login : IniciarSesionPanel | f : FormularioBuilder | obligatorio("Contraseña", clave) | Synchronous |  |
| 20 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 21 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 22 | login : IniciarSesionPanel | f : FormularioBuilder | componente(mostrar) | Synchronous |  |
| 23 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 24 | login : IniciarSesionPanel | f : FormularioBuilder | construir() | Synchronous |  |
| 25 | f : FormularioBuilder | login : IniciarSesionPanel | panel: JPanel | retorno |  |
| 26 | login : IniciarSesionPanel | login : IniciarSesionPanel | setCuerpo(f.construir()) | Synchronous |  |
| 27 | login : IniciarSesionPanel | tarjeta : PanelTarjeta | add(cuerpo, BorderLayout.CENTER) | Synchronous |  |
| 28 | login : IniciarSesionPanel | ingresar : Boton | «create» Boton("Ingresar", Boton.Variante.PRIMARIO, e -> ingresar()) | Synchronous · new |  |
| 29 | login : IniciarSesionPanel | cancelar : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 30 | login : IniciarSesionPanel | olvido : Boton | «create» Boton("¿Olvidó su contraseña?", Boton.Variante.FANTASMA, e -> acceso.mostrar(PanelAcceso.RECUPERAR)) | Synchronous · new |  |
| 31 | login : IniciarSesionPanel | pie : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new |  |
| 32 | login : IniciarSesionPanel | pie : JPanel | add(olvido, BorderLayout.WEST) | Synchronous |  |
| 33 | login : IniciarSesionPanel | : Componentes | filaBotones(FlowLayout.RIGHT, cancelar, ingresar) | Synchronous |  |
| 34 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 35 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 36 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 37 | : Componentes | login : IniciarSesionPanel | p: JPanel | retorno |  |
| 38 | login : IniciarSesionPanel | pie : JPanel | add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, ingresar), BorderLayout.EAST) | Synchronous |  |
| 39 | login : IniciarSesionPanel | login : IniciarSesionPanel | setPie(pie) | Synchronous |  |
| 40 | login : IniciarSesionPanel | tarjeta : PanelTarjeta | add(pie, BorderLayout.SOUTH) | Synchronous |  |
| 41 | login : IniciarSesionPanel | clave : CampoClave | addActionListener(e -> ingresar()) | Synchronous |  |
| 42 | login : IniciarSesionPanel | usuario : CampoTexto | addActionListener(e -> clave.requestFocusInWindow()) | Synchronous |  |
