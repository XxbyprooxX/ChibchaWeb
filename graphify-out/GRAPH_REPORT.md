# Graph Report - ChibchaWeb  (2026-11-30)

## Corpus Check
- 461 files · ~164,327 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 9 file(s) not represented in the graph (top: (none) 2, .properties 2, .jsonl 1)

## Summary
- 3742 nodes · 11533 edges · 170 communities (97 shown, 73 thin omitted)
- Extraction: 83% EXTRACTED · 17% INFERRED · 0% AMBIGUOUS · INFERRED: 1997 edges (avg confidence: 0.86)
- Token cost: 667,925 input · 0 output

## Graph Freshness
- Built from commit: `e816272c`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Indice del modelo
- Exportador EA (ea_export.py)
- Clientes y Consultas
- EntidadBase
- DS-ACC-004 Crear Perfil
- Distribuidores (CU y DA)
- Flujo de Soporte Tecnico
- Indice del modelo
- Gestion de Dominios
- ADR-001 Stack tecnologico y arquitectura limpia
- Crear Perfil y Validacion
- Pagos con Tarjeta
- Actor Personal RR.HH.
- CuAcc006RealizarAutenticacionEnDosPasosTest.java
- DetallePersonaDialog.java
- Discrepancias del modelo
- Carga de Interfaz y Acceso
- Autenticacion en Dos Pasos
- CU-ACC-005 Validar Datos
- ServiciosPresentacion
- Plan CU-ACC-005 Validar Datos
- DatosInicialesDesdeGui
- ExcepcionBaseDatos.java
- .filaBotones
- Servidores MCP
- Cliente
- Permiso
- Migracion de Datos
- GrupoPermisos
- CuAcc004CrearPerfilTest.java
- Tema.java
- GuardarPerfilJpaTest.java
- SolicitudDominio
- .main
- .fuente
- Distribuidor
- .ejecutar
- VistaCrearPerfil
- Navegador
- BarraDesplazamientoUI
- puertos
- Matriz
- java.util.regex.Pattern
- javax.swing.JPanel
- App.java
- Componentes.java
- VentanaPrincipal
- MapeadorJpa
- .confirmar
- org.junit.jupiter.api.Test
- javax.swing.JComponent
- .crear
- .abrirSesion
- TarjetaCredito
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor
- .verificarConexion
- java.util.regex.Pattern
- EstadoTicket
- CampoClave
- edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioPersonas
- Plan CU-ACC-004 Crear Perfil
- Override
- Variante
- AlmacenSimulado
- CrearPerfilControlador.java
- Ticket
- Componentes
- Persona
- RepositoriosJpaTest.java
- ServicioPerfiles
- DistribuidorJpa
- Plan CU-ACC-006 Realizar Autenticación en Dos Pasos
- ServiciosSimulados
- LoteMigracion
- java.awt.Component
- SitioWeb
- arraylist
- DS-ACC-002 Iniciar Sesion
- DS-ACC-006 Realizar Autenticacion en Dos Pasos
- TarjetaCreditoTest
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil
- .guardar
- PuertoCatalogos
- .componerServicios
- CU-DOM-002 Solicitar Registro de Dominio
- ValidarDatos
- Persona
- objects
- Plan de migración de la GUI Swing (ADR-003)
- .preparar
- .iniciarSesion
- RepositoriosJpaTest.java
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Usuario
- .sembrar
- .preparar
- Tono
- Venta
- PuertoCrearPerfil
- ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades
- PersonaContratoTest.java
- TarjetaCredito
- .convertir
- .alMostrar
- .cuAcc005_conRepositoriosJpa
- ServicioPerfiles
- CodigoResultadoValidacion
- .lasVerificacionesFuncionalesDeLaGuiPasan
- Empleado
- EstadoCuenta
- PuertoEliminarPerfilCliente
- PuertoSolicitarRegistroDominio
- PuertoGenerarTicket
- RepositoriosEnMemoria
- edu.udistrital.ChibchaWeb.presentation.navegacion.Vista
- ModeloTabla
- persistence
- .crear
- .cuAcc005_conRepositoriosJpa
- VerificacionCorreoDesdeLaGuiTest
- EmpleadoJpa
- RolJpa
- VerificacionesRecientes
- PanelTarjeta
- SitioWebJpa
- TokenSeguridad
- ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado
- CodigoResultadoValidacion
- ArquitecturaCapasTest
- PuertoRecuperarContrasena
- BordeCampo
- EntidadBase
- BandejaCorreoSimulada
- CorreoEnviado
- VistaModificarPerfil
- ChibchaWeb · Interfaz gráfica de escritorio (Java Swing)
- RelojDelSistema
- entities/Usuario.java
- PuertoOrdenarEliminacionPerfilCliente
- PuertoResolverTicket
- ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación
- ParametroSistemaJpa
- PuertoTransferirDominio

