<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-002.1 Ejemplificar PanelAplicacion

- **ID estable:** `DS-ACC-002.1` · **ea_guid:** `{AAE2F84C-81AC-49C7-B5CE-E0FE9D83890B}`
- **Caso de uso:** CU-ACC-002 Iniciar Sesion

Constructor de PanelAplicacion: Navegador, barras y vista de inicio (PanelAplicacion.java, Navegador.java, BarraSuperior.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | ventana | Sequence |  | VentanaPrincipal | JFrame principal de la aplicación. |
| 2 | panelAplicacion | Sequence |  | PanelAplicacion | Campo panelAplicacion de VentanaPrincipal. |
| 3 | nav | Sequence |  | Navegador | Campo nav de PanelAplicacion. |
| 4 | contenedor | Sequence |  | JPanel | Campo contenedor de Navegador (CardLayout tarjetas). |
| 5 |  | Sequence |  | BarraLateral | new BarraLateral(nav, this::cerrarSesion) (sin variable). |
| 6 | centro | Sequence |  | JPanel | Variable local del constructor de PanelAplicacion. |
| 7 |  | Sequence |  | BarraSuperior | new BarraSuperior(nav) (sin variable). Solo tiene JLabel e Insignia: sus etiquetas no se dibujan. |
| 8 |  | Sequence |  | Rol | Sesion.rol(): enum Rol de la GUI (usuarioActual.getRol()). |
| 9 |  | Sequence |  | Persona | Sesion.persona(): la persona de la cuenta de la GUI (usuarioActual.getPersona()). |
| 10 |  | Sequence |  | PanelInicio | new PanelInicio(nav) (sin variable). |
| 11 |  | Sequence |  | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 12 | e | Sequence |  | ElementoMenu | Una opción por módulo permitido (variable local del loop). |

## Referencias (ref)

- ACC-002.2 Registrar vistas
- ACC-002.3 Ejemplificar BarraLateral

## Fragmentos combinados

- **loop** [o : oyentes] — Oyentes registrados con nav.alCambiar: el de BarraLateral y el de BarraSuperior.
- **loop** [(m, e) : elementos] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | super(new BorderLayout()) | Synchronous |  |
| 2 | panelAplicacion : PanelAplicacion | ventana : VentanaPrincipal | servicios() | Synchronous |  |
| 3 | ventana : VentanaPrincipal | panelAplicacion : PanelAplicacion | servicios: ServiciosPresentacion | retorno |  |
| 4 | panelAplicacion : PanelAplicacion | nav : Navegador | «create» Navegador(ventana.servicios()) | Synchronous · new |  |
| 5 | nav : Navegador | contenedor : JPanel | «create» JPanel(tarjetas) | Synchronous · new |  |
| 6 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | registrarVistas() | Synchronous |  |
| 7 | panelAplicacion : PanelAplicacion | : BarraLateral | «create» BarraLateral(nav, this::cerrarSesion) | Synchronous · new |  |
| 8 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | add(new BarraLateral(nav, this::cerrarSesion), BorderLayout.WEST) | Synchronous |  |
| 9 | panelAplicacion : PanelAplicacion | centro : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new |  |
| 10 | panelAplicacion : PanelAplicacion | : BarraSuperior | «create» BarraSuperior(nav) | Synchronous · new |  |
| 11 | : BarraSuperior | : BarraSuperior | super(new BorderLayout()) | Synchronous |  |
| 12 | : BarraSuperior | : Sesion | rol() | Synchronous |  |
| 13 | : BarraSuperior | : Rol | getEtiqueta() | Synchronous |  |
| 14 | : BarraSuperior | : Sesion | persona() | Synchronous |  |
| 15 | : BarraSuperior | : Persona | getNombreCompleto() | Synchronous |  |
| 16 | : BarraSuperior | nav : Navegador | alCambiar(v -> { … migas.setText(…) }) | Synchronous |  |
| 17 | panelAplicacion : PanelAplicacion | centro : JPanel | add(new BarraSuperior(nav), BorderLayout.NORTH) | Synchronous |  |
| 18 | panelAplicacion : PanelAplicacion | nav : Navegador | getContenedor() | Synchronous |  |
| 19 | nav : Navegador | panelAplicacion : PanelAplicacion | contenedor: JPanel | retorno |  |
| 20 | panelAplicacion : PanelAplicacion | centro : JPanel | add(nav.getContenedor(), BorderLayout.CENTER) | Synchronous |  |
| 21 | panelAplicacion : PanelAplicacion | panelAplicacion : PanelAplicacion | add(centro, BorderLayout.CENTER) | Synchronous |  |
| 22 | panelAplicacion : PanelAplicacion | nav : Navegador | ir(Rutas.INICIO) | Synchronous |  |
| 23 | nav : Navegador | : PanelInicio | alMostrar() | Synchronous |  |
| 24 | : PanelInicio | : Sesion | rol() | Synchronous |  |
| 25 | : PanelInicio | : Sesion | persona() | Synchronous |  |
| 26 | nav : Navegador | nav : Navegador | tarjetas.show(contenedor, ruta) | Synchronous |  |
| 27 | nav : Navegador | : BarraLateral | marcar(Rutas.moduloDe(v.getRuta())) | Synchronous | loop [o : oyentes] |
| 28 | : BarraLateral | e : ElementoMenu | setActivo(m == activo) | Synchronous | loop [o : oyentes] › loop [(m, e) : elementos] |
| 29 | nav : Navegador | : BarraSuperior | migas.setText(…) | Synchronous | loop [o : oyentes] |
