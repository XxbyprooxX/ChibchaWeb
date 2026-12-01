# Graph Report - ChibchaWeb  (2026-11-30)

## Corpus Check
- 510 files · ~181,165 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 9 file(s) not represented in the graph (top: (none) 2, .properties 2, .jsonl 1)

## Summary
- 4134 nodes · 13542 edges · 189 communities (110 shown, 79 thin omitted)
- Extraction: 84% EXTRACTED · 16% INFERRED · 0% AMBIGUOUS · INFERRED: 2188 edges (avg confidence: 0.86)
- Token cost: 667,925 input · 0 output

## Graph Freshness
- Built from commit: `16c26b0d`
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
- Usuario
- Rol
- Discrepancias del modelo
- Carga de Interfaz y Acceso
- Autenticacion en Dos Pasos
- CU-ACC-005 Validar Datos
- AlmacenDatos
- Plan CU-ACC-005 Validar Datos
- DatosInicialesDesdeGui
- list
- SitioWeb
- Servidores MCP
- ServicioPerfiles
- Permiso
- Migracion de Datos
- GrupoPermisos
- Ticket
- ValidarDatos
- OrdenarEliminacionPerfil
- Boton
- SolicitudEliminacion
- Distribuidor
- SolicitudDominio
- .main
- RecuperarContrasenaPanel
- SitioWeb
- Modulo
- Criterio
- Cargo
- Persona
- ConsultarTicketsPanel.java
- ModificarEmpleadoPanel
- Matriz
- PuertoCatalogos
- persistence
- Boton
- AlmacenDatos
- MapeadorJpa
- ChibchaWeb · Interfaz gráfica de escritorio (Java Swing)
- VerificacionEnCurso
- ChequeComision
- TarjetaCredito
- .fuente
- NotificadorCorreo
- Distribuidor
- list
- ResultadoInicioSesion
- .lasVerificacionesFuncionalesDeLaGuiPasan
- java.awt.Component
- Persona
- RepositoriosAlmacenGui
- .validar
- CuAcc005ValidarDatosTest
- TarjetaCredito
- .cargarPago
- 4. Archivos por capa (≈ 35)
- PuertoEliminarPerfilEmpleado
- PuertoResumen
- EmpleadoJpa
- CuAcc004CrearPerfilTest
- RepositoriosAlmacenGui.java
- OyenteDocumento
- CuAcc003RecuperarContrasenaTest
- DS-ACC-004 Crear Perfil — especificación para la v16 (desde el código)
- Override
- LoteMigracion
- .fabrica
- RegistroMigrado
- CodigoResultadoValidacion
- 2. Bitácora detallada de cambios (iteración por iteración)
- Empleado
- App.java
- ServiciosSimulados
- Cliente
- Plan CU-ACC-006 Realizar Autenticación en Dos Pasos
- .aSolicitud
- ServiciosPresentacion
- .alMostrar
- Rol
- ArquitecturaCapasTest.java
- DS-ACC-002 Iniciar Sesion
- DS-ACC-006 Realizar Autenticacion en Dos Pasos
- .cargar
- db
- .ejecutar
- Venta
- .esCredencialSegura
- Rol
- Tono
- CategoriaDistribuidor
- DS-ACC-002 Iniciar Sesión — especificación para la v16 (desde el código)
- Plan de migración de la GUI Swing (ADR-003)
- NotificadorFalso
- TransicionGuiPostgreSQLTest
- RepositorioPersonasJpa
- IRepositorioUsuarios
- RepositoriosJpaTest
- java.awt.Rectangle
- CategoriaDistribuidor
- EstadoTicket
- Variante
- ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades
- EstadoMigracion
- DatosPerfil
- SolicitudEliminacion
- DS-ACC-006 Realizar Autenticación en Dos Pasos — especificación para la v16 (desde el código)
- DS-ACC-005 Validar Datos — especificación para la v16 (desde el código)
- Plan CU-ACC-004 Crear Perfil
- Plan CU-ACC-001 Cargar Interfaz
- modelo-v16/README.md
- .done
- ServiciosConCasosDeUso.java
- Tipo
- VerificacionCorreoControlador
- SitioWebJpa
- objects
- Componentes.java
- VentanaPrincipal
- OyenteDocumento
- TokenSeguridadJpa
- App.java
- VerificacionCorreoDesdeLaGuiTest
- TokenSeguridad
- ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente
- ArquitecturaCapasTest
- BordeCampo
- ClienteJpa
- CodigoRecuperacion
- ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación
- ChibchaWeb
- CodigoVerificacionCorreo
- trazabilidad/README.md
- .componerServicios
- CatalogoBase
- PuertoMigracion
- ConsultarEmpleadoPanel
- ServicioComisiones
- ComparadorCeldas
- .VistaEliminarPerfil
- VerificarTarjetaTest
- ParametroSistemaJpa
- .unParametroNoNumericoEsUnCatalogoIncompleto
- .convertir
- java.awt.event.MouseAdapter
- Trazabilidad CU-ACC-005 Validar Datos