## God Nodes (most connected - your core abstractions)
1. `Navegador` - 86 edges
2. `Usuario` - 77 edges
3. `ServicioPerfiles` - 61 edges
4. `Persona` - 55 edges
5. `TarjetaCredito` - 48 edges
6. `Cliente` - 48 edges
7. `Indice del modelo` - 48 edges
8. `AlmacenDatos` - 46 edges
9. `RepositoriosEnMemoria` - 45 edges
10. `ServiciosPresentacion` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Decisión` --references--> `App`  [INFERRED]
  docs/adr/ADR-003-reutilizar-gui-swing.md → app/src/main/java/edu/udistrital/ChibchaWeb/App.java
- `Cobertura de casos de uso → pantallas` --references--> `ValidadorDatos`  [INFERRED]
  docs/gui/README-chibchaweb-gui.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/simulado/servicio/ValidadorDatos.java
- `Verificación` --references--> `CapturasPantallas`  [INFERRED]
  docs/gui/README-chibchaweb-gui.md → app/src/test/java/edu/udistrital/ChibchaWeb/presentation/herramientas/CapturasPantallas.java
- `1.4.4 Rol de cada archivo: `modelo` y `servicio`` --references--> `ServicioPerfiles`  [INFERRED]
  docs/gui/REGISTRO_CAMBIOS_Y_CONSIDERACIONES.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/simulado/servicio/ServicioPerfiles.java
- `DS-ACC-004 Crear Perfil (`CrearPerfilPanel.confirmar`)` --references--> `ServicioPerfiles`  [INFERRED]
  docs/modelo-v16/DS-ACC-004-y-ACC-006-cambios.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/simulado/servicio/ServicioPerfiles.java

## Import Cycles
- None detected.

## Hyperedges (group relationships)
- **CU que extienden CU-ACC-001 Cargar Interfaz** — docs_modelo_casos_de_uso_cu_acc_001_cargar_interfaz_cu_acc_001, docs_modelo_casos_de_uso_cu_acc_002_iniciar_sesion_cu_acc_002, docs_modelo_casos_de_uso_cu_acc_003_recuperar_contrasena_cu_acc_003, docs_modelo_casos_de_uso_cu_acc_004_crear_perfil_cu_acc_004 [EXTRACTED 1.00]
- **Flujo Crear Perfil: validar datos + verificar correo + persistir** — docs_modelo_secuencia_ds_acc_004_crear_perfil_crearperfilpanel, docs_modelo_secuencia_ds_acc_004_crear_perfil_servicioperfiles, docs_modelo_secuencia_ds_acc_004_crear_perfil_validadordatos, docs_modelo_secuencia_ds_acc_004_crear_perfil_verificacioncorreodialog, docs_modelo_secuencia_ds_acc_006_realizar_autenticacion_en_dos_pasos_servicioverificacioncorreo, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_almacendatos [EXTRACTED 1.00]
- **Flujo de autenticacion Iniciar Sesion** — docs_modelo_secuencia_ds_acc_002_iniciar_sesion_iniciarsesionpanel, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_servicioautenticacion, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_almacendatos, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_seguridad, docs_modelo_secuencia_ds_acc_002_iniciar_sesion_sesion [EXTRACTED 1.00]
- **Flujo de cobro con tarjeta (buscar tarjeta, enviar a franquicia, decision de aprobacion)** — docs_modelo_actividades_da_pag_002_cargar_pago_a_tarjeta_de_credito_buscar_tarjeta_segun_id, docs_modelo_actividades_da_pag_002_cargar_pago_a_tarjeta_de_credito_enviar_cargo_franquicia, docs_modelo_actividades_da_pag_002_cargar_pago_a_tarjeta_de_credito_decision_pago_aprobado [EXTRACTED 1.00]
- **Consultas que extienden CU-CONS-001 (busqueda con filtros, vista basica y detallada)** — docs_modelo_casos_de_uso_cu_cons_001_gestionar_consultas_cu_cons_001, docs_modelo_casos_de_uso_cu_cons_002_consultar_cliente_cu_cons_002, docs_modelo_casos_de_uso_cu_cons_003_consultar_distribuidor_cu_cons_003, docs_modelo_casos_de_uso_cu_cons_004_consultar_empleado_cu_cons_004 [EXTRACTED 1.00]
- **CU que extienden Gestionar Distribuidores y Comisiones** — docs_modelo_casos_de_uso_cu_dist_001_gestionar_distribuidores_y_comisiones_cu_dist_001, docs_modelo_casos_de_uso_cu_dist_002_crear_perfil_distribuidor_cu_dist_002, docs_modelo_casos_de_uso_cu_dist_003_modificar_perfil_distribuidor_cu_dist_003, docs_modelo_casos_de_uso_cu_dist_004_eliminar_perfil_distribuidor_cu_dist_004, docs_modelo_casos_de_uso_cu_dist_005_generar_cheque_a_distribuidor_cu_dist_005 [EXTRACTED 1.00]
- **CU fuera de alcance por la clausula segunda del contrato** — docs_modelo_indice_cu_dist_005, docs_modelo_indice_cu_dist_006, docs_modelo_indice_cu_dist_007, docs_modelo_indice_cu_dom_003, docs_modelo_indice_cu_mig_001, docs_modelo_indice_cu_mig_002, docs_modelo_indice_cu_mig_003 [EXTRACTED 1.00]
- **Cadena extend de Soporte Tecnico (TCK-002/003 extienden TCK-001; TCK-004/005 extienden TCK-003)** — docs_modelo_casos_de_uso_cu_tck_001_gestionar_soporte_tecnico_cu_tck_001, docs_modelo_casos_de_uso_cu_tck_002_generar_ticket_cu_tck_002, docs_modelo_casos_de_uso_cu_tck_003_consultar_tickets_cu_tck_003, docs_modelo_casos_de_uso_cu_tck_004_escalar_ticket_cu_tck_004, docs_modelo_casos_de_uso_cu_tck_005_resolver_ticket_cu_tck_005 [EXTRACTED 1.00]
- **Flujo de pago de comision: clasificar, calcular comision, generar cheque** — docs_modelo_actividades_da_dist_005_generar_cheque_a_distribuidor_da_dist_005, docs_modelo_actividades_da_dist_007_clasificar_distribuidor_da_dist_007, docs_modelo_actividades_da_dist_006_calcular_comision_de_distribuidor_da_dist_006, docs_modelo_actividades_da_dist_007_clasificar_distribuidor_categoria_distribuidor, docs_modelo_actividades_da_dist_005_generar_cheque_a_distribuidor_comisiondistribuidor [EXTRACTED 1.00]
- **Operaciones de gestion de perfil cliente que extienden CU-CLI-001** — docs_modelo_casos_de_uso_cu_cli_001_gestionar_perfil_cliente_cu_cli_001, docs_modelo_casos_de_uso_cu_cli_002_modificar_perfil_cliente_cu_cli_002, docs_modelo_casos_de_uso_cu_cli_003_eliminar_perfil_cliente_cu_cli_003, docs_modelo_casos_de_uso_cu_cli_004_ordenar_eliminacion_perfil_cliente_cu_cli_004 [EXTRACTED 1.00]
- **Modulo Empleados: CU-EMP-001 y sus extensiones** — docs_modelo_casos_de_uso_cu_emp_001_gestionar_empleado_cu_emp_001, docs_modelo_casos_de_uso_cu_emp_002_crear_perfil_empleado_cu_emp_002, docs_modelo_casos_de_uso_cu_emp_003_modificar_perfil_empleado_cu_emp_003, docs_modelo_casos_de_uso_cu_emp_004_eliminar_perfil_empleado_cu_emp_004 [EXTRACTED 1.00]
- **Patron Composite de permisos** — docs_modelo_dominio_permiso, docs_modelo_dominio_permisosimple, docs_modelo_dominio_grupopermisos, docs_modelo_dominio_rol [EXTRACTED 1.00]
- **Patron: evento 'Error al conectar a la base de datos' en region interrumpible** — docs_modelo_actividades_da_dom_002_solicitar_registro_de_dominio_da_dom_002, docs_modelo_actividades_da_dom_003_transferir_dominio_existente_da_dom_003, docs_modelo_actividades_da_emp_002_crear_perfil_empleado_da_emp_002, docs_modelo_actividades_da_emp_003_modificar_perfil_empleado_da_emp_003, docs_modelo_actividades_da_emp_004_eliminar_perfil_empleado_da_emp_004 [EXTRACTED 1.00]
- **Patron State del Ticket** — docs_modelo_dominio_ticket, docs_modelo_dominio_estadoticket, docs_modelo_dominio_estadopendiente, docs_modelo_dominio_estadoenatencion, docs_modelo_dominio_estadonoresuelto, docs_modelo_dominio_estadoresuelto [EXTRACTED 1.00]
- **Ciclo de vida del Ticket sobre el almacen Ticket (generar, consultar, escalar, resolver)** — docs_modelo_actividades_da_tck_002_generar_ticket_da_tck_002, docs_modelo_actividades_da_tck_003_consultar_tickets_da_tck_003, docs_modelo_actividades_da_tck_004_escalar_ticket_da_tck_004, docs_modelo_actividades_da_tck_005_resolver_ticket_da_tck_005, docs_modelo_actividades_da_tck_002_generar_ticket_datastore_ticket [EXTRACTED 1.00]
- **Flujo de eliminacion de cliente: solicitud del cliente, notificacion y eliminacion por administrador** — docs_modelo_actividades_da_cli_004_ordenar_eliminacion_perfil_cliente_registrar_solicitud_de_eliminacion, docs_modelo_actividades_da_cli_004_ordenar_eliminacion_perfil_cliente_enviar_notificacion_administrador, docs_modelo_actividades_da_cli_004_ordenar_eliminacion_perfil_cliente_datastore_solicitud_de_eliminacion, docs_modelo_actividades_da_cli_003_eliminar_perfil_cliente_datastore_solicitud_de_eliminacion, docs_modelo_actividades_da_cli_003_eliminar_perfil_cliente_eliminar_registro_cliente [INFERRED 0.85]
- **Patron: validar datos con Reintentar/Salir** — docs_modelo_actividades_da_dom_002_solicitar_registro_de_dominio_decision_datos_validos, docs_modelo_actividades_da_emp_002_crear_perfil_empleado_decision_resultado, docs_modelo_actividades_da_emp_003_modificar_perfil_empleado_decision_resultado [INFERRED 0.85]

## Communities (170 total, 73 thin omitted)

### Community 0 - "Indice del modelo"
Cohesion: 0.17
Nodes (19): PAG-001/RF-16: actores Distribuidor y Empleado, Actor Distribuidor, Actor Empleado, CU-CONS-001 Gestionar Consultas, CU-CONS-002 Consultar Cliente, CU-CONS-003 Consultar Distribuidor, CU-CONS-004 Consultar Empleado, CU-PAG-001 Gestionar Pagos Y Facturacion (+11 more)

### Community 1 - "Exportador EA (ea_export.py)"
Cohesion: 0.09
Nodes (13): celda(), decodificar(), escribir(), Exportador, fragmentos_de(), limpiar(), main(), mermaid_texto() (+5 more)

### Community 2 - "Clientes y Consultas"
Cohesion: 0.05
Nodes (57): DA-CLI-001 Gestionar Perfil Cliente, Accion ACC-005 Validar Datos, DA-CLI-002 Modificar Perfil Cliente, Datastore Cliente, Decision ¿Datos Validos? (DA-CLI-002), Guardar Datos del Cliente en la Base de Datos, DA-CLI-003 Eliminar Perfil Cliente, Datastore Cliente (+49 more)

### Community 3 - "EntidadBase"
Cohesion: 0.16
Nodes (28): Cargo, CatalogoBase, Cliente, Direccion, Dominio, EntidadBase, EstadoCargo, EstadoSolicitudEliminacion (+20 more)

### Community 4 - "DS-ACC-004 Crear Perfil"
Cohesion: 0.24
Nodes (20): AlmacenDatos, EstadoCuenta (ACTIVA/BLOQUEADA/INACTIVA), ExcepcionBaseDatos, Rol, Usuario, Cliente, CodigoResultadoValidacion, DatosPerfil (+12 more)

### Community 5 - "Distribuidores (CU y DA)"
Cohesion: 0.11
Nodes (32): DA-DIST-001 Gestionar Distribuidores y Comisiones, DA-DIST-002 Crear Perfil Distribuidor, Almacen Distribuidor, Almacen Usuario (credenciales), Decision DA-DIST-002 Resultado de validacion (True guarda / False error Reintentar-Salir), Evento Error al conectar a la base de datos (region interrumpible), DA-DIST-003 Modificar Perfil Distribuidor, Decision DA-DIST-003 Resultado de validacion (True actualiza / False error Reintentar-Salir) (+24 more)

### Community 6 - "Flujo de Soporte Tecnico"
Cohesion: 0.12
Nodes (23): DA-TCK-001 Gestionar Soporte Tecnico, Datastore Usuario, Decision: Cual es el rol del usuario? (Cliente / Personal Soporte Tecnico), DA-TCK-002 Generar Ticket, Datastore Ticket, DA-TCK-003 Consultar Tickets, Decision: Hay algun elemento en la lista? (Si/No), listaResultados (+15 more)

### Community 7 - "Indice del modelo"
Cohesion: 0.11
Nodes (40): Actor Cliente, Actor Personal Soporte Tecnico, Actor Usuario, CU-ACC-001 Cargar Interfaz, CU-ACC-002 Iniciar Sesion, CU-ACC-003 Recuperar Contrasena, CU-ACC-005 Validar Datos, CU-ACC-006 Realizar Autenticacion en Dos Pasos (+32 more)

### Community 8 - "Gestion de Dominios"
Cohesion: 0.15
Nodes (19): DA-DOM-001 Gestionar Dominios, DA-DOM-002 Solicitar Registro de Dominio, Almacen Cliente (datastore), Decision: Datos validos? (DA-DOM-002), DomCliente (CentralBufferNode), Enviar archivo XML al registrador, Evento: El registrador registra el dominio, Generar archivo XML (+11 more)

### Community 9 - "ADR-001 Stack tecnologico y arquitectura limpia"
Cohesion: 0.05
Nodes (32): Capa application, Capa domain, Capa infrastructure, Capa presentation, ChibchaWeb (sistema de hosting y dominios), CLAUDE.md - ChibchaWeb, Composition root edu.udistrital.ChibchaWeb.App, Definicion de hecho (+24 more)

### Community 10 - "Crear Perfil y Validacion"
Cohesion: 0.12
Nodes (17): Decision: Correo verificado?, DA-ACC-004 Crear Perfil, Datastore Cliente, Pin datosRegistro, Pin datosValidos, Decision: Intentos fallidos < 3?, Decision: Resultado? (validacion), DA-ACC-005 Validar Datos (+9 more)

### Community 11 - "Pagos con Tarjeta"
Cohesion: 0.19
Nodes (13): DA-PAG-001 Gestionar Pagos Y Facturacion, Buscar tarjeta segun ID, DA-PAG-002 Cargar Pago a Tarjeta de Credito, Datastore Cliente, Datastore Distribuidor, Decision: Pago aprobado? (Si/No), Enviar el cargo a la franquicia de la tarjeta (simulado), Actor Distribuidor (+5 more)

### Community 12 - "Actor Personal RR.HH."
Cohesion: 0.12
Nodes (32): Contrato (v9) vs modelo vigente (v15): inclusiones de ACC-005, CategoriaDistribuidor, ChequeComision, Distribuidor, EstadoVenta, IteradorVentas, IteradorVentasPorEstado, Paquete Distribuidores y Comisiones (+24 more)

### Community 14 - "DetallePersonaDialog.java"
Cohesion: 0.10
Nodes (6): Insignia, Rutas, BarraSuperior, Formatos, DetallesPersona, GenerarChequePanel

### Community 15 - "Discrepancias del modelo"
Cohesion: 0.08
Nodes (23): Convencion de ramas y commits por CU, Convencion de identificadores (CU-, DS-, DA-, RNF-), Etiqueta @trace, Matriz de trazabilidad (seccion 6.4), Sincronizacion con el modelo (.qea), ADR-002 Identificadores de casos de uso y diagramas, Alternativa: renumerar CU-001..CU-038, Alternativa: codigo sin prefijo (ACC-002) (+15 more)

### Community 16 - "Carga de Interfaz y Acceso"
Cohesion: 0.13
Nodes (19): Cargar Datos Iniciales De Empresa, DA-ACC-001 Cargar Interfaz, Mostrar opciones de acceso: Iniciar Sesion, Crear Perfil y Recuperar Contrasena, Decision: Credenciales Validas?, DA-ACC-002 Iniciar Sesion, Datastore Usuario, Evento: Error al conectar a la base de datos, Mostrar ventana principal con modulos habilitados segun el rol (+11 more)

### Community 17 - "Autenticacion en Dos Pasos"
Cohesion: 0.33
Nodes (5): Decision: Codigo valido?, DA-ACC-006 Realizar Autenticacion en dos pasos, Decision: Envios realizados < 5?, Generar Codigo de Verificacion, Decision: Opcion seleccionada? (Verificar/Reenviar/Cancelar)

### Community 18 - "CU-ACC-005 Validar Datos"
Cohesion: 0.11
Nodes (26): DA-EMP-001 Gestionar Empleado, DA-EMP-002 Crear Perfil Empleado, Almacen Empleado (datastore), Almacen Usuario (datastore), Decision: Resultado? (datosValidos, DA-EMP-002), DA-EMP-003 Modificar Perfil Empleado, Decision: Resultado? (datosValidos, DA-EMP-003), DA-EMP-004 Eliminar Perfil Empleado (+18 more)

### Community 19 - "ServiciosPresentacion"
Cohesion: 0.09
Nodes (12): ServiciosConCasosDeUso, PuertoModificarPerfilCliente, PuertoConsultarTickets, PuertoCrearPerfilDistribuidor, PuertoEscalarTicket, PuertoHistorialCobros, PuertoIniciarSesion, PuertoModificarPerfilCliente (+4 more)

### Community 20 - "Plan CU-ACC-005 Validar Datos"
Cohesion: 0.15
Nodes (8): PruebasFuncionalesTest, 1. Qué se construye (resumen), 2. Flujos derivados de DA-ACC-005 (ADR-004), 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`), 5. Tests, 6. Dependencias, 7. Resultado, Plan CU-ACC-005 Validar Datos

