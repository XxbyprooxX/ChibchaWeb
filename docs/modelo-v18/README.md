# Modelo v18: diagramas de secuencia básicos (2026-12-06)

`docs/modelo/fuente/Nuevo_Modelado_and-CL_06_12_2026_v18.qea` es la v17 con los 7 diagramas de secuencia rehechos
como DS básicos (ADR-009). Nada más cambia.

```
python scripts/generar_ds_basicos.py docs/modelo/fuente/Nuevo_Modelado_and-CL_05_12_2026_v17.qea docs/modelo/fuente/Nuevo_Modelado_and-CL_06_12_2026_v18.qea
```

| DS | Líneas de vida | Mensajes | Fragmentos | Vista previa |
|---|---|---|---|---|
| DS-ACC-001 Cargar Interfaz | Usuario, App, VentanaPrincipal, CargarInterfazControlador, ServicioCargarInterfaz, IRepositorioParametros, IRepositorioRoles | 15 | Región interrumpible | [png](previsualizacion/DS-ACC-001-Cargar-Interfaz.png) |
| DS-ACC-002 Iniciar Sesion | Usuario, IniciarSesionPanel, IniciarSesionControlador, ServicioIniciarSesion, IRepositorioUsuarios, cuenta:Usuario, VentanaPrincipal | 16 | — | [png](previsualizacion/DS-ACC-002-Iniciar-Sesion.png) |
| DS-ACC-003 Recuperar Contraseña | Usuario, RecuperarContrasenaPanel, RecuperarContrasenaControlador, ServicioRecuperarContrasena, IRepositorioUsuarios, cuenta:Usuario, INotificador | 24 | — | [png](previsualizacion/DS-ACC-003-Recuperar-Contrasena.png) |
| DS-ACC-004 Crear Perfil | Usuario, CrearPerfilPanel, VerificacionCorreoDialog, CrearPerfilControlador, ServicioCrearPerfil, ServicioValidarDatos, IRepositorioPersonas, IAlmacenContingencia | 20 | Región interrumpible + opt [catch] (contingencia) | [png](previsualizacion/DS-ACC-004-Crear-Perfil.png) |
| DS-ACC-005 Validar Datos | ValidarDatosControlador, ServicioValidarDatos, IRepositorioPersonas, IRepositorioUsuarios, tarjeta:TarjetaCredito, IPasarelaPago | 11 | opt [cliente con tarjeta] | [png](previsualizacion/DS-ACC-005-Validar-Datos.png) |
| DS-ACC-006 Realizar Autenticación en Dos Pasos | Usuario, VerificacionCorreoDialog, VerificacionCorreoControlador, ServicioAutenticacionEnDosPasos, cuenta:Usuario, token:TokenSeguridad, INotificador | 23 | — | [png](previsualizacion/DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.png) |
| DS-CLI-002 Modificar Perfil Cliente | Cliente, ModificarPerfilClientePanel, ModificarPerfilClienteControlador, ServicioModificarPerfilCliente, IRepositorioUsuarios, IRepositorioPersonas, ServicioValidarDatos | 17 | — | [png](previsualizacion/DS-CLI-002-Modificar-Perfil-Cliente.png) |

Las vistas previas son un dibujo aproximado hecho desde el .qea (no son capturas de EA). Al abrir el .qea, EA
recalcula la posición de los mensajes y las activaciones.
