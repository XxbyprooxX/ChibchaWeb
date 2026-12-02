<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-002.3 Ejemplificar BarraLateral

- **ID estable:** `DS-ACC-002.3` · **ea_guid:** `{230C5E75-706A-48EF-A07B-CF62DCF7986C}`
- **Caso de uso:** CU-ACC-002 Iniciar Sesion

Constructor de BarraLateral: menú de módulos y botón «Cerrar sesión» (BarraLateral.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 |  | Sequence |  | BarraLateral | new BarraLateral(nav, this::cerrarSesion) (sin variable). |
| 2 |  | Sequence |  | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 3 | nav | Sequence |  | Navegador | Campo nav de PanelAplicacion. |
| 4 | arriba | Sequence |  | JPanel | Variable local del constructor (BoxLayout vertical). |
| 5 | e | Sequence |  | ElementoMenu | Una opción por módulo permitido (variable local del loop). |
| 6 | abajo | Sequence |  | JPanel | Variable local del constructor. |
| 7 | salir | Sequence |  | JButton | Botón «Cerrar sesión» (variable local). |
| 8 |  | Sequence |  | Persona | Sesion.persona(): la persona de la cuenta de la GUI (usuarioActual.getPersona()). |
| 9 | u | Sequence |  | Usuario | Cuenta de la GUI simulada (almacen.usuarios); la que coincide es la que abre la sesión de la GUI. |
| 10 |  | Sequence |  | Rol | Sesion.rol(): enum Rol de la GUI (usuarioActual.getRol()). |

## Fragmentos combinados

- **loop** [m : Modulo.values()] — 
- **opt** [Sesion.permite(m)] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | : BarraLateral | : BarraLateral | super(new BorderLayout()) | Synchronous |  |
| 2 | : BarraLateral | arriba : JPanel | «create» JPanel() | Synchronous · new |  |
| 3 | : BarraLateral | : Sesion | permite(m) | Synchronous | loop [m : Modulo.values()] |
| 4 | : Sesion | : BarraLateral | boolean | retorno | loop [m : Modulo.values()] |
| 5 | : BarraLateral | e : ElementoMenu | «create» ElementoMenu(m, () -> nav.ir(Rutas.rutaDe(m))) | Synchronous · new | loop [m : Modulo.values()] › opt [Sesion.permite(m)] |
| 6 | : BarraLateral | arriba : JPanel | add(e) | Synchronous | loop [m : Modulo.values()] › opt [Sesion.permite(m)] |
| 7 | : BarraLateral | : BarraLateral | add(arriba, BorderLayout.NORTH) | Synchronous |  |
| 8 | : BarraLateral | abajo : JPanel | «create» JPanel(new BorderLayout(0, 10)) | Synchronous · new |  |
| 9 | : BarraLateral | : Sesion | persona() | Synchronous |  |
| 10 | : BarraLateral | : Persona | getNombreCompleto() | Synchronous |  |
| 11 | : BarraLateral | : Sesion | usuario() | Synchronous |  |
| 12 | : BarraLateral | u : Usuario | getNombreUsuario() | Synchronous |  |
| 13 | : BarraLateral | : Sesion | rol() | Synchronous |  |
| 14 | : BarraLateral | : Rol | getEtiqueta() | Synchronous |  |
| 15 | : BarraLateral | salir : JButton | «create» JButton("Cerrar sesión") | Synchronous · new |  |
| 16 | : BarraLateral | salir : JButton | addActionListener(e -> alCerrarSesion.run()) | Synchronous |  |
| 17 | : BarraLateral | abajo : JPanel | add(salir, BorderLayout.SOUTH) | Synchronous |  |
| 18 | : BarraLateral | : BarraLateral | add(abajo, BorderLayout.SOUTH) | Synchronous |  |
| 19 | : BarraLateral | nav : Navegador | alCambiar(v -> marcar(Rutas.moduloDe(v.getRuta()))) | Synchronous |  |
