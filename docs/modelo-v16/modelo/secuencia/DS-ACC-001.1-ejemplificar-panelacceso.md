<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-001.1 Ejemplificar PanelAcceso

- **ID estable:** `DS-ACC-001.1` · **ea_guid:** `{B64C207D-8F1C-4BA6-BA0F-266750251091}`
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

Constructor de PanelAcceso: ejemplifica las cuatro pantallas de acceso (PanelAcceso.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | panelAcceso | Sequence |  | PanelAcceso | Campo panelAcceso de VentanaPrincipal. |
| 2 | contenido | Sequence |  | JPanel | Campo contenido de PanelAcceso (CardLayout tarjetas). |
| 3 | login | Sequence |  | IniciarSesionPanel | Campo login de PanelAcceso. |
| 4 | registro | Sequence |  | CrearPerfilPanel | Campo registro de PanelAcceso. |
| 5 | recuperar | Sequence |  | RecuperarContrasenaPanel | Campo recuperar de PanelAcceso. |
| 6 |  | Sequence |  | InicioAccesoPanel | new InicioAccesoPanel(this): pantalla de opciones de acceso (sin variable en el código). |

## Referencias (ref)

- ACC-001.3 Ejemplificar IniciarSesionPanel
- ACC-001.4 Ejemplificar CrearPerfilPanel
- ACC-001.5 Ejemplificar RecuperarContrasenaPanel
- ACC-001.2 Ejemplificar InicioAccesoPanel

## Fragmentos combinados

_No hay fragmentos._

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | panelAcceso : PanelAcceso | contenido : JPanel | «create» JPanel(tarjetas) | Synchronous · new |  |
| 2 | panelAcceso : PanelAcceso | login : IniciarSesionPanel | «create» IniciarSesionPanel(this) | Synchronous · new |  |
| 3 | panelAcceso : PanelAcceso | registro : CrearPerfilPanel | «create» CrearPerfilPanel(this) | Synchronous · new |  |
| 4 | panelAcceso : PanelAcceso | recuperar : RecuperarContrasenaPanel | «create» RecuperarContrasenaPanel(this) | Synchronous · new |  |
| 5 | panelAcceso : PanelAcceso | : InicioAccesoPanel | «create» InicioAccesoPanel(this) | Synchronous · new |  |
| 6 | panelAcceso : PanelAcceso | contenido : JPanel | add(new InicioAccesoPanel(this), INICIO) | Synchronous |  |
| 7 | panelAcceso : PanelAcceso | contenido : JPanel | add(login, LOGIN) | Synchronous |  |
| 8 | panelAcceso : PanelAcceso | contenido : JPanel | add(registro, REGISTRO) | Synchronous |  |
| 9 | panelAcceso : PanelAcceso | contenido : JPanel | add(recuperar, RECUPERAR) | Synchronous |  |
| 10 | panelAcceso : PanelAcceso | panelAcceso : PanelAcceso | add(contenido, BorderLayout.CENTER) | Synchronous |  |