### Community 22 - "ExcepcionBaseDatos.java"
Cohesion: 0.14
Nodes (3): ExcepcionBaseDatos, ExcepcionNegocio, ExcepcionRed

### Community 23 - ".filaBotones"
Cohesion: 0.12
Nodes (7): PanelAcceso, PanelMarca, CrearPerfilPanel, IniciarSesionPanel, InicioAccesoPanel, MarcoAcceso, RecuperarContrasenaPanel

### Community 24 - "Servidores MCP"
Cohesion: 0.33
Nodes (6): EA_QEA_PATH, MEMORY_FILE_PATH, npx, enterprise-architect, memory, @modelcontextprotocol/server-memory

### Community 26 - "Permiso"
Cohesion: 0.06
Nodes (11): AlcancePermiso, PROPIO, TODOS, AreaEmpleado, AsignacionPermiso, GrupoPermisos, ModuloSistema, Permiso (+3 more)

### Community 27 - "Migracion de Datos"
Cohesion: 0.40
Nodes (6): Actor Administrador, CU-MIG-001 Gestionar Migracion de Datos, RF-27 Migrar los registros del sistema legado a la nueva version, CU-MIG-002 Migrar Datos de Sistema Anterior, CU-MIG-003 Verificar Datos Insertados, RF-28 Validar los registros de hosting migrados

