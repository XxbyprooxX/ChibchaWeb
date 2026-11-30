# Graph Report - ChibchaWeb  (2026-11-30)

## Corpus Check
- 438 files · ~156,525 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 9 file(s) not represented in the graph (top: (none) 2, .properties 2, .jsonl 1)

## Summary
- 3494 nodes · 10470 edges · 163 communities (90 shown, 73 thin omitted)
- Extraction: 83% EXTRACTED · 17% INFERRED · 0% AMBIGUOUS · INFERRED: 1734 edges (avg confidence: 0.87)
- Token cost: 667,925 input · 0 output

## Graph Freshness
- Built from commit: `9ff7c390`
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
- App.java
- CuAcc006RealizarAutenticacionEnDosPasosTest
- Discrepancias del modelo
- Carga de Interfaz y Acceso
- Autenticacion en Dos Pasos
- CU-ACC-005 Validar Datos
- ServiciosPresentacion
- CatalogoBase
- Rol
- ExcepcionBaseDatos.java
- javax.swing.JPanel
- Servidores MCP
- PersonaContratoTest.java
- Permiso
- Migracion de Datos
- GrupoPermisos
- Tema.java
- MigrarDatosPanel
- SolicitudDominio
- .main
- Modulo
- Distribuidor
- CatalogoBase
- Vista
- .servicios
- ComparadorCeldas
- Navegador
- Usuario
- .cuAcc005_conRepositoriosJpa
- SitioWeb
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil
- Componentes.java
- .persona
- MapeadorJpa
- .confirmar
- org.junit.jupiter.api.Test
- .FormularioCobroDialog
- Empleado
- .fuente
- TarjetaCredito
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor
- Criterio
- ServicioPerfiles
- IPasarelaPago
- CampoClave
- .seleccionar
- EnsambladorPersona
- Override
- Boton
- SitioWeb
- ChequeComision
- Ticket
- Componentes
- .FormularioCobroDialog
- RepositoriosJpaTest.java
- Usuario
- .conectado
- Plan CU-ACC-006 Realizar Autenticación en Dos Pasos
- ServiciosSimulados
- LoteMigracion
- java.awt.Component
- Venta
- Persona
- DS-ACC-002 Iniciar Sesion
- DS-ACC-006 Realizar Autenticacion en Dos Pasos
- FormularioPerfil
- PuertoEliminarPerfilCliente
- Cargo
- .alMostrar
- PuertoVerificacionCorreo
- CU-DOM-002 Solicitar Registro de Dominio
- ValidarDatos
- ModeloTabla
- objects
- AlmacenSimulado
- .conectar
- EstadoTicket
- RepositoriosJpaTest.java
- IniciarSesionControlador.java
- .sembrar
- .mostrarSeleccion
- Tono
- FranquiciaTarjeta
- EstadoCargo
- ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades
- IRepositorioPersonas
- TarjetaCredito
- ServicioVerificacionCorreo
- OyenteDocumento
- CatalogosPerfil
- SolicitudEliminacion
- .componerServicios
- .tonoPara
- Empleado
- EstadoCuenta
- PuertoCrearPerfilDistribuidor
- PuertoSolicitarRegistroDominio
- Pagador
- RepositoriosEnMemoria
- RolJpa
- ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación
- DetallePersonaDialog.java
- persistence
- PuertoCrearPerfilEmpleado
- ConsultaPersonasPanel
- DistribuidorJpa
- EmpleadoJpa
- .crear
- PuertoEscalarTicket
- PuertoGenerarTicket
- SitioWebJpa
- TokenSeguridad
- ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado
- ADR-005 Orden estricto de capas: GUI → Capa de Servicios → Modelo de dominio → Base de datos
- BordeCampo
- .ventanaDe
- PuertoRecuperarContrasena
- Tipo
- .convertir
- PuertoResolverTicket
- ParametroSistemaJpa
- PuertoTransferirDominio

## God Nodes (most connected - your core abstractions)
1. `Usuario` - 87 edges
2. `Navegador` - 86 edges
3. `ServicioPerfiles` - 59 edges
4. `Cliente` - 53 edges
5. `Indice del modelo` - 48 edges
6. `AlmacenDatos` - 46 edges
7. `Persona` - 45 edges
8. `Distribuidor` - 45 edges
9. `ServiciosPresentacion` - 44 edges
10. `Ticket` - 42 edges

## Surprising Connections (you probably didn't know these)
- `Decisión` --references--> `App`  [INFERRED]
  docs/adr/ADR-003-reutilizar-gui-swing.md → app/src/main/java/edu/udistrital/ChibchaWeb/App.java
