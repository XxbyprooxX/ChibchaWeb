<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-001.5 Ejemplificar RecuperarContrasenaPanel

- **ID estable:** `DS-ACC-001.5` · **ea_guid:** `{7FA21536-9533-4220-AEF0-0566DDE4C31A}`
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

Constructor de RecuperarContrasenaPanel (RecuperarContrasenaPanel.java, MarcoAcceso.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | recuperar | Sequence |  | RecuperarContrasenaPanel | Campo recuperar de PanelAcceso. |
| 2 | tarjeta | Sequence |  | PanelTarjeta | Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta). |
| 3 | contenedor | Sequence |  | JPanel | Campo contenedor de RecuperarContrasenaPanel (CardLayout pasos). |
| 4 | cuenta | Sequence |  | CampoTexto | Campo cuenta de RecuperarContrasenaPanel. |
| 5 | nueva | Sequence |  | CampoClave | Campo nueva de RecuperarContrasenaPanel. |
| 6 | confirmar | Sequence |  | CampoClave | Campo confirmar de RecuperarContrasenaPanel. |
| 7 | panelAcceso | Sequence |  | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 8 | ventana | Sequence |  | VentanaPrincipal | JFrame principal de la aplicación. |
| 9 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 10 | servicio | Sequence |  | RecuperarContrasenaControlador | Campo servicio (PuertoRecuperarContrasena); lo ejemplifica el Supplier recuperarContrasena de App.componerServicios. |
| 11 |  | Sequence |  | Componentes | Clase con métodos estáticos. |
| 12 | p | Sequence |  | JPanel | Variable local de pasoSolicitar(). |
| 13 | f | Sequence |  | FormularioBuilder | Variable local de pasoSolicitar(). |
| 14 | panel | Sequence |  | JPanel | Campo panel de FormularioBuilder. |
| 15 |  | Sequence |  | Boton | new Boton("Cancelar", …) en pasoSolicitar() (sin variable). |
| 16 |  | Sequence |  | Boton | new Boton("Enviar", …) en pasoSolicitar() (sin variable). |
| 17 | p | Sequence |  | JPanel | Fila de botones de Componentes.filaBotones en pasoSolicitar(). |
| 18 | p | Sequence |  | JPanel | Variable local de pasoEnlace(). |
| 19 |  | Sequence |  | Boton | new Boton("Cancelar", …) en pasoEnlace() (sin variable). |
| 20 |  | Sequence |  | Boton | new Boton("Abrir enlace de recuperación", …) en pasoEnlace() (sin variable). |
| 21 | p | Sequence |  | JPanel | Fila de botones de Componentes.filaBotones en pasoEnlace(). |
| 22 | p | Sequence |  | JPanel | Variable local de pasoNueva(). |
| 23 | f | Sequence |  | FormularioBuilder | Variable local de pasoNueva(). |
| 24 | panel | Sequence |  | JPanel | Campo panel de FormularioBuilder. |
| 25 |  | Sequence |  | Boton | new Boton("Cancelar", …) en pasoNueva() (sin variable). |
| 26 |  | Sequence |  | Boton | new Boton("Guardar", …) en pasoNueva() (sin variable). |
| 27 | p | Sequence |  | JPanel | Fila de botones de Componentes.filaBotones en pasoNueva(). |
| 28 | cuerpo | Sequence |  | JPanel | Variable local del constructor. |

## Fragmentos combinados