## God Nodes (most connected - your core abstractions)
1. `Usuario` - 135 edges
2. `Navegador` - 98 edges
3. `Boton` - 74 edges
4. `AlmacenDatos` - 71 edges
5. `ExcepcionBaseDatos` - 69 edges
6. `Persona` - 67 edges
7. `PanelTarjeta` - 66 edges
8. `Componentes` - 64 edges
9. `Vista` - 63 edges
10. `Tema` - 62 edges

## Surprising Connections (you probably didn't know these)
- `Decisión` --references--> `App`  [INFERRED]
  docs/adr/ADR-003-reutilizar-gui-swing.md → app/src/main/java/edu/udistrital/ChibchaWeb/App.java
- `3. Archivos (con P1 = A, P2 = a, P3 = i)` --references--> `VerificacionCorreoDesdeLaGuiTest`  [INFERRED]
  docs/planes/plan-cu-acc-006.md → app/src/test/java/edu/udistrital/ChibchaWeb/integration/VerificacionCorreoDesdeLaGuiTest.java
- `2. Decisiones que necesito` --references--> `IRepositorioParametros`  [INFERRED]
  docs/planes/plan-cu-acc-001.md → app/src/main/java/edu/udistrital/ChibchaWeb/modelo/dominio/repositories/IRepositorioParametros.java
- `3. Archivos (con Q1 = a, Q2 = a)` --references--> `CuAcc004CrearPerfilTest`  [INFERRED]
  docs/planes/plan-cu-acc-004.md → app/src/test/java/edu/udistrital/ChibchaWeb/acceptance/CuAcc004CrearPerfilTest.java
- `3. Archivos` --references--> `SolicitudEliminacionJpa`  [INFERRED]
  docs/planes/plan-cu-cli.md → app/src/main/java/edu/udistrital/ChibchaWeb/modelo/persistencia/entidades/SolicitudEliminacionJpa.java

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

## Communities (189 total, 79 thin omitted)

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
Cohesion: 0.10
Nodes (42): Solo 4 CU con DS obtenido de GUI Swing previa, Cargo, Cliente, Direccion, Dominio, Empleado, EntidadBase, EstadoCargo (+34 more)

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
Cohesion: 0.10
Nodes (44): Actor Cliente, Actor Personal Soporte Tecnico, Actor Usuario, CU-ACC-001 Cargar Interfaz, CU-ACC-003 Recuperar Contrasena, CU-ACC-005 Validar Datos, CU-ACC-006 Realizar Autenticacion en Dos Pasos, CU-CLI-001 Gestionar Perfil Cliente (+36 more)

### Community 8 - "Gestion de Dominios"
Cohesion: 0.15
Nodes (19): DA-DOM-001 Gestionar Dominios, DA-DOM-002 Solicitar Registro de Dominio, Almacen Cliente (datastore), Decision: Datos validos? (DA-DOM-002), DomCliente (CentralBufferNode), Enviar archivo XML al registrador, Evento: El registrador registra el dominio, Generar archivo XML (+11 more)

### Community 9 - "ADR-001 Stack tecnologico y arquitectura limpia"
Cohesion: 0.07
Nodes (22): Capa application, Capa domain, Capa infrastructure, Capa presentation, ChibchaWeb (sistema de hosting y dominios), Composition root edu.udistrital.ChibchaWeb.App, Java 25 + JPA/Hibernate 7.4 sin Spring, Nuevo_Modelado_and-CL_29_11_2026_v15.qea (+14 more)

### Community 10 - "Crear Perfil y Validacion"
Cohesion: 0.12
Nodes (17): Decision: Correo verificado?, DA-ACC-004 Crear Perfil, Datastore Cliente, Pin datosRegistro, Pin datosValidos, Decision: Intentos fallidos < 3?, Decision: Resultado? (validacion), DA-ACC-005 Validar Datos (+9 more)

### Community 11 - "Pagos con Tarjeta"
Cohesion: 0.19
Nodes (13): DA-PAG-001 Gestionar Pagos Y Facturacion, Buscar tarjeta segun ID, DA-PAG-002 Cargar Pago a Tarjeta de Credito, Datastore Cliente, Datastore Distribuidor, Decision: Pago aprobado? (Si/No), Enviar el cargo a la franquicia de la tarjeta (simulado), Actor Distribuidor (+5 more)

### Community 12 - "Actor Personal RR.HH."
Cohesion: 0.10
Nodes (39): Contrato (v9) vs modelo vigente (v15): inclusiones de ACC-005, CU fuera de alcance (contrato, clausula segunda), CU-MIG-001..003 sin diagrama de actividades, CategoriaDistribuidor, ChequeComision, Distribuidor, EstadoVenta, IteradorVentas (+31 more)