- `Contraste del plan de CU-ACC-005 con esta regla` --references--> `IRepositorioUsuarios`  [INFERRED]
  docs/adr/ADR-005-orden-estricto-de-capas.md → app/src/main/java/edu/udistrital/ChibchaWeb/domain/repositories/IRepositorioUsuarios.java
- `Cobertura de casos de uso → pantallas` --references--> `ValidadorDatos`  [INFERRED]
  docs/gui/README-chibchaweb-gui.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/simulado/servicio/ValidadorDatos.java
- `Matriz` --references--> `BandejaCorreoSimulada`  [INFERRED]
  docs/trazabilidad/CU-ACC-006.md → app/src/main/java/edu/udistrital/ChibchaWeb/infrastructure/external/BandejaCorreoSimulada.java
- `3. Archivos (con P1 = A, P2 = a, P3 = i)` --references--> `VerificacionCorreoDesdeLaGuiTest`  [INFERRED]
  docs/planes/plan-cu-acc-006.md → app/src/test/java/edu/udistrital/ChibchaWeb/integration/VerificacionCorreoDesdeLaGuiTest.java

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

## Communities (163 total, 73 thin omitted)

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

### Community 13 - "App.java"
Cohesion: 0.06
Nodes (27): CodigoVerificacionCorreo, CODIGO_ENVIADO, CODIGO_INVALIDO, CORREO_VERIFICADO, ERROR_DATOS, ERROR_RED, INTENTOS_AGOTADOS, LIMITE_ENVIOS (+19 more)

### Community 14 - "CuAcc006RealizarAutenticacionEnDosPasosTest"
Cohesion: 0.11
Nodes (5): VerificacionEnCurso, VerificacionCorreoControlador, CuAcc006RealizarAutenticacionEnDosPasosTest, NotificadorFalso, RelojAjustable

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
Cohesion: 0.10
Nodes (7): ServiciosConCasosDeUso, PuertoCrearPerfil, PuertoConsultarTickets, PuertoIniciarSesion, PuertoOrdenarEliminacionPerfilCliente, PuertoValidarDatos, ServiciosPresentacion

