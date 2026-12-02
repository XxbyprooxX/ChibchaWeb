<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-002.4 Ejemplificar PanelInicio

- **ID estable:** `DS-ACC-002.4` · **ea_guid:** `{ED2C0D52-50C3-498D-9F9A-524C9AB955A0}`
- **Caso de uso:** CU-ACC-002 Iniciar Sesion

Constructor de PanelInicio: accesos rápidos a los módulos habilitados (PanelInicio.java, Vista.java, MenuOpciones.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 |  | Sequence |  | PanelInicio | new PanelInicio(nav) (sin variable). |
| 2 | contenido | Sequence |  | JPanel | Campo contenido de Vista (BorderLayout). |
| 3 | encabezado | Sequence |  | EncabezadoVista | Campo encabezado de Vista. rutaPadre == null: sin botón «Volver». |
| 4 | nav | Sequence |  | Navegador | Campo nav de PanelAplicacion. |
| 5 | servicios | Sequence |  | ServiciosConCasosDeUso | ServiciosPresentacion servicios: lo devuelve App.componerServicios(). |
| 6 | simulados | Sequence |  | ServiciosSimulados | new ServiciosSimulados(), primer argumento de ServiciosConCasosDeUso. |
| 7 | almacen | Sequence |  | AlmacenSimulado | Campo almacen (PuertoResumen) de PanelInicio: ServiciosSimulados.resumen() devuelve new AlmacenSimulado(). |
| 8 |  | Sequence |  | Sesion | controlador.simulado.servicio.Sesion: sesión de la GUI (métodos estáticos). |
| 9 |  | Sequence |  | Persona | Sesion.persona(): la persona de la cuenta de la GUI (usuarioActual.getPersona()). |
| 10 | cuerpo | Sequence |  | JPanel | Variable local del constructor. |
| 11 | accesos | Sequence |  | JPanel | Variable local del constructor. |
| 12 | menu | Sequence |  | MenuOpciones | Variable local del constructor (3 columnas). |
| 13 |  | Sequence |  | Tile | new Tile(…) en MenuOpciones.agregar: uno por módulo. |
| 14 |  | Sequence |  | Componentes | Clase con métodos estáticos. |
| 15 |  | Sequence |  | PanelDesplazable | new PanelDesplazable(contenido) en Componentes.desplazable. |
| 16 | s | Sequence |  | JScrollPane | Variable s de Componentes.desplazable. |

## Fragmentos combinados

- **loop** [m : Modulo.values()] — 
- **opt** [m != Modulo.INICIO && Sesion.permite(m)] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | : PanelInicio | : PanelInicio | Vista(nav, "Inicio", "", null) | Synchronous |  |
| 2 | : PanelInicio | contenido : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new |  |
| 3 | : PanelInicio | encabezado : EncabezadoVista | «create» EncabezadoVista(titulo, descripcion, rutaPadre == null ? null : e -> volver()) | Synchronous · new |  |
| 4 | : PanelInicio | : PanelInicio | add(encabezado, BorderLayout.NORTH) | Synchronous |  |
| 5 | : PanelInicio | : PanelInicio | add(contenido, BorderLayout.CENTER) | Synchronous |  |
| 6 | : PanelInicio | nav : Navegador | servicios() | Synchronous |  |
| 7 | nav : Navegador | : PanelInicio | servicios: ServiciosPresentacion | retorno |  |
| 8 | : PanelInicio | servicios : ServiciosConCasosDeUso | resumen() | Synchronous |  |
| 9 | servicios : ServiciosConCasosDeUso | simulados : ServiciosSimulados | resumen() | Synchronous |  |
| 10 | simulados : ServiciosSimulados | almacen : AlmacenSimulado | «create» AlmacenSimulado() | Synchronous · new |  |
| 11 | simulados : ServiciosSimulados | servicios : ServiciosConCasosDeUso | PuertoResumen | retorno |  |
| 12 | servicios : ServiciosConCasosDeUso | : PanelInicio | almacen: PuertoResumen | retorno |  |
| 13 | : PanelInicio | : PanelInicio | getEncabezado() | Synchronous |  |
| 14 | : PanelInicio | : Sesion | persona() | Synchronous |  |
| 15 | : PanelInicio | : Persona | getNombreCompleto() | Synchronous |  |
| 16 | : PanelInicio | encabezado : EncabezadoVista | setDescripcion("Bienvenido(a), " + Sesion.persona().getNombreCompleto() + ". Estos son los módulos habilitados para su perfil.") | Synchronous |  |
| 17 | : PanelInicio | cuerpo : JPanel | «create» JPanel(new BorderLayout(0, 24)) | Synchronous · new |  |
| 18 | : PanelInicio | accesos : JPanel | «create» JPanel(new BorderLayout()) | Synchronous · new |  |
| 19 | : PanelInicio | menu : MenuOpciones | «create» MenuOpciones(3) | Synchronous · new |  |
| 20 | : PanelInicio | : Sesion | permite(m) | Synchronous | loop [m : Modulo.values()] |
| 21 | : PanelInicio | menu : MenuOpciones | agregar(m.getSigla(), m.getTitulo(), m.getDescripcion(), "MÓDULO", () -> nav.ir(Rutas.rutaDe(m))) | Synchronous | loop [m : Modulo.values()] › opt [m != Modulo.INICIO && Sesion.permite(m)] |
| 22 | menu : MenuOpciones | : Tile | «create» Tile(sigla, titulo, descripcion, codigoCasoUso, color, accion) | Synchronous · new | loop [m : Modulo.values()] › opt [m != Modulo.INICIO && Sesion.permite(m)] |
| 23 | menu : MenuOpciones | menu : MenuOpciones | add(new Tile(…)) | Synchronous | loop [m : Modulo.values()] › opt [m != Modulo.INICIO && Sesion.permite(m)] |
| 24 | : PanelInicio | accesos : JPanel | add(menu, BorderLayout.CENTER) | Synchronous |  |
| 25 | : PanelInicio | cuerpo : JPanel | add(accesos, BorderLayout.CENTER) | Synchronous |  |
| 26 | : PanelInicio | : Componentes | desplazable(cuerpo) | Synchronous |  |
| 27 | : Componentes | : PanelDesplazable | «create» PanelDesplazable(contenido) | Synchronous · new |  |
| 28 | : PanelDesplazable | : PanelDesplazable | add(contenido, BorderLayout.NORTH) | Synchronous |  |
| 29 | : Componentes | s : JScrollPane | «create» JScrollPane(new PanelDesplazable(contenido)) | Synchronous · new |  |
| 30 | : Componentes | : PanelInicio | s: JScrollPane | retorno |  |
| 31 | : PanelInicio | : PanelInicio | getContenido() | Synchronous |  |
| 32 | : PanelInicio | contenido : JPanel | add(Componentes.desplazable(cuerpo), BorderLayout.CENTER) | Synchronous |  |