### Community 14 - "Rol"
Cohesion: 0.10
Nodes (7): EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION, Usuario, ServicioAutenticacion

### Community 15 - "Discrepancias del modelo"
Cohesion: 0.07
Nodes (28): CLAUDE.md - ChibchaWeb, Convencion de ramas y commits por CU, Convencion de identificadores (CU-, DS-, DA-, RNF-), Definicion de hecho, Estereotipos BCE -> capas, Etiqueta @trace, Flujo de trabajo por caso de uso (leer, huecos, plan, TDD, refactor, revisar, trazar), Grafo de conocimiento Graphify (+20 more)

### Community 16 - "Carga de Interfaz y Acceso"
Cohesion: 0.13
Nodes (19): Cargar Datos Iniciales De Empresa, DA-ACC-001 Cargar Interfaz, Mostrar opciones de acceso: Iniciar Sesion, Crear Perfil y Recuperar Contrasena, Decision: Credenciales Validas?, DA-ACC-002 Iniciar Sesion, Datastore Usuario, Evento: Error al conectar a la base de datos, Mostrar ventana principal con modulos habilitados segun el rol (+11 more)

### Community 17 - "Autenticacion en Dos Pasos"
Cohesion: 0.33
Nodes (5): Decision: Codigo valido?, DA-ACC-006 Realizar Autenticacion en dos pasos, Decision: Envios realizados < 5?, Generar Codigo de Verificacion, Decision: Opcion seleccionada? (Verificar/Reenviar/Cancelar)

### Community 18 - "CU-ACC-005 Validar Datos"
Cohesion: 0.11
Nodes (26): DA-EMP-001 Gestionar Empleado, DA-EMP-002 Crear Perfil Empleado, Almacen Empleado (datastore), Almacen Usuario (datastore), Decision: Resultado? (datosValidos, DA-EMP-002), DA-EMP-003 Modificar Perfil Empleado, Decision: Resultado? (datosValidos, DA-EMP-003), DA-EMP-004 Eliminar Perfil Empleado (+18 more)