### Community 20 - "CatalogoBase"
Cohesion: 0.14
Nodes (9): PruebasFuncionalesTest, 1. Qué se construye (resumen), 2. Flujos derivados de DA-ACC-005 (ADR-004), 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`), 4. Archivos por capa, 5. Tests, 6. Dependencias, 7. Resultado (+1 more)

### Community 21 - "Rol"
Cohesion: 0.10
Nodes (8): AreaEmpleado, Rol, ADMINISTRADOR, CLIENTE, DISTRIBUIDOR, EMPLEADO, RRHH, SOPORTE

### Community 23 - "javax.swing.JPanel"
Cohesion: 0.13
Nodes (10): PanelAcceso, PanelMarca, CrearPerfilPanel, IniciarSesionPanel, InicioAccesoPanel, MarcoAcceso, RecuperarContrasenaPanel, SolicitarRegistroDominioPanel (+2 more)

### Community 24 - "Servidores MCP"
Cohesion: 0.33
Nodes (6): EA_QEA_PATH, MEMORY_FILE_PATH, npx, enterprise-architect, memory, @modelcontextprotocol/server-memory

### Community 25 - "PersonaContratoTest.java"
Cohesion: 0.13
Nodes (4): Cliente, Direccion, InformeEstructura, PersonaContratoTest

### Community 26 - "Permiso"
Cohesion: 0.10
Nodes (4): GrupoPermisos, ModuloSistema, Permiso, PermisoSimple

### Community 27 - "Migracion de Datos"
Cohesion: 0.40
Nodes (6): Actor Administrador, CU-MIG-001 Gestionar Migracion de Datos, RF-27 Migrar los registros del sistema legado a la nueva version, CU-MIG-002 Migrar Datos de Sistema Anterior, CU-MIG-003 Verificar Datos Insertados, RF-28 Validar los registros de hosting migrados

### Community 28 - "GrupoPermisos"
Cohesion: 0.14
Nodes (25): AlcancePermiso, AreaEmpleado, AsignacionPermiso, Empleado, EstadoCuenta, GrupoPermisos, ModuloSistema, Paquete Acceso y Seguridad (+17 more)

### Community 57 - "SolicitudDominio"
Cohesion: 0.06
Nodes (12): Dominio, EstadoSolicitudDominio, ENVIADA, PENDIENTE, RECHAZADA, REGISTRADA, OpcionDominio, SolicitudDominio (+4 more)

### Community 58 - ".main"
Cohesion: 0.05
Nodes (17): BarraLateral, PanelAplicacion, VentanaPrincipal, Sesion, CapturasPantallas, ChibchaWeb · Interfaz gráfica de escritorio (Java Swing), Cobertura de casos de uso → pantallas, Cuentas de demostración (contraseña `Chibcha2026*`) (+9 more)

### Community 59 - "Modulo"
Cohesion: 0.08
Nodes (12): ElementoMenu, java.awt.event.MouseAdapter, Modulo, CLIENTES, CONSULTAS, DISTRIBUIDORES, DOMINIOS, EMPLEADOS (+4 more)

### Community 60 - "Distribuidor"
Cohesion: 0.17
Nodes (4): CategoriaDistribuidor, Distribuidor, ServicioComisiones, DetalleComision

### Community 61 - "CatalogoBase"
Cohesion: 0.14
Nodes (7): AlcancePermiso, PROPIO, TODOS, AreaEmpleado, CatalogoBase, Rol, IRepositorioAreasEmpleado

### Community 62 - "Vista"
Cohesion: 0.10
Nodes (6): EncabezadoVista, SelectorPersonas, Rutas, Vista, VistaSeleccionDetalle, GestionPagosPanel

### Community 64 - "ComparadorCeldas"
Cohesion: 0.06
Nodes (12): BarraDesplazamientoUI, ComparadorCeldas, PanelDesplazable, PestanasUI, PanelTarjeta, 1.2 Resultado alcanzado, 1.3 Origen de los requisitos: qué se extrajo del modelo `.qea`, 1.4.1 Rol de cada archivo: `app`, `ui.tema`, `ui.navegacion`, `ui.principal` (+4 more)

### Community 65 - "Navegador"
Cohesion: 0.11
Nodes (11): Navegador, GestionClientePanel, SolicitudesEliminacionPanel, GestionConsultasPanel, GestionDistribuidoresPanel, SolicitudesDominioPanel, GestionMigracionPanel, VerificarDatosPanel (+3 more)

### Community 66 - "Usuario"
Cohesion: 0.05
Nodes (10): IniciarSesion, EntidadBase, Sesion, Usuario, IRepositorioUsuarios, CuAcc002IniciarSesionTest, PermisosYCuentaTest, Diferencias DS-ACC-002 ↔ código / plan (+2 more)

### Community 68 - "SitioWeb"
Cohesion: 0.14
Nodes (5): PeriodoPago, PlanHosting, SitioWeb, IRepositorioPeriodosPago, IRepositorioPlanesHosting

### Community 69 - "edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil"
Cohesion: 0.12
Nodes (4): PuertoModificarPerfilCliente, ValidarDatosControlador, ValidacionMapper, VistaCrearPerfil

### Community 70 - "Componentes.java"
Cohesion: 0.10
Nodes (7): PanelVacio, BarraSuperior, OrdenarEliminacionPanel, MigrarDatosPanel, ConsultarTicketsPanel, GenerarTicketPanel, ResolverTicketDialog

### Community 73 - ".confirmar"
Cohesion: 0.12
Nodes (9): CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA, ResultadoValidacion, VistaModificarPerfil (+1 more)

### Community 74 - "org.junit.jupiter.api.Test"
Cohesion: 0.15
Nodes (7): DatosPerfil, SolicitudValidacion, TipoPerfil, CLIENTE, DISTRIBUIDOR, EMPLEADO, CuAcc005ValidarDatosTest

### Community 79 - "edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor"
Cohesion: 0.10
Nodes (6): PuertoEliminarPerfilDistribuidor, PuertoListaDistribuidores, PuertoModificarPerfilDistribuidor, EliminarDistribuidorPanel, GenerarChequePanel, ModificarDistribuidorPanel

### Community 80 - "Criterio"
Cohesion: 0.11
Nodes (10): PuertoConsultas, ExcepcionBaseDatos, ServicioConsultas, Criterio, CORREO, IDENTIFICACION, NOMBRE, TELEFONO (+2 more)

### Community 81 - "ServicioPerfiles"
Cohesion: 0.11
Nodes (10): DatosPerfil, Seguridad, ServicioPagos, ServicioPerfiles, ValidadorDatos, 1.4.4 Rol de cada archivo: `modelo` y `servicio`, 5.1 Reglas de negocio implementadas, DS-ACC-004 Crear Perfil (`CrearPerfilPanel.confirmar`) (+2 more)

### Community 82 - "IPasarelaPago"
Cohesion: 0.15
Nodes (7): IPasarelaPago, PasarelaPagoSimulada, PasarelaPagoFalsa, VerificarTarjetaTest, Diagrama (Mermaid, guía para dibujarlo en EA), DS-ACC-005 Validar Datos — especificación para la v16 (desde el código), Líneas de vida (de izquierda a derecha)

### Community 83 - "CampoClave"
Cohesion: 0.17
Nodes (3): CampoClave, FocusAdapter, FocusAdapter

### Community 84 - ".seleccionar"
Cohesion: 0.06
Nodes (5): Direccion, Persona, TipoIdentificacion, DetallesPersona, Iteración 2: infraestructura de la interfaz

### Community 86 - "Override"
Cohesion: 0.13
Nodes (6): javax.swing.plaf.basic.BasicProgressBarUI, BordeCampo, java.awt.event.FocusAdapter, DefaultListCellRenderer, DefaultTableCellRenderer, DefaultTableCellRenderer

### Community 87 - "Boton"
Cohesion: 0.19
Nodes (8): Boton, Variante, ACENTO, EXITO, FANTASMA, PELIGRO, PRIMARIO, SECUNDARIO

### Community 88 - "SitioWeb"
Cohesion: 0.07
Nodes (4): ItemCatalogo, PeriodoPago, PlanHosting, SitioWeb

### Community 89 - "ChequeComision"
Cohesion: 0.20
Nodes (3): ChequeComision, ChequeDialog, LienzoCheque

### Community 90 - "Ticket"
Cohesion: 0.08
Nodes (10): EstadoTicket, NO_RESUELTO, PENDIENTE, RESUELTO, NivelSoporte, Ticket, ServicioSoporte, FiltroTickets (+2 more)

### Community 91 - "Componentes"
Cohesion: 0.11
Nodes (5): Componentes, 1.1 Objetivo inicial, 5.6 Restricciones técnicas que no deben romperse, 5.7 Dependencias y entorno, Iteración 4: primera verificación visual (arnés de capturas, 72 imágenes)

### Community 92 - ".FormularioCobroDialog"
Cohesion: 0.28
Nodes (3): PuertoCargarPago, CargarPagoPanel, FormularioCobroDialog

### Community 93 - "RepositoriosJpaTest.java"
Cohesion: 0.05
Nodes (5): Reloj, VerificarTarjeta, RelojDelSistema, RelojFijo, IniciarSesionDesdeLaGuiTest

### Community 94 - "Usuario"
Cohesion: 0.09
Nodes (8): EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION, Usuario, AlmacenDatos, ServicioAutenticacion

### Community 96 - "Plan CU-ACC-006 Realizar Autenticación en Dos Pasos"
Cohesion: 0.10
Nodes (13): Cambios respecto a DS-ACC-002 v15 (E1–E9, decisión (b)), DS-ACC-002 Iniciar Sesión — especificación para la v16 (desde el código), DS-ACC-004 y DS-ACC-006 — cambios para la v16 (desde el código), DS-ACC-006 Realizar Autenticación en Dos Pasos (`VerificacionCorreoDialog`), Especificación de la v16 del modelo (diagramas de secuencia desde el código), 1. Qué dice el modelo (resumen), 3. Archivos (con P1 = A, P2 = a, P3 = i), 4. Pruebas (un test por flujo y por rama del DA / fragmento del DS) (+5 more)

### Community 97 - "ServiciosSimulados"
Cohesion: 0.09
Nodes (12): PuertoCrearPerfil, PuertoHistorialCobros, PuertoModificarPerfilCliente, PuertoSolicitudesDominio, ServiciosSimulados, Fase 0. Decisiones previas (resueltas), Fase 1. Importar la GUI sin cambios visuales (hecha), Fase 2. Extraer interfaces de servicio (hecha) (+4 more)

### Community 98 - "LoteMigracion"
Cohesion: 0.05
Nodes (8): PuertoMigracion, EstadoMigracion, COMPLETADA, CON_ERRORES, EN_PROCESO, LoteMigracion, RegistroMigrado, ServicioMigracion

### Community 99 - "java.awt.Component"
Cohesion: 0.17
Nodes (4): Mensajes, VistaEliminarPerfil, 3.2 Capa de servicios simulada, 5.4 Manejo de excepciones y mensajes

### Community 100 - "Venta"
Cohesion: 0.14
Nodes (4): EstadoVenta, ACTIVA, INACTIVA, Venta

### Community 102 - "DS-ACC-002 Iniciar Sesion"
Cohesion: 0.35
Nodes (14): BarraLateral, BarraSuperior, DS-ACC-002 Iniciar Sesion, IniciarSesionPanel, InicioAccesoPanel, Modulo, Navegador, PanelAcceso (+6 more)

### Community 103 - "DS-ACC-006 Realizar Autenticacion en Dos Pasos"
Cohesion: 0.26
Nodes (12): ExcepcionNegocio, Mensajes, Seguridad, ServicioAutenticacion, CrearPerfilPanel, VerificacionCorreoDialog, Componentes, NotificadorCorreo.CorreoEnviado (+4 more)

### Community 104 - "FormularioPerfil"
Cohesion: 0.08
Nodes (10): FormularioPerfil, Modo, CREAR_DISTRIBUIDOR, CREAR_EMPLEADO, EDICION_CLIENTE, EDITAR_DISTRIBUIDOR, EDITAR_EMPLEADO, REGISTRO_CLIENTE (+2 more)

### Community 108 - "PuertoVerificacionCorreo"
Cohesion: 0.25
Nodes (3): PuertoVerificacionCorreo, VerificacionCorreoDialog, VerificacionCorreoDesdeLaGuiTest

### Community 109 - "CU-DOM-002 Solicitar Registro de Dominio"
Cohesion: 0.12
Nodes (25): CU fuera de alcance (contrato, clausula segunda), CU-MIG-001..003 sin diagrama de actividades, EstadoMigracion, EstadoSolicitudDominio, LoteMigracion, OpcionDominio, Paquete Dominios, Paquete Migracion de Datos (+17 more)

### Community 111 - "ModeloTabla"
Cohesion: 0.08
Nodes (4): Avatar, ModeloTabla, MouseAdapter, GestionDominiosPanel

### Community 115 - "EstadoTicket"
Cohesion: 0.36
Nodes (11): EstadoEnAtencion, EstadoNoResuelto, EstadoPendiente, EstadoResuelto, EstadoTicket, NivelSoporte, Paquete Soporte Tecnico, Ticket (+3 more)

### Community 116 - "RepositoriosJpaTest.java"
Cohesion: 0.14
Nodes (4): AccesoJpa, RepositorioParametrosJpa, RepositorioPersonasJpa, RepositorioUsuariosJpa

### Community 117 - "IniciarSesionControlador.java"
Cohesion: 0.07
Nodes (21): CodigoInicioSesion, CREDENCIALES_INVALIDAS, CUENTA_BLOQUEADA, CUENTA_INACTIVA, CUENTA_NO_VERIFICADA, ERROR_CONEXION_BD, SESION_INICIADA, DatosSesion (+13 more)

### Community 118 - ".sembrar"
Cohesion: 0.15
Nodes (4): AsignacionPermisoJpa, ModuloSistemaJpa, PermisoJpa, RepositoriosJpaTest

### Community 120 - "Tono"
Cohesion: 0.25
Nodes (7): Tono, ACENTO, ADVERTENCIA, ERROR, EXITO, INFO, NEUTRO

### Community 122 - "EstadoCargo"
Cohesion: 0.22
Nodes (4): EstadoCargo, APROBADO, PENDIENTE, RECHAZADO

### Community 123 - "ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades"
Cohesion: 0.33
Nodes (5): ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 125 - "TarjetaCredito"
Cohesion: 0.06
Nodes (13): CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA, ResultadoValidacion, FranquiciaTarjeta (+5 more)

### Community 128 - "CatalogosPerfil"
Cohesion: 0.10
Nodes (7): CatalogosPerfil, CategoriaDistribuidor, NivelSoporte, TipoIdentificacion, IRepositorioCategoriasDistribuidor, IRepositorioNivelesSoporte, IRepositorioTiposIdentificacion

### Community 129 - "SolicitudEliminacion"
Cohesion: 0.08
Nodes (7): Cliente, EstadoSolicitudEliminacion, ATENDIDA, CANCELADA, PENDIENTE, SolicitudEliminacion, ConsultarClientePanel

### Community 133 - "EstadoCuenta"
Cohesion: 0.33
Nodes (5): EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION

### Community 139 - "RolJpa"
Cohesion: 0.17
Nodes (3): AreaEmpleadoJpa, RolJpa, UsuarioJpa

### Community 140 - "ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación"
Cohesion: 0.33
Nodes (5): ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 141 - "DetallePersonaDialog.java"
Cohesion: 0.08
Nodes (8): Insignia, MenuOpciones, Tile, PanelDetalle, PanelTarjeta, TarjetaMetrica, Formatos, DetallePersonaDialog

### Community 142 - "persistence"
Cohesion: 0.11
Nodes (5): DireccionJpa, FranquiciaTarjetaJpa, PersonaJpa, TarjetaCreditoJpa, TipoIdentificacionJpa

### Community 150 - "SitioWebJpa"
Cohesion: 0.11
Nodes (4): ClienteJpa, PeriodoPagoJpa, PlanHostingJpa, SitioWebJpa

### Community 151 - "TokenSeguridad"
Cohesion: 0.10
Nodes (10): LectorParametros, TipoToken, RECUPERACION_CREDENCIAL, VERIFICACION_CORREO, TokenSeguridad, TokenSeguridadTest, Apertura y primer envío, Formulario: `loop [mientras el diálogo modal esté visible]` con `alt` por la opción elegida (+2 more)

### Community 152 - "ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente"
Cohesion: 0.33
Nodes (5): ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 153 - "edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado"
Cohesion: 0.14
Nodes (5): PuertoEliminarPerfilEmpleado, PuertoListaEmpleados, PuertoModificarPerfilEmpleado, EliminarEmpleadoPanel, ModificarEmpleadoPanel

### Community 155 - "ADR-005 Orden estricto de capas: GUI → Capa de Servicios → Modelo de dominio → Base de datos"
Cohesion: 0.19
Nodes (9): ArquitecturaCapasTest, Regla, ADR-005 Orden estricto de capas: GUI → Capa de Servicios → Modelo de dominio → Base de datos, Alternativas consideradas, Consecuencias, Contexto, Contraste del plan de CU-ACC-005 con esta regla, Correspondencia con los paquetes del modelo v15 (+1 more)

### Community 158 - ".ventanaDe"
Cohesion: 0.10
Nodes (18): 2. Bitácora detallada de cambios (iteración por iteración), 3.3 Estética y Look & Feel, 3.4 Datos y estructuras, 3.5 Metodología de verificación, 3. Justificación de decisiones técnicas y metodológicas, 4. Enfoques descartados y errores resueltos, 5.2 Matriz de acceso por rol (RF-31), 5.3 Supuestos tomados donde el modelo no era explícito (+10 more)

### Community 160 - "Tipo"
Cohesion: 0.40
Nodes (5): Tipo, ADVERTENCIA, ERROR, EXITO, INFO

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
- **220 isolated node(s):** `CODIGO_ENVIADO`, `CORREO_VERIFICADO`, `CODIGO_INVALIDO`, `LIMITE_ENVIOS`, `ERROR_RED` (+215 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 689 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **73 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ADR-002 Identificadores de casos de uso y diagramas` connect `Discrepancias del modelo` to `Exportador EA (ea_export.py)`, `Indice del modelo`?**
  _High betweenness centrality (0.093) - this node is a cross-community bridge._
