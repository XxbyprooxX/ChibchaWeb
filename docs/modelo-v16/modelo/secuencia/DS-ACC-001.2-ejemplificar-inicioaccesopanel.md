<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-001.2 Ejemplificar InicioAccesoPanel

- **ID estable:** `DS-ACC-001.2` · **ea_guid:** `{3509FD1E-5C2E-459D-8A47-14CA10DBD24F}`
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

Constructor de InicioAccesoPanel: opciones de acceso (InicioAccesoPanel.java, MarcoAcceso.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 |  | Sequence |  | InicioAccesoPanel | new InicioAccesoPanel(this): pantalla de opciones de acceso (sin variable en el código). |
| 2 | tarjeta | Sequence |  | PanelTarjeta | Campo tarjeta de MarcoAcceso (clase anónima de PanelTarjeta). |
| 3 | cuerpo | Sequence |  | JPanel | Variable local del constructor. |
| 4 | ingresar | Sequence |  | Boton | Botón «Iniciar sesión» de InicioAccesoPanel (variable local). |
| 5 | crear | Sequence |  | Boton | Botón «Crear perfil de cliente» de InicioAccesoPanel (variable local). |
| 6 | recuperar | Sequence |  | Boton | Botón «¿Olvidó su contraseña? Recuperarla» de InicioAccesoPanel (variable local). |

## Fragmentos combinados

- **loop** [b : new Boton[]{ingresar, crear, recuperar}] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | : InicioAccesoPanel | : InicioAccesoPanel | MarcoAcceso("ACC-001 · BIENVENIDO", "Acceso a ChibchaWeb", "Ingrese con su cuenta, cree un perfil de cliente nuevo o recupere su contraseña.", 460) | Synchronous |  |
| 2 | : InicioAccesoPanel | tarjeta : PanelTarjeta | «create» PanelTarjeta(new BorderLayout(0, 18)) | Synchronous · new |  |
| 3 | : InicioAccesoPanel | : InicioAccesoPanel | add(tarjeta) | Synchronous |  |
| 4 | : InicioAccesoPanel | cuerpo : JPanel | «create» JPanel() | Synchronous · new |  |
| 5 | : InicioAccesoPanel | ingresar : Boton | «create» Boton("Iniciar sesión", Boton.Variante.PRIMARIO, e -> acceso.mostrar(PanelAcceso.LOGIN)) | Synchronous · new |  |
| 6 | : InicioAccesoPanel | crear : Boton | «create» Boton("Crear perfil de cliente", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.REGISTRO)) | Synchronous · new |  |
| 7 | : InicioAccesoPanel | recuperar : Boton | «create» Boton("¿Olvidó su contraseña? Recuperarla", Boton.Variante.FANTASMA, e -> acceso.mostrar(PanelAcceso.RECUPERAR)) | Synchronous · new |  |
| 8 | : InicioAccesoPanel | cuerpo : JPanel | add(ingresar) | Synchronous | loop [b : new Boton[]{ingresar, crear, recuperar}] |
| 9 | : InicioAccesoPanel | cuerpo : JPanel | add(crear) | Synchronous | loop [b : new Boton[]{ingresar, crear, recuperar}] |
| 10 | : InicioAccesoPanel | cuerpo : JPanel | add(recuperar) | Synchronous | loop [b : new Boton[]{ingresar, crear, recuperar}] |
| 11 | : InicioAccesoPanel | : InicioAccesoPanel | setCuerpo(cuerpo) | Synchronous |  |
| 12 | : InicioAccesoPanel | tarjeta : PanelTarjeta | add(cuerpo, BorderLayout.CENTER) | Synchronous |  |