### Community 20 - "Plan CU-ACC-005 Validar Datos"
Cohesion: 0.22
Nodes (8): 1. Qué se construye (resumen), 2. Flujos derivados de DA-ACC-005 (ADR-004), 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`), 4. Archivos por capa, 5. Tests, 6. Dependencias, 7. Resultado, Plan CU-ACC-005 Validar Datos

### Community 22 - "list"
Cohesion: 0.19
Nodes (4): ExcepcionBaseDatos, ExcepcionNegocio, ExcepcionRed, ServicioConsultas

### Community 23 - "SitioWeb"
Cohesion: 0.07
Nodes (4): ItemCatalogo, PeriodoPago, PlanHosting, SitioWeb

### Community 24 - "Servidores MCP"
Cohesion: 0.33
Nodes (6): EA_QEA_PATH, MEMORY_FILE_PATH, npx, enterprise-architect, memory, @modelcontextprotocol/server-memory

### Community 26 - "Permiso"
Cohesion: 0.10
Nodes (5): GrupoPermisos, ModuloSistema, Permiso, PermisoSimple, PermisosYCuentaTest

### Community 27 - "Migracion de Datos"
Cohesion: 0.40
Nodes (6): Actor Administrador, CU-MIG-001 Gestionar Migracion de Datos, RF-27 Migrar los registros del sistema legado a la nueva version, CU-MIG-002 Migrar Datos de Sistema Anterior, CU-MIG-003 Verificar Datos Insertados, RF-28 Validar los registros de hosting migrados

### Community 28 - "GrupoPermisos"
Cohesion: 0.12
Nodes (29): AlcancePermiso, AreaEmpleado, AsignacionPermiso, CatalogoBase, EstadoCuenta, GrupoPermisos, ModuloSistema, Paquete Acceso y Seguridad (+21 more)

### Community 29 - "Ticket"
Cohesion: 0.08
Nodes (3): NivelSoporte, Ticket, EscalarTicketDialog

### Community 32 - "ValidarDatos"
Cohesion: 0.09
Nodes (19): ValidarDatosControlador, CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA, ResultadoValidacion (+11 more)

### Community 33 - "OrdenarEliminacionPerfil"
Cohesion: 0.05
Nodes (28): EliminarPerfilClienteControlador, EspejoSolicitudesGui, OrdenarEliminacionControlador, IRepositorioSolicitudesEliminacion, BandejaCorreoSimulada, CorreoSimulado, CodigoSolicitudEliminacion, CLIENTE_NO_ENCONTRADO (+20 more)

### Community 35 - "SolicitudEliminacion"
Cohesion: 0.11
Nodes (5): EstadoSolicitudEliminacion, ATENDIDA, CANCELADA, PENDIENTE, SolicitudEliminacion

### Community 36 - "Distribuidor"
Cohesion: 0.10
Nodes (4): Distribuidor, ConsultarDistribuidorPanel, EliminarDistribuidorPanel, ModificarDistribuidorPanel

### Community 37 - "SolicitudDominio"
Cohesion: 0.09
Nodes (8): EstadoSolicitudDominio, ENVIADA, PENDIENTE, RECHAZADA, REGISTRADA, OpcionDominio, SolicitudDominio, ServicioDominios

### Community 40 - "SitioWeb"
Cohesion: 0.18
Nodes (3): PeriodoPago, PlanHosting, SitioWeb

### Community 41 - "Modulo"
Cohesion: 0.13
Nodes (12): Modulo, CLIENTES, CONSULTAS, DISTRIBUIDORES, DOMINIOS, EMPLEADOS, INICIO, MIGRACION (+4 more)

### Community 42 - "Criterio"
Cohesion: 0.07
Nodes (8): PuertoConsultas, Criterio, CORREO, IDENTIFICACION, NOMBRE, TELEFONO, TODOS, USUARIO

### Community 43 - "Cargo"
Cohesion: 0.05
Nodes (7): Cargo, EstadoCargo, APROBADO, PENDIENTE, RECHAZADO, Pagador, AlmacenSimulado

### Community 44 - "Persona"
Cohesion: 0.13
Nodes (3): Persona, TipoIdentificacion, EspejoPersonaGui

### Community 45 - "ConsultarTicketsPanel.java"
Cohesion: 0.06
Nodes (10): EstadoTicket, NO_RESUELTO, PENDIENTE, RESUELTO, FormularioPerfil, MigrarDatosPanel, VerificarDatosPanel, ConsultarTicketsPanel (+2 more)

### Community 47 - "Matriz"
Cohesion: 0.10
Nodes (3): ResultadoRecuperacion, LectorParametros, Matriz

### Community 48 - "PuertoCatalogos"
Cohesion: 0.08
Nodes (8): PuertoCatalogos, Modo, CREAR_DISTRIBUIDOR, CREAR_EMPLEADO, EDICION_CLIENTE, EDITAR_DISTRIBUIDOR, EDITAR_EMPLEADO, REGISTRO_CLIENTE

### Community 49 - "persistence"
Cohesion: 0.07
Nodes (7): CategoriaDistribuidorJpa, DireccionJpa, DistribuidorJpa, FranquiciaTarjetaJpa, PersonaJpa, TarjetaCreditoJpa, UsuarioJpa

### Community 55 - "Boton"
Cohesion: 0.07
Nodes (16): CampoTexto, EncabezadoVista, Insignia, PanelVacio, BarraSuperior, PanelAcceso, PanelMarca, Tema (+8 more)

### Community 56 - "AlmacenDatos"
Cohesion: 0.13
Nodes (3): IRepositorioPersonas, CopiaInicialEnLaGui, PersonasConEspejoGui

### Community 58 - "ChibchaWeb · Interfaz gráfica de escritorio (Java Swing)"
Cohesion: 0.25
Nodes (7): ChibchaWeb · Interfaz gráfica de escritorio (Java Swing), Cobertura de casos de uso → pantallas, Cuentas de demostración (contraseña `Chibcha2026*`), Estructura de paquetes, Requisitos y ejecución, Simulación de errores, Verificación

### Community 59 - "VerificacionEnCurso"
Cohesion: 0.20
Nodes (3): VerificacionesRecientes, VerificacionEnCurso, CuAcc006RealizarAutenticacionEnDosPasosTest

### Community 60 - "ChequeComision"
Cohesion: 0.23
Nodes (3): ChequeComision, ChequeDialog, LienzoCheque

### Community 61 - "TarjetaCredito"
Cohesion: 0.09
Nodes (4): FranquiciaTarjeta, TarjetaCredito, PasarelaPagoSimulada, TarjetaCreditoTest

### Community 62 - ".fuente"
Cohesion: 0.07
Nodes (3): Avatar, MouseAdapter, MouseAdapter

### Community 63 - "NotificadorCorreo"
Cohesion: 0.14
Nodes (3): CorreoEnviado, Seguridad, ServicioVerificacionCorreo

### Community 65 - "list"
Cohesion: 0.10
Nodes (35): Formatos, Sesion, Componentes, Mensajes, MenuOpciones, Tile, PanelDetalle, PanelTarjeta (+27 more)

### Community 66 - "ResultadoInicioSesion"
Cohesion: 0.11
Nodes (12): IniciarSesionControlador, PuertoSesionGui, CodigoInicioSesion, CREDENCIALES_INVALIDAS, CUENTA_BLOQUEADA, CUENTA_INACTIVA, CUENTA_NO_VERIFICADA, ERROR_CONEXION_BD (+4 more)

### Community 67 - ".lasVerificacionesFuncionalesDeLaGuiPasan"
Cohesion: 0.09
Nodes (3): ServicioPagos, ValidadorDatos, PruebasFuncionalesTest

### Community 69 - "java.awt.Component"
Cohesion: 0.08
Nodes (3): FiltroTickets, VerificacionCorreoDialog, Matriz

### Community 70 - "Persona"
Cohesion: 0.05
Nodes (10): Cliente, Pagador, Persona, TipoIdentificacion, Direccion, InformeEstructura, DatosPerfil, EnsambladorPersona (+2 more)

### Community 72 - "RepositoriosAlmacenGui"
Cohesion: 0.20
Nodes (4): RepositoriosAlmacenGui, ClaveConSal, IRepositorioPersonas, IRepositorioUsuarios

### Community 77 - "4. Archivos por capa (≈ 35)"
Cohesion: 0.29
Nodes (6): 1. Qué se construye, 2. Flujos derivados de DA-ACC-002 (ADR-004) y ramas de DS-ACC-002, 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`), 4. Archivos por capa (≈ 35), 5. Tests, Plan CU-ACC-002 Iniciar Sesión