### Community 28 - "GrupoPermisos"
Cohesion: 0.14
Nodes (25): AlcancePermiso, AreaEmpleado, AsignacionPermiso, Empleado, EstadoCuenta, GrupoPermisos, ModuloSistema, Paquete Acceso y Seguridad (+17 more)

### Community 56 - "GuardarPerfilJpaTest.java"
Cohesion: 0.09
Nodes (3): IRepositorioRoles, RepositorioParametrosJpa, BaseDePruebas

### Community 57 - "SolicitudDominio"
Cohesion: 0.06
Nodes (11): Dominio, EstadoSolicitudDominio, ENVIADA, PENDIENTE, RECHAZADA, REGISTRADA, OpcionDominio, SolicitudDominio (+3 more)

### Community 59 - ".fuente"
Cohesion: 0.06
Nodes (15): Avatar, PanelVacio, BarraLateral, ElementoMenu, Modulo, CLIENTES, CONSULTAS, DISTRIBUIDORES (+7 more)

### Community 60 - "Distribuidor"
Cohesion: 0.08
Nodes (8): PuertoComisiones, CategoriaDistribuidor, ChequeComision, Distribuidor, ServicioComisiones, DetalleComision, ChequeDialog, LienzoCheque

### Community 61 - ".ejecutar"
Cohesion: 0.15
Nodes (3): ResultadoValidacion, Mensajes, Matriz

