# Matriz de trazabilidad

Formato de la sección 6.4 de `CLAUDE.md`. Se actualiza **en el mismo commit** que cambia la implementación.

- **Fuente:** `docs/modelo/` (exportado de `Nuevo_Modelado_and-CL_29_11_2026_v15.qea`).
- **IDs:** `CU-<código del modelo>` (ver `docs/adr/ADR-002-ids-de-casos-de-uso.md`).
- **Actores:** directos o heredados por «include»/«extend» (detalle en cada `docs/modelo/casos-de-uso/CU-*.md`).
- **Entidades:** clases del dominio cuya nota en el modelo cita el código del CU en su línea "Origen". Revísalas al planificar cada CU.
- **Tests (FP/FA/FE):** el modelo todavía no tiene escenarios por CU (ver `docs/modelo/discrepancias.md`), así que el número de flujos se fija al planificar cada CU desde su DA.
- **CU-ACC-005:** flujos FP, FA-1 (empleado y distribuidor) y FE-1…FE-4 con test (CuAcc005ValidarDatosTest); "en progreso" porque la app aún usa el puente en memoria (decisión 1) y faltan cobertura con JaCoCo y lint (sin aprobar).
- **Matrices DA → DS → código → test:** `docs/trazabilidad/` (ADR-006).
- Estados: `pendiente` · `en progreso` · `hecho` · `requiere revisión` · `fuera de alcance (contrato, cláusula segunda)`.
- **Alcance:** `documentos/contrato_casos_de_uso.pdf` (firmado el 1-nov-2026). Cláusula primera: 31 CU a desarrollar. Cláusula segunda: DIST-005, DIST-006, DIST-007, DOM-003, MIG-001, MIG-002 y MIG-003 no se desarrollan.