### Community 78 - "PuertoEliminarPerfilEmpleado"
Cohesion: 0.21
Nodes (3): PuertoEliminarPerfilEmpleado, PuertoListaEmpleados, EliminarEmpleadoPanel

### Community 80 - "EmpleadoJpa"
Cohesion: 0.14
Nodes (3): AreaEmpleadoJpa, EmpleadoJpa, NivelSoporteJpa

### Community 85 - "DS-ACC-004 Crear Perfil — especificación para la v16 (desde el código)"
Cohesion: 0.22
Nodes (6): Diferencias con DS-ACC-004 v15 y con el modelo estructural (decisión (b) → v16), DS-ACC-004 Crear Perfil — especificación para la v16 (desde el código), Líneas de vida, Mensajes, Diferencias DS-ACC-004 v15 ↔ código, Trazabilidad CU-ACC-004 Crear Perfil

### Community 86 - "Override"
Cohesion: 0.11
Nodes (6): javax.swing.plaf.basic.BasicProgressBarUI, BordeCampo, java.awt.event.FocusAdapter, DefaultListCellRenderer, DefaultTableCellRenderer, DefaultTableCellRenderer

### Community 90 - "CodigoResultadoValidacion"
Cohesion: 0.16
Nodes (7): CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA, ResultadoValidacion

### Community 91 - "2. Bitácora detallada de cambios (iteración por iteración)"
Cohesion: 0.05
Nodes (42): 1.1 Objetivo inicial, 1.2 Resultado alcanzado, 1.3 Origen de los requisitos: qué se extrajo del modelo `.qea`, 1.4.1 Rol de cada archivo: `app`, `ui.tema`, `ui.navegacion`, `ui.principal`, 1.4.2 Rol de cada archivo: `ui.componentes`, 1.4.3 Rol de cada archivo: `ui.vistas`, 1.4.4 Rol de cada archivo: `modelo` y `servicio`, 1.4 Estructura definitiva del proyecto (+34 more)

### Community 92 - "Empleado"
Cohesion: 0.12
Nodes (4): AreaEmpleado, Empleado, NivelSoporte, IRepositorioNivelesSoporte

### Community 93 - "App.java"
Cohesion: 0.09
Nodes (4): App, UnidadPersistencia, RepositorioParametrosJpa, RepositorioSolicitudesEliminacionJpa

### Community 94 - "ServiciosSimulados"
Cohesion: 0.10
Nodes (3): PuertoResolverTicket, ServicioSoporte, ServiciosSimulados

### Community 95 - "Cliente"
Cohesion: 0.09
Nodes (6): Cliente, Dominio, TipoSolicitudDominio, REGISTRO, TRANSFERENCIA, ConsultarClientePanel

### Community 96 - "Plan CU-ACC-006 Realizar Autenticación en Dos Pasos"
Cohesion: 0.18
Nodes (9): 1. Qué dice el modelo (resumen), 2. Huecos y contradicciones (necesito tu decisión antes de programar), 3. Archivos (con P1 = A, P2 = a, P3 = i), 4. Pruebas (un test por flujo y por rama del DA / fragmento del DS), 5. Orden de trabajo, Plan CU-ACC-006 Realizar Autenticación en Dos Pasos, Diferencias DS-ACC-006 v15 ↔ código, Matriz (+1 more)