### Community 63 - "Navegador"
Cohesion: 0.11
Nodes (5): EncabezadoVista, Navegador, Vista, GestionDominiosPanel, GestionPagosPanel

### Community 64 - "BarraDesplazamientoUI"
Cohesion: 0.09
Nodes (10): BarraDesplazamientoUI, PanelDesplazable, PestanasUI, 1.2 Resultado alcanzado, 1.3 Origen de los requisitos: qué se extrajo del modelo `.qea`, 1.4.1 Rol de cada archivo: `app`, `ui.tema`, `ui.navegacion`, `ui.principal`, 1.4.2 Rol de cada archivo: `ui.componentes`, 1.4.3 Rol de cada archivo: `ui.vistas` (+2 more)

### Community 65 - "puertos"
Cohesion: 0.13
Nodes (3): FormularioPerfil, ModificarPerfilClientePanel, GestionConsultasPanel

### Community 66 - "Matriz"
Cohesion: 0.11
Nodes (4): CuAcc002IniciarSesionTest, Diferencias DS-ACC-002 ↔ código / plan, Matriz, Trazabilidad CU-ACC-002 Iniciar Sesión

### Community 67 - "java.util.regex.Pattern"
Cohesion: 0.19
Nodes (3): TipoIdentificacion, IRepositorioTiposIdentificacion, ComparadorCeldas

### Community 68 - "javax.swing.JPanel"
Cohesion: 0.13
Nodes (4): MenuOpciones, GestionDistribuidoresPanel, GestionEmpleadosPanel, GestionSoportePanel

### Community 69 - "App.java"
Cohesion: 0.12
Nodes (6): IPasarelaPago, Reloj, VerificarTarjeta, PasarelaPagoSimulada, VerificacionCorreoControlador, PasarelaPagoFalsa

### Community 70 - "Componentes.java"
Cohesion: 0.09
Nodes (4): DetallePersonaDialog, XmlSolicitudDialog, FormularioCobroDialog, ResolverTicketDialog

### Community 71 - "VentanaPrincipal"
Cohesion: 0.15
Nodes (3): PanelAplicacion, VentanaPrincipal, Mensajes

### Community 74 - "org.junit.jupiter.api.Test"
Cohesion: 0.13
Nodes (8): DatosPerfil, SolicitudValidacion, TipoPerfil, CLIENTE, DISTRIBUIDOR, EMPLEADO, CuAcc005ValidarDatosTest, VerificarTarjetaTest