- **What connects `CODIGO_ENVIADO`, `CORREO_VERIFICADO`, `CODIGO_INVALIDO` to the rest of the system?**
  _220 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Exportador EA (ea_export.py)` be split into smaller, more focused modules?**
  _Cohesion score 0.0852994555353902 - nodes in this community are weakly interconnected._
- **Why does `Matriz de trazabilidad` connect `Indice del modelo` to `Indice del modelo`, `EntidadBase`, `Actor Personal RR.HH.`, `CU-DOM-002 Solicitar Registro de Dominio`, `Discrepancias del modelo`, `EstadoTicket`, `GrupoPermisos`?**
  _High betweenness centrality (0.087) - this node is a cross-community bridge._
- **Should `Clientes y Consultas` be split into smaller, more focused modules?**
  _Cohesion score 0.05323653962492438 - nodes in this community are weakly interconnected._

### Low-confidence Hints
_AMBIGUOUS edges — the extractor was unsure. Verify before acting on these._

- **What is the exact relationship between `Decision: Intentos fallidos < 3?` and `MAX_INTENTOS verificacion = 3`?**
  _Edge tagged AMBIGUOUS (relation: semantically_similar_to) - confidence is low._
- **What is the exact relationship between `RF-11 Clasificar distribuidor Basico o Premium segun cantidad de dominios` and `Decision: ventas activas <= 100 -> Basico, si no -> Premium`?**
  _Edge tagged AMBIGUOUS (relation: rationale_for) - confidence is low._