### Community 98 - "ServiciosPresentacion"
Cohesion: 0.04
Nodes (22): PuertoCargarInterfaz, PuertoConsultarTickets, PuertoCrearPerfil, PuertoCrearPerfilDistribuidor, PuertoCrearPerfilEmpleado, PuertoEliminarPerfilCliente, PuertoEliminarPerfilDistribuidor, PuertoEscalarTicket (+14 more)

### Community 100 - "Rol"
Cohesion: 0.10
Nodes (8): AreaEmpleado, Rol, ADMINISTRADOR, CLIENTE, DISTRIBUIDOR, EMPLEADO, RRHH, SOPORTE

### Community 101 - "ArquitecturaCapasTest.java"
Cohesion: 0.09
Nodes (3): GeneradorCodigoAleatorio, GeneradorEnlaceAleatorio, GeneradorSalAleatoria

### Community 102 - "DS-ACC-002 Iniciar Sesion"
Cohesion: 0.35
Nodes (14): BarraLateral, BarraSuperior, DS-ACC-002 Iniciar Sesion, IniciarSesionPanel, InicioAccesoPanel, Modulo, Navegador, PanelAcceso (+6 more)

### Community 103 - "DS-ACC-006 Realizar Autenticacion en Dos Pasos"
Cohesion: 0.26
Nodes (12): ExcepcionNegocio, Mensajes, Seguridad, ServicioAutenticacion, CrearPerfilPanel, VerificacionCorreoDialog, Componentes, NotificadorCorreo.CorreoEnviado (+4 more)

### Community 105 - "db"
Cohesion: 0.15
Nodes (12): container_name, environment, image, ports, volumes, POSTGRES_DB, POSTGRES_PASSWORD, POSTGRES_USER (+4 more)

### Community 107 - "Venta"
Cohesion: 0.13
Nodes (4): EstadoVenta, ACTIVA, INACTIVA, Venta

### Community 108 - ".esCredencialSegura"
Cohesion: 0.20
Nodes (9): 1. Qué dice el modelo, 2. Decisiones que necesito, 3. Decisiones que tomo salvo que digas otra cosa, 5. Pruebas (una por rama del DA), Plan CU-ACC-003 Recuperar Contraseña, Diferencias DA / modelo ↔ código, Pendientes conocidos (no bloquean), Transición con las pantallas simuladas (revisión de código, 2026-11-30) (+1 more)

### Community 109 - "Rol"
Cohesion: 0.17
Nodes (5): AlcancePermiso, PROPIO, TODOS, AsignacionPermiso, Rol

### Community 110 - "Tono"
Cohesion: 0.25
Nodes (7): Tono, ACENTO, ADVERTENCIA, ERROR, EXITO, INFO, NEUTRO

### Community 112 - "DS-ACC-002 Iniciar Sesión — especificación para la v16 (desde el código)"
Cohesion: 0.33
Nodes (4): Cambios respecto a DS-ACC-002 v15 (E1–E9, decisión (b)), DS-ACC-002 Iniciar Sesión — especificación para la v16 (desde el código), Líneas de vida, Mensajes

### Community 113 - "Plan de migración de la GUI Swing (ADR-003)"
Cohesion: 0.25
Nodes (7): Fase 0. Decisiones previas (resueltas), Fase 1. Importar la GUI sin cambios visuales (hecha), Fase 2. Extraer interfaces de servicio (hecha), Fase 3. CU-ACC-005 Validar Datos con TDD, Fase 4. Resto de los CU del contrato, Plan de migración de la GUI Swing (ADR-003), Riesgos

### Community 114 - "NotificadorFalso"
Cohesion: 0.08
Nodes (9): PuertoBandejaCorreo, NotificadorCorreo, GeneradorCodigo, EnviarCodigoVerificacion, VerificarCodigo, CuCli004OrdenarEliminacionPerfilClienteTest, GeneradorSecuencial, NotificadorFalso (+1 more)

### Community 115 - "TransicionGuiPostgreSQLTest"
Cohesion: 0.09
Nodes (6): PuertoRecuperarContrasena, AppConPostgreSQLTest, EliminacionPerfilClienteDesdeLaGuiTest, IniciarSesionDesdeLaGuiTest, RecuperarContrasenaDesdeLaGuiTest, TransicionGuiPostgreSQLTest

### Community 116 - "RepositorioPersonasJpa"
Cohesion: 0.11
Nodes (6): AccesoJpa, RepositorioPersonasJpa, RepositorioRolesJpa, RepositorioUsuariosJpa, GuardarPerfilJpaTest, Matriz

### Community 117 - "IRepositorioUsuarios"
Cohesion: 0.15
Nodes (4): RecuperarContrasenaControlador, IRepositorioUsuarios, RestablecerCredencial, UsuariosEnTransicion

### Community 118 - "RepositoriosJpaTest"
Cohesion: 0.13
Nodes (5): AsignacionPermisoJpa, ModuloSistemaJpa, PermisoJpa, TipoIdentificacionJpa, RepositoriosJpaTest