### Community 75 - "javax.swing.JComponent"
Cohesion: 0.13
Nodes (8): FormularioBuilder, Modo, CREAR_DISTRIBUIDOR, CREAR_EMPLEADO, EDICION_CLIENTE, EDITAR_DISTRIBUIDOR, EDITAR_EMPLEADO, REGISTRO_CLIENTE

### Community 77 - ".abrirSesion"
Cohesion: 0.09
Nodes (15): CodigoInicioSesion, CREDENCIALES_INVALIDAS, CUENTA_BLOQUEADA, CUENTA_INACTIVA, CUENTA_NO_VERIFICADA, ERROR_CONEXION_BD, SESION_INICIADA, DatosSesion (+7 more)

### Community 78 - "TarjetaCredito"
Cohesion: 0.04
Nodes (16): PuertoCargarPago, Cargo, EstadoCargo, APROBADO, PENDIENTE, RECHAZADO, FranquiciaTarjeta, Pagador (+8 more)

### Community 79 - "edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor"
Cohesion: 0.14
Nodes (5): PuertoEliminarPerfilDistribuidor, PuertoListaDistribuidores, PuertoModificarPerfilDistribuidor, EliminarDistribuidorPanel, ModificarDistribuidorPanel

### Community 80 - ".verificarConexion"
Cohesion: 0.07
Nodes (12): PuertoConsultas, AreaEmpleado, Empleado, ServicioConsultas, Criterio, CORREO, IDENTIFICACION, NOMBRE (+4 more)

### Community 82 - "EstadoTicket"
Cohesion: 0.36
Nodes (11): EstadoEnAtencion, EstadoNoResuelto, EstadoPendiente, EstadoResuelto, EstadoTicket, NivelSoporte, Paquete Soporte Tecnico, Ticket (+3 more)

### Community 83 - "CampoClave"
Cohesion: 0.11
Nodes (5): CampoClave, FocusAdapter, CampoTexto, FocusAdapter, OyenteDocumento

### Community 84 - "edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioPersonas"
Cohesion: 0.13
Nodes (7): GeneradorSal, CatalogosPerfil, CrearPerfilCliente, IniciarSesion, Cliente, EspejoPersonaGui, SesionConEspejoGui

### Community 85 - "Plan CU-ACC-004 Crear Perfil"
Cohesion: 0.25
Nodes (7): 2. Decisiones que necesito antes de programar, 3. Archivos (con Q1 = a, Q2 = a), 4. Pruebas (una por rama del DA / fragmento del DS), 5. Orden de trabajo, 6. Aprobación y diseño detallado (2026-11-30), Diseño, antes de escribir código, Plan CU-ACC-004 Crear Perfil

### Community 86 - "Override"
Cohesion: 0.13
Nodes (6): javax.swing.plaf.basic.BasicProgressBarUI, BordeCampo, java.awt.event.FocusAdapter, DefaultListCellRenderer, DefaultTableCellRenderer, DefaultTableCellRenderer

### Community 87 - "Variante"
Cohesion: 0.17
Nodes (8): Boton, Variante, ACENTO, EXITO, FANTASMA, PELIGRO, PRIMARIO, SECUNDARIO

### Community 89 - "CrearPerfilControlador.java"
Cohesion: 0.12
Nodes (7): CodigoCrearPerfil, CORREO_NO_VERIFICADO, DATOS_NO_VALIDOS, ERROR_CONEXION_BD, PERFIL_CREADO, ResultadoCrearPerfil, CrearPerfilControlador

### Community 90 - "Ticket"
Cohesion: 0.08
Nodes (8): EstadoTicket, NO_RESUELTO, PENDIENTE, RESUELTO, NivelSoporte, Ticket, FiltroTickets, EscalarTicketDialog

### Community 91 - "Componentes"
Cohesion: 0.05
Nodes (27): Componentes, 1.1 Objetivo inicial, 2. Bitácora detallada de cambios (iteración por iteración), 3.1 Arquitectura de la interfaz, 3.3 Estética y Look & Feel, 3.4 Datos y estructuras, 3.5 Metodología de verificación, 3. Justificación de decisiones técnicas y metodológicas (+19 more)

### Community 94 - "ServicioPerfiles"
Cohesion: 0.10
Nodes (3): AlmacenDatos, ServicioPerfiles, Iteración 1: modelo de dominio y servicios simulados

### Community 96 - "Plan CU-ACC-006 Realizar Autenticación en Dos Pasos"
Cohesion: 0.11
Nodes (10): DS-ACC-004 y DS-ACC-006 — cambios para la v16 (desde el código), DS-ACC-006 Realizar Autenticación en Dos Pasos (`VerificacionCorreoDialog`), Especificación de la v16 del modelo (diagramas de secuencia desde el código), 1. Qué dice el modelo (resumen), 4. Pruebas (un test por flujo y por rama del DA / fragmento del DS), 5. Orden de trabajo, Plan CU-ACC-006 Realizar Autenticación en Dos Pasos, Diferencias DS-ACC-006 v15 ↔ código (+2 more)

### Community 98 - "LoteMigracion"
Cohesion: 0.05
Nodes (6): EstadoMigracion, COMPLETADA, CON_ERRORES, EN_PROCESO, LoteMigracion, RegistroMigrado

### Community 99 - "java.awt.Component"
Cohesion: 0.06
Nodes (10): Mensajes, Tipo, ADVERTENCIA, ERROR, EXITO, INFO, VerificacionCorreoDialog, SwingWorker<> (+2 more)

### Community 100 - "SitioWeb"
Cohesion: 0.07
Nodes (4): ItemCatalogo, PeriodoPago, PlanHosting, SitioWeb

### Community 102 - "DS-ACC-002 Iniciar Sesion"
Cohesion: 0.35
Nodes (14): BarraLateral, BarraSuperior, DS-ACC-002 Iniciar Sesion, IniciarSesionPanel, InicioAccesoPanel, Modulo, Navegador, PanelAcceso (+6 more)