| CU | Nombre | Actor(es) | Entidades | Interactor | Adaptadores | DS | DA | Tests (FP/FA/FE) | Estado |
|---|---|---|---|---|---|---|---|---|---|
| CU-ACC-001 | Cargar Interfaz | Cliente, Usuario | ParametroSistema | CargarInterfaz | CargarInterfazControlador, VentanaPrincipal, RepositorioParametrosJpa | - (sin DS) | DA-ACC-001 | 1/0/2 | hecho (matriz en `docs/trazabilidad/CU-ACC-001.md`; J1 → v16) |
| CU-ACC-002 | Iniciar Sesion | Usuario (vía CU-ACC-001) | Usuario, Rol, Permiso, PermisoSimple, GrupoPermisos, AsignacionPermiso, ModuloSistema, ParametroSistema, Sesion | IniciarSesion | IniciarSesionControlador, PuertoSesionGui, RepositorioUsuariosJpa, RepositorioParametrosJpa (la app usa aún RepositoriosAlmacenGui) | DS-ACC-002 | DA-ACC-002 | 1/0/6 | hecho (código = DS v16 en `docs/modelo-v16/`; falta dibujarlo en EA) |
| CU-ACC-003 | Recuperar Contraseña | Cliente, Usuario | TokenSeguridad, Usuario, ParametroSistema | SolicitarRecuperacion, RestablecerCredencial | RecuperarContrasenaControlador, RepositorioUsuariosJpa, TokenSeguridadJpa, BandejaCorreoSimulada, UsuariosEnTransicion (transición) | - (sin DS) | DA-ACC-003 | 2/1/7 | hecho (matriz en `docs/trazabilidad/CU-ACC-003.md`; H1–H3 → v16) |
| CU-ACC-004 | Crear Perfil | Cliente (vía CU-ACC-001) | Cliente, Usuario, Rol, TarjetaCredito, SitioWeb, ParametroSistema | ValidarRegistroCliente, CrearPerfilCliente | CrearPerfilControlador, RepositorioPersonasJpa, RepositorioRolesJpa, GeneradorSalAleatoria, PersonasConEspejoGui (transición) | DS-ACC-004 | DA-ACC-004 | 1/0/7 | hecho (código = DS v16 en `docs/modelo-v16/`; falta dibujarlo en EA) |
| CU-ACC-005 | Validar Datos | (incluido por ACC-004, CLI-002, EMP-002, EMP-003, DIST-002, DIST-003) | Persona, Cliente, Empleado, Distribuidor, Pagador, TarjetaCredito, SitioWeb, Usuario, TipoIdentificacion, FranquiciaTarjeta, AreaEmpleado, NivelSoporte, CategoriaDistribuidor, PlanHosting, PeriodoPago, Direccion | ValidarDatos, VerificarTarjeta | ValidarDatosControlador, ValidacionMapper, PasarelaPagoSimulada, RepositorioPersonasJpa, RepositorioUsuariosJpa, RepositoriosCatalogoJpa | DS-ACC-005 | DA-ACC-005 | 1/2/6 | hecho (código = DS v16 en `docs/modelo-v16/`; falta dibujarlo en EA) |
| CU-ACC-006 | Realizar Autenticacion en Dos Pasos | Cliente, Usuario (vía CU-ACC-004) | ParametroSistema, TokenSeguridad, TipoToken, Usuario | EnviarCodigoVerificacion, VerificarCodigo | VerificacionCorreoControlador, BandejaCorreoSimulada (INotificador), GeneradorCodigoAleatorio | DS-ACC-006 | DA-ACC-006 | 1/1/6 | hecho (código = DS v16 en `docs/modelo-v16/`; falta dibujarlo en EA) |
| CU-CLI-001 | Gestionar Perfil Cliente | Cliente, Usuario | Cliente, GrupoPermisos, ModuloSistema | - (menú del módulo) | GestionClientePanel | - (sin DS) | DA-CLI-001 | 1/0/0 (vía CLI-002/003/004) | hecho (matriz en `docs/trazabilidad/CU-CLI-001.md`; M1 → v16) |
| CU-CLI-002 | Modificar Perfil Cliente | Cliente, Usuario | Cliente, Usuario, SitioWeb, TarjetaCredito | ModificarPerfilCliente (incluye ValidarDatos) | ModificarPerfilClienteControlador, RepositorioPersonasJpa, EscritorPersonaJpa | - (sin DS) | DA-CLI-002 | 1/3/4 | hecho (matriz en `docs/trazabilidad/CU-CLI-002.md`; N1–N3 → v16) |
| CU-CLI-003 | Eliminar Perfil Cliente | Cliente, Usuario | SolicitudEliminacion, Usuario | ListarSolicitudesEliminacion, EliminarPerfilCliente | EliminarPerfilClienteControlador, RepositorioSolicitudesEliminacionJpa, EspejoSolicitudesGui (transición) | - (sin DS) | DA-CLI-003 | 2/0/2 | hecho (matriz en `docs/trazabilidad/CU-CLI-003.md`; L1–L3 → v16) |
| CU-CLI-004 | Ordenar Eliminacion Perfil Cliente | Cliente, Usuario | SolicitudEliminacion, Cliente | OrdenarEliminacionPerfil | OrdenarEliminacionControlador, RepositorioSolicitudesEliminacionJpa, BandejaCorreoSimulada, EspejoSolicitudesGui (transición) | - (sin DS) | DA-CLI-004 | 1/1/3 | hecho (matriz en `docs/trazabilidad/CU-CLI-004.md`; K1–K3 → v16) |
| CU-CONS-001 | Gestionar Consultas | Administrador, Distribuidor, Empleado, Usuario | AsignacionPermiso, GrupoPermisos | - | - | - | DA-CONS-001 | 0/0/0 | pendiente |
| CU-CONS-002 | Consultar Cliente | Administrador, Distribuidor, Empleado, Usuario | AsignacionPermiso, PermisoSimple | - | - | - | DA-CONS-002 | 0/0/0 | pendiente |
| CU-CONS-003 | Consultar Distribuidor | Administrador, Distribuidor, Empleado, Usuario | - | - | - | - | DA-CONS-003 | 0/0/0 | pendiente |
| CU-CONS-004 | Consultar Empleado | Administrador, Distribuidor, Empleado, Usuario | - | - | - | - | DA-CONS-004 | 0/0/0 | pendiente |
| CU-DIST-001 | Gestionar Distribuidores y Comisiones | Administrador, Personal RR.HH. | Distribuidor, GrupoPermisos | - | - | - | DA-DIST-001 | 0/0/0 | pendiente |
| CU-DIST-002 | Crear Perfil Distribuidor | Administrador, Personal RR.HH. | Persona, TipoIdentificacion, Usuario | - | - | - | DA-DIST-002 | 0/0/0 | pendiente |
| CU-DIST-003 | Modificar Perfil Distribuidor | Administrador, Personal RR.HH. | - | - | - | - | DA-DIST-003 | 0/0/0 | pendiente |
| CU-DIST-004 | Eliminar Perfil Distribuidor | Administrador, Personal RR.HH. | - | - | - | - | DA-DIST-004 | 0/0/0 | pendiente |
| CU-DIST-005 | Generar Cheque a Distribuidor | Administrador, Personal RR.HH. | ChequeComision | - | - | - | DA-DIST-005 | 0/0/0 | fuera de alcance (contrato, cláusula segunda) |
| CU-DIST-006 | Calcular Comision de Distribuidor | Administrador, Personal RR.HH. | CategoriaDistribuidor, IteradorVentasPorEstado, Venta | - | - | - | DA-DIST-006 | 0/0/0 | fuera de alcance (contrato, cláusula segunda) |
| CU-DIST-007 | Clasificar Distribuidor | Administrador, Personal RR.HH. | CategoriaDistribuidor, Distribuidor, IteradorVentasPorEstado, Venta | - | - | - | DA-DIST-007 | 0/0/0 | fuera de alcance (contrato, cláusula segunda) |
| CU-DOM-001 | Gestionar Dominios | Cliente | GrupoPermisos | - | - | - | DA-DOM-001 | 0/0/0 | pendiente |
| CU-DOM-002 | Solicitar Registro de Dominio | Cliente | Cliente, Dominio, OpcionDominio, SolicitudDominio | - | - | - | DA-DOM-002 | 0/0/0 | pendiente |
| CU-DOM-003 | Transferir Dominio Existente | Cliente | Dominio, SolicitudDominio | - | - | - | DA-DOM-003 | 0/0/0 | fuera de alcance (contrato, cláusula segunda) |
| CU-EMP-001 | Gestionar Empleado | Administrador, Personal RR.HH. | Empleado, GrupoPermisos, ModuloSistema | - (menú del módulo) | GestionEmpleadosPanel | - (sin DS) | DA-EMP-001 | 1/0/0 (vía EMP-002/003/004) | hecho (matriz en `docs/trazabilidad/CU-EMP-001.md`) |
| CU-EMP-002 | Crear Perfil Empleado | Administrador, Personal RR.HH. | AreaEmpleado, Empleado, GrupoPermisos, PermisoSimple, Persona, TipoIdentificacion, Usuario | CrearPerfilEmpleado (incluye ValidarDatos) | CrearPerfilEmpleadoControlador, PersonasConEspejoGui, RepositorioPersonasJpa | - (sin DS) | DA-EMP-002 | 1/0/4 | hecho (matriz en `docs/trazabilidad/CU-EMP-002.md`; W1–W2 → v16) |
| CU-EMP-003 | Modificar Perfil Empleado | Administrador, Personal RR.HH. | Empleado, AreaEmpleado, NivelSoporte, Usuario | ModificarPerfilEmpleado (incluye ValidarDatos) | ModificarPerfilEmpleadoControlador, RepositorioPersonasJpa, EscritorPersonaJpa | - (sin DS) | DA-EMP-003 | 1/2/4 | hecho (matriz en `docs/trazabilidad/CU-EMP-003.md`; X1–X3 → v16) |
| CU-EMP-004 | Eliminar Perfil Empleado | Administrador, Personal RR.HH. | Empleado, Usuario | EliminarPerfilEmpleado | EliminarPerfilEmpleadoControlador, RepositorioPersonasJpa | - (sin DS) | DA-EMP-004 | 1/0/3 | hecho (matriz en `docs/trazabilidad/CU-EMP-004.md`; Y1–Y2 → v16) |
| CU-MIG-001 | Gestionar Migracion de Datos | Administrador | GrupoPermisos, LoteMigracion | - | - | - | - | 0/0/0 | fuera de alcance (contrato, cláusula segunda) |
| CU-MIG-002 | Migrar Datos de Sistema Anterior | Administrador | RegistroMigrado | - | - | - | - | 0/0/0 | fuera de alcance (contrato, cláusula segunda) |
| CU-MIG-003 | Verificar Datos Insertados | Administrador | RegistroMigrado | - | - | - | - | 0/0/0 | fuera de alcance (contrato, cláusula segunda) |
| CU-PAG-001 | Gestionar Pagos Y Facturacion | Distribuidor, Empleado | GrupoPermisos | - | - | - | DA-PAG-001 | 0/0/0 | pendiente |
| CU-PAG-002 | Cargar Pago a Tarjeta de Credito | Distribuidor, Empleado | Cargo, Pagador, TarjetaCredito | - | - | - | DA-PAG-002 | 0/0/0 | pendiente |
| CU-TCK-001 | Gestionar Soporte Tecnico | Cliente, Personal Soporte Tecnico | GrupoPermisos | - | - | - | DA-TCK-001 | 0/0/0 | pendiente |
| CU-TCK-002 | Generar Ticket | Cliente, Personal Soporte Tecnico | EntidadBase, EstadoPendiente, EstadoTicket, NivelSoporte, Ticket | - | - | - | DA-TCK-002 | 0/0/0 | pendiente |
| CU-TCK-003 | Consultar Tickets | Cliente, Personal Soporte Tecnico | Empleado | - | - | - | DA-TCK-003 | 0/0/0 | pendiente |
| CU-TCK-004 | Escalar Ticket | Cliente, Personal Soporte Tecnico | EstadoEnAtencion, EstadoTicket, NivelSoporte | - | - | - | DA-TCK-004 | 0/0/0 | pendiente |
| CU-TCK-005 | Resolver Ticket | Cliente, Personal Soporte Tecnico | EstadoEnAtencion, EstadoNoResuelto, EstadoResuelto, EstadoTicket | - | - | - | DA-TCK-005 | 0/0/0 | pendiente |