### Community 119 - "java.awt.Rectangle"
Cohesion: 0.10
Nodes (4): BarraDesplazamientoUI, PanelDesplazable, PestanasUI, PanelTarjeta

### Community 121 - "EstadoTicket"
Cohesion: 0.37
Nodes (12): EstadoEnAtencion, EstadoNoResuelto, EstadoPendiente, EstadoResuelto, EstadoTicket, NivelSoporte, Paquete Soporte Tecnico, Ticket (+4 more)

### Community 122 - "Variante"
Cohesion: 0.20
Nodes (7): Variante, ACENTO, EXITO, FANTASMA, PELIGRO, PRIMARIO, SECUNDARIO

### Community 123 - "ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades"
Cohesion: 0.33
Nodes (5): ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 124 - "EstadoMigracion"
Cohesion: 0.22
Nodes (4): EstadoMigracion, COMPLETADA, CON_ERRORES, EN_PROCESO

### Community 126 - "SolicitudEliminacion"
Cohesion: 0.08
Nodes (11): EntidadBase, EstadoSolicitudEliminacion, ATENDIDA, CANCELADA, PENDIENTE, SolicitudEliminacion, DatosSolicitudes, IRepositorioPersonas (+3 more)

### Community 127 - "DS-ACC-006 Realizar Autenticación en Dos Pasos — especificación para la v16 (desde el código)"
Cohesion: 0.33
Nodes (6): Apertura y primer envío, Diferencias con DS-ACC-006 v15 y con el modelo estructural (decisión (b) → v16), DS-ACC-006 Realizar Autenticación en Dos Pasos — especificación para la v16 (desde el código), Formulario: `loop [mientras el diálogo modal esté visible]` con `alt` por la opción elegida, Líneas de vida, Mensajes

### Community 128 - "DS-ACC-005 Validar Datos — especificación para la v16 (desde el código)"
Cohesion: 0.40
Nodes (4): Diagrama (Mermaid, guía para dibujarlo en EA), DS-ACC-005 Validar Datos — especificación para la v16 (desde el código), Líneas de vida (de izquierda a derecha), Mensajes

### Community 129 - "Plan CU-ACC-004 Crear Perfil"
Cohesion: 0.22
Nodes (9): 1. Qué dice el modelo (resumen), 2. Decisiones que necesito antes de programar, 3. Archivos (con Q1 = a, Q2 = a), 4. Pruebas (una por rama del DA / fragmento del DS), 5. Orden de trabajo, 6. Aprobación y diseño detallado (2026-11-30), Cómo levantar la app con PostgreSQL, Diseño, antes de escribir código (+1 more)

### Community 130 - "Plan CU-ACC-001 Cargar Interfaz"
Cohesion: 0.22
Nodes (7): 1. Qué dice el modelo, 2. Decisiones que necesito, 3. Decisiones que tomo salvo que digas otra cosa, 5. Pruebas (una por rama), Plan CU-ACC-001 Cargar Interfaz, Diferencias DA / modelo ↔ código, Trazabilidad CU-ACC-001 Cargar Interfaz

### Community 131 - "modelo-v16/README.md"
Cohesion: 0.33
Nodes (4): DS-ACC-004 Crear Perfil (`CrearPerfilPanel.confirmar`), DS-ACC-004 y DS-ACC-006 — cambios para la v16 (desde el código), DS-ACC-006 Realizar Autenticación en Dos Pasos (`VerificacionCorreoDialog`), Especificación de la v16 del modelo (diagramas de secuencia desde el código)

### Community 134 - "Tipo"
Cohesion: 0.40
Nodes (5): Tipo, ADVERTENCIA, ERROR, EXITO, INFO

### Community 136 - "SitioWebJpa"
Cohesion: 0.17
Nodes (3): PeriodoPagoJpa, PlanHostingJpa, SitioWebJpa

### Community 138 - "objects"
Cohesion: 0.07
Nodes (24): EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION, ParametroSistema, TipoToken, RECUPERACION_CREDENCIAL (+16 more)

### Community 139 - "Componentes.java"
Cohesion: 0.07
Nodes (6): ModeloTabla, SelectorPersonas, VistaSeleccionDetalle, ConsultaPersonasPanel, GenerarChequePanel, DetalleTicket

### Community 143 - "App.java"
Cohesion: 0.09
Nodes (14): CargarInterfazControlador, CodigoCargaInterfaz, DATOS_INICIALES_INCOMPLETOS, ERROR_CONEXION_BD, INTERFAZ_CARGADA, OpcionAcceso, CREAR_PERFIL, INICIAR_SESION (+6 more)

