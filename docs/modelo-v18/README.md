# Modelo v18: diagramas de secuencia básicos (2026-12-06)

`docs/modelo/fuente/Nuevo_Modelado_and-CL_06_12_2026_v18.qea` es la v17 con los 7 diagramas de secuencia rehechos
como DS básicos (ADR-009). Nada más cambia.

```
python scripts/generar_ds_basicos.py docs/modelo/fuente/Nuevo_Modelado_and-CL_05_12_2026_v17.qea docs/modelo/fuente/Nuevo_Modelado_and-CL_06_12_2026_v18.qea
```

| DS | Líneas de vida | Mensajes | Fragmentos y ref | Vista previa |
|---|---|---|---|---|
| DS-ACC-001 Cargar Interfaz | Usuario, App, VentanaPrincipal, CargarInterfazControlador, ServicioCargarInterfaz, IRepositorioParametros, IRepositorioRoles | 26 | opt [Sesion.activa()] con ref ACC-002 (Gates), Región interrumpible, alt (2 catch), alt (resultado), opt | [png](previsualizacion/DS-ACC-001-Cargar-Interfaz.png) |
| DS-ACC-002 Iniciar Sesion | Usuario, IniciarSesionPanel, IniciarSesionControlador, ServicioIniciarSesion, IRepositorioUsuarios, cuenta:Usuario, VentanaPrincipal | 26 | break (faltan datos), alt de 4 ramas (autenticar) con opt (bloqueo), alt (resultado) | [png](previsualizacion/DS-ACC-002-Iniciar-Sesion.png) |
| DS-ACC-003 Recuperar Contraseña | Usuario, RecuperarContrasenaPanel, RecuperarContrasenaControlador, ServicioRecuperarContrasena, IRepositorioUsuarios, cuenta:Usuario, INotificador | 36 | break, alt (cuenta), alt (clave) con alt (enlace) y opt (bloqueada) | [png](previsualizacion/DS-ACC-003-Recuperar-Contrasena.png) |
| DS-ACC-004 Crear Perfil | Usuario, CrearPerfilPanel, VerificacionCorreoDialog, CrearPerfilControlador, ServicioCrearPerfil, ServicioValidarDatos, IRepositorioPersonas, IAlmacenContingencia | 26 | ref ACC-005 ×2 y ref ACC-006 con Gates, alt (validación), alt (verificado), Región interrumpible, opt [catch] (contingencia) | [png](previsualizacion/DS-ACC-004-Crear-Perfil.png) |
| DS-ACC-005 Validar Datos | Gates formales validarDatos / r: ResultadoValidacion, ServicioValidarDatos, IRepositorioPersonas, IRepositorioUsuarios, tarjeta:TarjetaCredito, IPasarelaPago | 15 | break ×2, opt (tarjeta) con break | [png](previsualizacion/DS-ACC-005-Validar-Datos.png) |
| DS-ACC-006 Realizar Autenticación en Dos Pasos | Gates formales verificar / d.verificado: boolean, Usuario, VerificacionCorreoDialog, VerificacionCorreoControlador, ServicioAutenticacionEnDosPasos, cuenta:Usuario, token:TokenSeguridad, INotificador | 36 | alt (límite de envíos), alt de 4 ramas (código), alt (resultado) | [png](previsualizacion/DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.png) |
| DS-CLI-002 Modificar Perfil Cliente | Cliente, ModificarPerfilClientePanel, ModificarPerfilClienteControlador, ValidarDatosControlador, ServicioModificarPerfilCliente, IRepositorioUsuarios, IRepositorioPersonas, ServicioValidarDatos | 29 | ref ACC-005 ×2 con Gates, break, alt (perfil) con alt (validación), alt (switch del resultado) | [png](previsualizacion/DS-CLI-002-Modificar-Perfil-Cliente.png) |

Las vistas previas son un dibujo aproximado hecho desde el .qea (no son capturas de EA). Al abrir el .qea, EA
recalcula la posición de los mensajes y las activaciones.