- **loop** [b : botones] — 
- **loop** [b : botones] — 
- **loop** [b : botones] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | MarcoAcceso("ACC-003 · RECUPERAR CONTRASEÑA", "Recupere el acceso a su cuenta", "Le enviaremos un enlace al correo registrado para definir una nueva contraseña.", 480) | Synchronous |  |
| 2 | recuperar : RecuperarContrasenaPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout(0, 18)) | Synchronous · new |  |
| 3 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | add(tarjeta) | Synchronous |  |
| 4 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | «create» JPanel(pasos) | Synchronous · new |  |
| 5 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | «create» CampoTexto("Correo o usuario registrado") | Synchronous · new |  |
| 6 | recuperar : RecuperarContrasenaPanel | nueva : CampoClave | «create» CampoClave("Nueva contraseña") | Synchronous · new |  |
| 7 | recuperar : RecuperarContrasenaPanel | confirmar : CampoClave | «create» CampoClave("Confirmar nueva contraseña") | Synchronous · new |  |
| 8 | recuperar : RecuperarContrasenaPanel | panelAcceso : PanelAcceso | servicios() | Synchronous |  |
| 9 | panelAcceso : PanelAcceso | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 10 | ventana : VentanaPrincipal | panelAcceso : PanelAcceso | servicios: ServiciosPresentacion | retorno |  |
| 11 | panelAcceso : PanelAcceso | recuperar : RecuperarContrasenaPanel | servicios: ServiciosPresentacion | retorno |  |
| 12 | recuperar : RecuperarContrasenaPanel | servicios : ServiciosConCasosDeUso | recuperarContrasena() | Synchronous |  |
| 13 | servicios : ServiciosConCasosDeUso | servicio : RecuperarContrasenaControlador | «create» RecuperarContrasenaControlador(solicitarRecuperacion, restablecerCredencial, bandeja) | Synchronous · new |  |
| 14 | servicios : ServiciosConCasosDeUso | recuperar : RecuperarContrasenaPanel | servicio: PuertoRecuperarContrasena | retorno |  |
| 15 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasoSolicitar() | Synchronous |  |
| 16 | recuperar : RecuperarContrasenaPanel | p : JPanel | «create» JPanel(new BorderLayout(0, 12)) | Synchronous · new |  |
| 17 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | «create» FormularioBuilder(1) | Synchronous · new |  |
| 18 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 19 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | obligatorio("Correo o usuario registrado", cuenta) | Synchronous |  |
| 20 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 21 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 22 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | construir() | Synchronous |  |
| 23 | f : FormularioBuilder | recuperar : RecuperarContrasenaPanel | panel: JPanel | retorno |  |
| 24 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(f.construir(), BorderLayout.CENTER) | Synchronous |  |
| 25 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 26 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Enviar", Boton.Variante.PRIMARIO, e -> enviar()) | Synchronous · new |  |
| 27 | recuperar : RecuperarContrasenaPanel | : Componentes | filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", …), new Boton("Enviar", …)) | Synchronous |  |
| 28 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 29 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 30 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 31 | : Componentes | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 32 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 33 | recuperar : RecuperarContrasenaPanel | cuenta : CampoTexto | addActionListener(e -> enviar()) | Synchronous |  |
| 34 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 35 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | add(pasoSolicitar(), PASO_SOLICITAR) | Synchronous |  |
| 36 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasoEnlace() | Synchronous |  |
| 37 | recuperar : RecuperarContrasenaPanel | p : JPanel | «create» JPanel(new BorderLayout(0, 14)) | Synchronous · new |  |
| 38 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 39 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Abrir enlace de recuperación", Boton.Variante.PRIMARIO, e -> { nueva.setText("")) | Synchronous · new |  |
| 40 | recuperar : RecuperarContrasenaPanel | : Componentes | filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", …), new Boton("Abrir enlace de recuperación", …)) | Synchronous |  |
| 41 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 42 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 43 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 44 | : Componentes | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 45 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 46 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 47 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | add(pasoEnlace(), PASO_ENLACE) | Synchronous |  |
| 48 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | pasoNueva() | Synchronous |  |
| 49 | recuperar : RecuperarContrasenaPanel | p : JPanel | «create» JPanel(new BorderLayout(0, 12)) | Synchronous · new |  |
| 50 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | «create» FormularioBuilder(1) | Synchronous · new |  |
| 51 | f : FormularioBuilder | panel : JPanel | «create» JPanel(new GridBagLayout()) | Synchronous · new |  |
| 52 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | obligatorio("Nueva contraseña", nueva) | Synchronous |  |
| 53 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 54 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 55 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | obligatorio("Confirmar nueva contraseña", confirmar) | Synchronous |  |
| 56 | f : FormularioBuilder | f : FormularioBuilder | campo(etiqueta, componente, 1, true) | Synchronous |  |
| 57 | f : FormularioBuilder | panel : JPanel | add(componente, c) | Synchronous |  |
| 58 | recuperar : RecuperarContrasenaPanel | f : FormularioBuilder | construir() | Synchronous |  |
| 59 | f : FormularioBuilder | recuperar : RecuperarContrasenaPanel | panel: JPanel | retorno |  |
| 60 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(f.construir(), BorderLayout.CENTER) | Synchronous |  |
| 61 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)) | Synchronous · new |  |
| 62 | recuperar : RecuperarContrasenaPanel | : Boton | «create» Boton("Guardar", Boton.Variante.PRIMARIO, e -> guardar()) | Synchronous · new |  |
| 63 | recuperar : RecuperarContrasenaPanel | : Componentes | filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", …), new Boton("Guardar", …)) | Synchronous |  |
| 64 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 65 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 66 | : Componentes | p : JPanel | add(b) | Synchronous | loop [b : botones] |
| 67 | : Componentes | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 68 | recuperar : RecuperarContrasenaPanel | p : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 69 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | p: JPanel | retorno |  |
| 70 | recuperar : RecuperarContrasenaPanel | contenedor : JPanel | add(pasoNueva(), PASO_NUEVA) | Synchronous |  |
| 71 | recuperar : RecuperarContrasenaPanel | cuerpo : JPanel | «create» JPanel(new BorderLayout(0, 16)) | Synchronous · new |  |
| 72 | recuperar : RecuperarContrasenaPanel | cuerpo : JPanel | add(contenedor, BorderLayout.CENTER) | Synchronous |  |
| 73 | recuperar : RecuperarContrasenaPanel | recuperar : RecuperarContrasenaPanel | setCuerpo(cuerpo) | Synchronous |  |
| 74 | recuperar : RecuperarContrasenaPanel | tarjeta : PanelTarjeta | add(cuerpo, BorderLayout.CENTER) | Synchronous |  |