### Community 103 - "DS-ACC-006 Realizar Autenticacion en Dos Pasos"
Cohesion: 0.26
Nodes (12): ExcepcionNegocio, Mensajes, Seguridad, ServicioAutenticacion, CrearPerfilPanel, VerificacionCorreoDialog, Componentes, NotificadorCorreo.CorreoEnviado (+4 more)

### Community 104 - "TarjetaCreditoTest"
Cohesion: 0.11
Nodes (4): CategoriaDistribuidor, IRepositorioCategoriasDistribuidor, Direccion, TarjetaCreditoTest

### Community 106 - ".guardar"
Cohesion: 0.13
Nodes (3): LectorParametros, DatosInicialesDesdeGuiTest, 1. Qué se construye

### Community 107 - "PuertoCatalogos"
Cohesion: 0.13
Nodes (3): PanelInicio, PuertoCatalogos, PuertoResumen

### Community 108 - ".componerServicios"
Cohesion: 0.21
Nodes (3): RepositoriosAlmacenGui, IRepositorioPersonas, IRepositorioUsuarios

### Community 109 - "CU-DOM-002 Solicitar Registro de Dominio"
Cohesion: 0.12
Nodes (25): CU fuera de alcance (contrato, clausula segunda), CU-MIG-001..003 sin diagrama de actividades, EstadoMigracion, EstadoSolicitudDominio, LoteMigracion, OpcionDominio, Paquete Dominios, Paquete Migracion de Datos (+17 more)

### Community 110 - "ValidarDatos"
Cohesion: 0.08
Nodes (6): EnsambladorPersona, Candidata, ValidarDatos, ValidarRegistroCliente, IRepositorioPersonas, PersonasConEspejoGui

### Community 111 - "Persona"
Cohesion: 0.06
Nodes (4): PanelDetalle, Direccion, Persona, VistaEliminarPerfil

### Community 112 - "objects"
Cohesion: 0.07
Nodes (23): CodigoVerificacionCorreo, CODIGO_ENVIADO, CODIGO_INVALIDO, CORREO_VERIFICADO, ERROR_DATOS, ERROR_RED, INTENTOS_AGOTADOS, LIMITE_ENVIOS (+15 more)

### Community 113 - "Plan de migración de la GUI Swing (ADR-003)"
Cohesion: 0.25
Nodes (7): Fase 0. Decisiones previas (resueltas), Fase 1. Importar la GUI sin cambios visuales (hecha), Fase 2. Extraer interfaces de servicio (hecha), Fase 3. CU-ACC-005 Validar Datos con TDD, Fase 4. Resto de los CU del contrato, Plan de migración de la GUI Swing (ADR-003), Riesgos

### Community 116 - "RepositoriosJpaTest.java"
Cohesion: 0.12
Nodes (5): AccesoJpa, RepositorioPersonasJpa, RepositorioRolesJpa, RepositorioUsuariosJpa, GuardarPerfilJpaTest

### Community 117 - "edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Usuario"
Cohesion: 0.17
Nodes (7): IniciarSesionControlador, PuertoSesionGui, Sesion, SesionSimulada, Cambios respecto a DS-ACC-002 v15 (E1–E9, decisión (b)), DS-ACC-002 Iniciar Sesión — especificación para la v16 (desde el código), Líneas de vida

### Community 118 - ".sembrar"
Cohesion: 0.17
Nodes (4): AsignacionPermisoJpa, ModuloSistemaJpa, PermisoJpa, RepositoriosJpaTest

### Community 120 - "Tono"
Cohesion: 0.25
Nodes (7): Tono, ACENTO, ADVERTENCIA, ERROR, EXITO, INFO, NEUTRO

### Community 121 - "Venta"
Cohesion: 0.14
Nodes (4): EstadoVenta, ACTIVA, INACTIVA, Venta

### Community 123 - "ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades"
Cohesion: 0.33
Nodes (5): ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 128 - ".cuAcc005_conRepositoriosJpa"
Cohesion: 0.06
Nodes (13): CatalogoBase, FranquiciaTarjeta, NivelSoporte, PeriodoPago, PlanHosting, IRepositorioFranquicias, IRepositorioNivelesSoporte, IRepositorioPeriodosPago (+5 more)

### Community 129 - "ServicioPerfiles"
Cohesion: 0.09
Nodes (7): Cliente, EstadoSolicitudEliminacion, ATENDIDA, CANCELADA, PENDIENTE, SolicitudEliminacion, ConsultarClientePanel

### Community 130 - "CodigoResultadoValidacion"
Cohesion: 0.22
Nodes (6): CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA

### Community 131 - ".lasVerificacionesFuncionalesDeLaGuiPasan"
Cohesion: 0.05
Nodes (22): DatosPerfil, EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION, Rol, ADMINISTRADOR (+14 more)

### Community 133 - "EstadoCuenta"
Cohesion: 0.33
Nodes (5): EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION

### Community 139 - "edu.udistrital.ChibchaWeb.presentation.navegacion.Vista"
Cohesion: 0.11
Nodes (16): PuertoMigracion, ServicioMigracion, GestionClientePanel, OrdenarEliminacionPanel, SolicitudesEliminacionPanel, ConsultaPersonasPanel, SolicitarRegistroDominioPanel, SolicitudesDominioPanel (+8 more)

### Community 141 - "ModeloTabla"
Cohesion: 0.15
Nodes (3): ModeloTabla, ConsultarDistribuidorPanel, DetalleTicket

### Community 142 - "persistence"
Cohesion: 0.08
Nodes (6): ClienteJpa, DireccionJpa, FranquiciaTarjetaJpa, PersonaJpa, TarjetaCreditoJpa, TipoIdentificacionJpa