### Community 152 - "ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente"
Cohesion: 0.33
Nodes (5): ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 155 - "ArquitecturaCapasTest"
Cohesion: 0.12
Nodes (14): ArquitecturaCapasTest, Regla, ADR-005 Orden estricto de capas: GUI → Capa de Servicios → Modelo de dominio → Base de datos, Alternativas consideradas, Consecuencias, Contexto, Contraste del plan de CU-ACC-005 con esta regla, Correspondencia con los paquetes del modelo v15 (+6 more)

### Community 161 - "CodigoRecuperacion"
Cohesion: 0.22
Nodes (8): CodigoRecuperacion, CLAVE_ACTUALIZADA, CUENTA_NO_ENCONTRADA, DATOS_NO_VALIDOS, ENLACE_ENVIADO, ENLACE_NO_VALIDO, ERROR_CONEXION_BD, ERROR_RED

### Community 167 - "ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación"
Cohesion: 0.33
Nodes (5): ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 171 - "ChibchaWeb"
Cohesion: 0.29
Nodes (6): ChibchaWeb, Ejecutar, Levantar la base de datos, Pruebas, Requisitos, Ver los datos

### Community 172 - "CodigoVerificacionCorreo"
Cohesion: 0.22
Nodes (8): CodigoVerificacionCorreo, CODIGO_ENVIADO, CODIGO_INVALIDO, CORREO_VERIFICADO, ERROR_DATOS, ERROR_RED, INTENTOS_AGOTADOS, LIMITE_ENVIOS

### Community 173 - "trazabilidad/README.md"
Cohesion: 0.25
Nodes (5): Diferencias DA / modelo ↔ código, Trazabilidad CU-CLI-003 Eliminar Perfil Cliente, Diferencias DA / modelo ↔ código, Trazabilidad CU-CLI-004 Ordenar Eliminación de Perfil Cliente, Matrices de trazabilidad por CU (ADR-006)

### Community 174 - ".componerServicios"
Cohesion: 0.11
Nodes (8): SesionSimulada, IRepositorioAreasEmpleado, IRepositorioFranquicias, IRepositorioPeriodosPago, IRepositorioPlanesHosting, IRepositorioTiposIdentificacion, RepositoriosCatalogoJpa, CatalogosPerfil

### Community 178 - "ServicioComisiones"
Cohesion: 0.24
Nodes (3): PuertoComisiones, ServicioComisiones, DetalleComision

### Community 184 - ".unParametroNoNumericoEsUnCatalogoIncompleto"
Cohesion: 0.50
Nodes (3): Diferencias DS-ACC-002 ↔ código / plan, Matriz, Trazabilidad CU-ACC-002 Iniciar Sesión

### Community 187 - "Trazabilidad CU-ACC-005 Validar Datos"
Cohesion: 0.50
Nodes (3): Diferencias DS-ACC-005 ↔ código (propuesta (a) ajustar el código o (b) actualizar el DS en la v16), Matriz, Trazabilidad CU-ACC-005 Validar Datos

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
- **247 isolated node(s):** `PENDIENTE`, `ATENDIDA`, `CANCELADA`, `SOLICITUD_REGISTRADA`, `SOLICITUD_YA_PENDIENTE` (+242 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 888 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **79 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ADR-002 Identificadores de casos de uso y diagramas` connect `Discrepancias del modelo` to `Exportador EA (ea_export.py)`, `Indice del modelo`?**
  _High betweenness centrality (0.097) - this node is a cross-community bridge._
- **What connects `PENDIENTE`, `ATENDIDA`, `CANCELADA` to the rest of the system?**
  _247 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Exportador EA (ea_export.py)` be split into smaller, more focused modules?**
  _Cohesion score 0.0852994555353902 - nodes in this community are weakly interconnected._
- **Why does `Matriz de trazabilidad` connect `Indice del modelo` to `Indice del modelo`, `EntidadBase`, `Actor Personal RR.HH.`, `Discrepancias del modelo`, `EstadoTicket`, `GrupoPermisos`?**
  _High betweenness centrality (0.091) - this node is a cross-community bridge._
- **Should `Clientes y Consultas` be split into smaller, more focused modules?**
  _Cohesion score 0.05323653962492438 - nodes in this community are weakly interconnected._

### Low-confidence Hints
_AMBIGUOUS edges — the extractor was unsure. Verify before acting on these._

- **What is the exact relationship between `Decision: Intentos fallidos < 3?` and `MAX_INTENTOS verificacion = 3`?**
  _Edge tagged AMBIGUOUS (relation: semantically_similar_to) - confidence is low._
- **What is the exact relationship between `RF-11 Clasificar distribuidor Basico o Premium segun cantidad de dominios` and `Decision: ventas activas <= 100 -> Basico, si no -> Premium`?**
  _Edge tagged AMBIGUOUS (relation: rationale_for) - confidence is low._