### Community 145 - "VerificacionCorreoDesdeLaGuiTest"
Cohesion: 0.19
Nodes (3): PuertoVerificacionCorreo, VerificacionCorreoDesdeLaGuiTest, 3. Archivos (con P1 = A, P2 = a, P3 = i)

### Community 146 - "EmpleadoJpa"
Cohesion: 0.14
Nodes (3): AreaEmpleadoJpa, EmpleadoJpa, NivelSoporteJpa

### Community 149 - "PanelTarjeta"
Cohesion: 0.09
Nodes (7): Tile, MouseAdapter, PanelTarjeta, SelectorPersonas, MouseAdapter, TarjetaMetrica, VistaSeleccionDetalle

### Community 150 - "SitioWebJpa"
Cohesion: 0.17
Nodes (3): PeriodoPagoJpa, PlanHostingJpa, SitioWebJpa

### Community 151 - "TokenSeguridad"
Cohesion: 0.09
Nodes (11): Sesion, TipoToken, RECUPERACION_CREDENCIAL, VERIFICACION_CORREO, TokenSeguridad, Usuario, TokenSeguridadTest, Apertura y primer envío (+3 more)

### Community 152 - "ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente"
Cohesion: 0.33
Nodes (5): ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 153 - "edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado"
Cohesion: 0.17
Nodes (5): PuertoEliminarPerfilEmpleado, PuertoListaEmpleados, PuertoModificarPerfilEmpleado, EliminarEmpleadoPanel, ModificarEmpleadoPanel

### Community 154 - "CodigoResultadoValidacion"
Cohesion: 0.29
Nodes (6): CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA

### Community 155 - "ArquitecturaCapasTest"
Cohesion: 0.12
Nodes (10): IRepositorioUsuarios, ArquitecturaCapasTest, Regla, ADR-005 Orden estricto de capas: GUI → Capa de Servicios → Modelo de dominio → Base de datos, Alternativas consideradas, Consecuencias, Contexto, Contraste del plan de CU-ACC-005 con esta regla (+2 more)

### Community 160 - "CorreoEnviado"
Cohesion: 0.19
Nodes (3): NotificadorCorreo, CorreoEnviado, ServicioVerificacionCorreo

### Community 162 - "ChibchaWeb · Interfaz gráfica de escritorio (Java Swing)"
Cohesion: 0.25
Nodes (7): ChibchaWeb · Interfaz gráfica de escritorio (Java Swing), Cobertura de casos de uso → pantallas, Cuentas de demostración (contraseña `Chibcha2026*`), Estructura de paquetes, Requisitos y ejecución, Simulación de errores, Verificación

### Community 167 - "ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación"
Cohesion: 0.33
Nodes (5): ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación, Alternativas consideradas, Consecuencias, Contexto, Decisión

## Ambiguous Edges - Review These
- `Decision: Intentos fallidos < 3?` → `MAX_INTENTOS verificacion = 3`  [AMBIGUOUS]
  docs/modelo/secuencia/DS-ACC-006-realizar-autenticacion-en-dos-pasos.md · relation: semantically_similar_to
- `RF-11 Clasificar distribuidor Basico o Premium segun cantidad de dominios` → `Decision: ventas activas <= 100 -> Basico, si no -> Premium`  [AMBIGUOUS]
  docs/modelo/actividades/DA-DIST-007-clasificar-distribuidor.md · relation: rationale_for
- `DA-TCK-005 Resolver Ticket` → `Seleccion de estado Resuelto/No resuelto sin nodo de decision`  [AMBIGUOUS]
  docs/modelo/actividades/DA-TCK-005-resolver-ticket.md · relation: rationale_for
- `DA-DOM-001 Gestionar Dominios` → `CU-DOM-003 Transferir Dominio Existente`  [AMBIGUOUS]
  docs/modelo/actividades/DA-DOM-001-gestionar-dominios.md · relation: references

## Knowledge Gaps
- **224 isolated node(s):** `ACTIVA`, `INACTIVA`, `CREAR_DISTRIBUIDOR`, `CREAR_EMPLEADO`, `EDICION_CLIENTE` (+219 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 708 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **73 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ADR-002 Identificadores de casos de uso y diagramas` connect `Discrepancias del modelo` to `Exportador EA (ea_export.py)`, `Indice del modelo`?**
  _High betweenness centrality (0.078) - this node is a cross-community bridge._
- **What connects `ACTIVA`, `INACTIVA`, `CREAR_DISTRIBUIDOR` to the rest of the system?**
  _224 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Exportador EA (ea_export.py)` be split into smaller, more focused modules?**
  _Cohesion score 0.0852994555353902 - nodes in this community are weakly interconnected._
- **Why does `Matriz de trazabilidad` connect `Indice del modelo` to `Indice del modelo`, `EntidadBase`, `Actor Personal RR.HH.`, `CU-DOM-002 Solicitar Registro de Dominio`, `Discrepancias del modelo`, `EstadoTicket`, `GrupoPermisos`?**
  _High betweenness centrality (0.069) - this node is a cross-community bridge._
- **Should `Clientes y Consultas` be split into smaller, more focused modules?**
  _Cohesion score 0.05323653962492438 - nodes in this community are weakly interconnected._

### Low-confidence Hints
_AMBIGUOUS edges — the extractor was unsure. Verify before acting on these._

- **What is the exact relationship between `Decision: Intentos fallidos < 3?` and `MAX_INTENTOS verificacion = 3`?**
  _Edge tagged AMBIGUOUS (relation: semantically_similar_to) - confidence is low._
- **What is the exact relationship between `RF-11 Clasificar distribuidor Basico o Premium segun cantidad de dominios` and `Decision: ventas activas <= 100 -> Basico, si no -> Premium`?**
  _Edge tagged AMBIGUOUS (relation: rationale_for) - confidence is low._