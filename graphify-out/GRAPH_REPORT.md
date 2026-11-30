# Graph Report - ChibchaWeb  (2026-11-30)

## Corpus Check
- 465 files · ~167,486 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 9 file(s) not represented in the graph (top: (none) 2, .properties 2, .jsonl 1)

## Summary
- 3773 nodes · 11692 edges · 173 communities (97 shown, 76 thin omitted)
- Extraction: 82% EXTRACTED · 18% INFERRED · 0% AMBIGUOUS · INFERRED: 2080 edges (avg confidence: 0.87)
- Token cost: 667,925 input · 0 output

## Graph Freshness
- Built from commit: `7335791a`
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
- CatalogoBase
- DatosInicialesDesdeGui
- ExcepcionBaseDatos.java
- .mostrar
- Servidores MCP
- Cliente
- Rol
- Migracion de Datos
- GrupoPermisos
- CuAcc004CrearPerfilTest.java
- Tema.java
- App.java
- SolicitudDominio
- .main
- .BarraLateral
- Distribuidor
- .ejecutar
- .fuente
- Navegador
- BarraDesplazamientoUI
- Navegador
- Usuario
- java.util.regex.Pattern
- javax.swing.JPanel
- VerificacionCorreoControlador.java
- FormularioCobroDialog.java
- Persona
- MapeadorJpa
- .confirmar
- org.junit.jupiter.api.Test
- .FormularioCobroDialog
- .crear
- 4. Archivos por capa (≈ 35)
- Cargo
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor
- .verificarConexion
- objects
- EstadoTicket
- CampoClave
- TarjetaCredito
- GeneradorSal
- Override
- Variante
- AlmacenSimulado
- RepositoriosJpaTest.java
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
- INotificador
- DS-ACC-002 Iniciar Sesion
- DS-ACC-006 Realizar Autenticacion en Dos Pasos
- CategoriaDistribuidor
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil
- .entero
- Pagador
- .componerServicios
- CU-DOM-002 Solicitar Registro de Dominio
- ValidarDatos
- Persona
- EnviarCodigoVerificacion.java
- Plan de migración de la GUI Swing (ADR-003)
- .preparar
- .iniciarSesion
- RepositoriosJpaTest.java
- ModuloSistema
- .sembrar
- Tono
- Venta
- 5. Consideraciones críticas, supuestos y casos borde
- ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades
- PersonaContratoTest.java
- TarjetaCredito
- .convertir
- .setDatos
- IPasarelaPago
- ServicioPerfiles
- Vista
- .lasVerificacionesFuncionalesDeLaGuiPasan
- Empleado
- EstadoCuenta
- Modo
- RegistroMigrado
- PuertoResolverTicket
- RepositoriosEnMemoria
- Componentes.java
- FranquiciaTarjeta
- ModeloTabla
- PersonaJpa
- DatosInicialesDesdeGuiTest
- .cuAcc005_conRepositoriosJpa
- VerificacionCorreoDesdeLaGuiTest
- EmpleadoJpa
- GrupoPermisos
- Permiso
- .SelectorPersonas
- SitioWebJpa
- TokenSeguridad
- ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente
- edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado
- CodigoResultadoValidacion
- ArquitecturaCapasTest
- PuertoRecuperarContrasena
- BordeCampo
- OyenteDocumento
- NivelSoporte
- CorreoEnviado
- VistaModificarPerfil
- TarjetaCreditoJpa
- RelojDelSistema
- entities/Usuario.java
- PuertoOrdenarEliminacionPerfilCliente
- PuertoValidarDatos
- ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación
- Direccion
- Tipo
- PuertoCargarPago
- PuertoCrearPerfilDistribuidor

## God Nodes (most connected - your core abstractions)
1. `Navegador` - 86 edges
2. `Usuario` - 77 edges
3. `ServicioPerfiles` - 61 edges
4. `Persona` - 55 edges
5. `Cliente` - 48 edges
6. `Indice del modelo` - 48 edges
7. `AlmacenDatos` - 46 edges
8. `TarjetaCredito` - 46 edges
9. `RepositoriosEnMemoria` - 45 edges
10. `ServiciosPresentacion` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Decisión` --references--> `App`  [INFERRED]
  docs/adr/ADR-003-reutilizar-gui-swing.md → app/src/main/java/edu/udistrital/ChibchaWeb/App.java
- `Contraste del plan de CU-ACC-005 con esta regla` --references--> `IRepositorioUsuarios`  [INFERRED]
  docs/adr/ADR-005-orden-estricto-de-capas.md → app/src/main/java/edu/udistrital/ChibchaWeb/domain/repositories/IRepositorioUsuarios.java
- `Cobertura de casos de uso → pantallas` --references--> `ValidadorDatos`  [INFERRED]
  docs/gui/README-chibchaweb-gui.md → app/src/main/java/edu/udistrital/ChibchaWeb/presentation/simulado/servicio/ValidadorDatos.java
- `Matriz` --references--> `AppConPostgreSQLTest`  [INFERRED]
  docs/trazabilidad/CU-ACC-004.md → app/src/test/java/edu/udistrital/ChibchaWeb/integration/AppConPostgreSQLTest.java
- `Líneas de vida` --references--> `IRepositorioParametros`  [INFERRED]
  docs/modelo-v16/DS-ACC-004-Crear-Perfil.md → app/src/main/java/edu/udistrital/ChibchaWeb/domain/repositories/IRepositorioParametros.java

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

## Communities (173 total, 76 thin omitted)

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

### Community 13 - "CuAcc006RealizarAutenticacionEnDosPasosTest.java"
Cohesion: 0.10
Nodes (9): ResultadoVerificacionCorreo, GeneradorCodigo, EnviarCodigoVerificacion, VerificacionEnCurso, VerificarCodigo, CuAcc006RealizarAutenticacionEnDosPasosTest, GeneradorSecuencial, NotificadorFalso (+1 more)

### Community 14 - "DetallePersonaDialog.java"
Cohesion: 0.09
Nodes (5): Insignia, Rutas, Formatos, DetallePersonaDialog, XmlSolicitudDialog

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
Nodes (11): ServiciosConCasosDeUso, PuertoModificarPerfilCliente, PuertoConsultarTickets, PuertoEliminarPerfilCliente, PuertoEscalarTicket, PuertoHistorialCobros, PuertoIniciarSesion, PuertoSolicitarRegistroDominio (+3 more)

### Community 20 - "CatalogoBase"
Cohesion: 0.08
Nodes (12): CatalogoBase, EntidadBase, TipoIdentificacion, IRepositorioTiposIdentificacion, PruebasFuncionalesTest, 1. Qué se construye (resumen), 2. Flujos derivados de DA-ACC-005 (ADR-004), 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`) (+4 more)

### Community 22 - "ExcepcionBaseDatos.java"
Cohesion: 0.10
Nodes (3): ExcepcionBaseDatos, ExcepcionNegocio, ExcepcionRed

### Community 24 - "Servidores MCP"
Cohesion: 0.33
Nodes (6): EA_QEA_PATH, MEMORY_FILE_PATH, npx, enterprise-architect, memory, @modelcontextprotocol/server-memory

### Community 26 - "Rol"
Cohesion: 0.16
Nodes (6): AlcancePermiso, PROPIO, TODOS, AreaEmpleado, Rol, IRepositorioAreasEmpleado

### Community 27 - "Migracion de Datos"
Cohesion: 0.40
Nodes (6): Actor Administrador, CU-MIG-001 Gestionar Migracion de Datos, RF-27 Migrar los registros del sistema legado a la nueva version, CU-MIG-002 Migrar Datos de Sistema Anterior, CU-MIG-003 Verificar Datos Insertados, RF-28 Validar los registros de hosting migrados

### Community 28 - "GrupoPermisos"
Cohesion: 0.14
Nodes (25): AlcancePermiso, AreaEmpleado, AsignacionPermiso, Empleado, EstadoCuenta, GrupoPermisos, ModuloSistema, Paquete Acceso y Seguridad (+17 more)

### Community 29 - "CuAcc004CrearPerfilTest.java"
Cohesion: 0.22
Nodes (3): RegistroEnCurso, CuAcc004CrearPerfilTest, Mensajes

### Community 56 - "App.java"
Cohesion: 0.09
Nodes (6): CatalogosPerfil, IRepositorioUsuarios, CopiaInicialEnLaGui, EspejoPersonaGui, PersonasConEspejoGui, UsuariosEnTransicion

### Community 57 - "SolicitudDominio"
Cohesion: 0.05
Nodes (14): Cliente, Dominio, EstadoSolicitudDominio, ENVIADA, PENDIENTE, RECHAZADA, REGISTRADA, OpcionDominio (+6 more)

### Community 58 - ".main"
Cohesion: 0.05
Nodes (25): CodigoInicioSesion, CREDENCIALES_INVALIDAS, CUENTA_BLOQUEADA, CUENTA_INACTIVA, CUENTA_NO_VERIFICADA, ERROR_CONEXION_BD, SESION_INICIADA, IniciarSesionControlador (+17 more)

### Community 59 - ".BarraLateral"
Cohesion: 0.09
Nodes (13): BarraLateral, ElementoMenu, java.awt.event.MouseAdapter, Modulo, CLIENTES, CONSULTAS, DISTRIBUIDORES, DOMINIOS (+5 more)

### Community 60 - "Distribuidor"
Cohesion: 0.08
Nodes (9): PuertoComisiones, CategoriaDistribuidor, ChequeComision, Distribuidor, ServicioComisiones, DetalleComision, ConsultarDistribuidorPanel, ChequeDialog (+1 more)

### Community 61 - ".ejecutar"
Cohesion: 0.09
Nodes (7): ResultadoValidacion, Reloj, VerificarTarjeta, FranquiciaTarjeta, IRepositorioFranquicias, TarjetaCreditoTest, Matriz

### Community 64 - "BarraDesplazamientoUI"
Cohesion: 0.10
Nodes (3): BarraDesplazamientoUI, PanelDesplazable, PestanasUI

### Community 65 - "Navegador"
Cohesion: 0.10
Nodes (13): FormularioPerfil, Navegador, GestionClientePanel, ModificarPerfilClientePanel, VistaCrearPerfil, GestionConsultasPanel, GestionDistribuidoresPanel, SolicitarRegistroDominioPanel (+5 more)

### Community 66 - "Usuario"
Cohesion: 0.06
Nodes (9): DatosSesion, ResultadoInicioSesion, Sesion, Usuario, RepositorioUsuariosJpa, CuAcc002IniciarSesionTest, PermisosYCuentaTest, Diferencias DS-ACC-002 ↔ código / plan (+1 more)

### Community 67 - "java.util.regex.Pattern"
Cohesion: 0.21
Nodes (3): ComparadorCeldas, 4. Enfoques descartados y errores resueltos, Iteración 10: auditoría de cierre (29/11/2026)

### Community 68 - "javax.swing.JPanel"
Cohesion: 0.09
Nodes (14): PanelTarjeta, PanelVacio, SelectorPersonas, TarjetaMetrica, BarraSuperior, PanelAcceso, PanelMarca, IniciarSesionPanel (+6 more)

### Community 69 - "VerificacionCorreoControlador.java"
Cohesion: 0.12
Nodes (10): CodigoVerificacionCorreo, CODIGO_ENVIADO, CODIGO_INVALIDO, CORREO_VERIFICADO, ERROR_DATOS, ERROR_RED, INTENTOS_AGOTADOS, LIMITE_ENVIOS (+2 more)

### Community 73 - ".confirmar"
Cohesion: 0.09
Nodes (9): PuertoCrearPerfil, CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA, ResultadoValidacion (+1 more)

### Community 74 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (9): DatosPerfil, SolicitudValidacion, TipoPerfil, CLIENTE, DISTRIBUIDOR, EMPLEADO, CuAcc005ValidarDatosTest, PasarelaPagoFalsa (+1 more)

### Community 77 - "4. Archivos por capa (≈ 35)"
Cohesion: 0.18
Nodes (8): ModuloHabilitado, AsignacionPermiso, 1. Qué se construye, 2. Flujos derivados de DA-ACC-002 (ADR-004) y ramas de DS-ACC-002, 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`), 4. Archivos por capa (≈ 35), 5. Tests, Plan CU-ACC-002 Iniciar Sesión

### Community 78 - "Cargo"
Cohesion: 0.13
Nodes (5): Cargo, EstadoCargo, APROBADO, PENDIENTE, RECHAZADO

### Community 79 - "edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor"
Cohesion: 0.12
Nodes (6): PuertoEliminarPerfilDistribuidor, PuertoListaDistribuidores, PuertoModificarPerfilDistribuidor, EliminarDistribuidorPanel, GenerarChequePanel, ModificarDistribuidorPanel

### Community 80 - ".verificarConexion"
Cohesion: 0.06
Nodes (11): PanelInicio, PuertoConsultas, PuertoResumen, ServicioConsultas, Criterio, CORREO, IDENTIFICACION, NOMBRE (+3 more)

### Community 82 - "EstadoTicket"
Cohesion: 0.36
Nodes (11): EstadoEnAtencion, EstadoNoResuelto, EstadoPendiente, EstadoResuelto, EstadoTicket, NivelSoporte, Paquete Soporte Tecnico, Ticket (+3 more)

### Community 83 - "CampoClave"
Cohesion: 0.17
Nodes (3): FocusAdapter, CampoTexto, FocusAdapter

### Community 85 - "GeneradorSal"
Cohesion: 0.14
Nodes (13): GeneradorSal, IRepositorioRoles, Diferencias con DS-ACC-004 v15 y con el modelo estructural (decisión (b) → v16), DS-ACC-004 Crear Perfil — especificación para la v16 (desde el código), Líneas de vida, 2. Decisiones que necesito antes de programar, 3. Archivos (con Q1 = a, Q2 = a), 4. Pruebas (una por rama del DA / fragmento del DS) (+5 more)

### Community 86 - "Override"
Cohesion: 0.13
Nodes (6): javax.swing.plaf.basic.BasicProgressBarUI, BordeCampo, java.awt.event.FocusAdapter, DefaultListCellRenderer, DefaultTableCellRenderer, DefaultTableCellRenderer

### Community 87 - "Variante"
Cohesion: 0.19
Nodes (8): Boton, Variante, ACENTO, EXITO, FANTASMA, PELIGRO, PRIMARIO, SECUNDARIO

### Community 89 - "RepositoriosJpaTest.java"
Cohesion: 0.13
Nodes (8): CodigoCrearPerfil, CORREO_NO_VERIFICADO, DATOS_NO_VALIDOS, ERROR_CONEXION_BD, PERFIL_CREADO, ResultadoCrearPerfil, CrearPerfilCliente, ErrorAccesoDatos

### Community 90 - "Ticket"
Cohesion: 0.07
Nodes (8): PuertoCatalogos, EstadoTicket, NO_RESUELTO, PENDIENTE, RESUELTO, NivelSoporte, Ticket, EscalarTicketDialog

### Community 91 - "Componentes"
Cohesion: 0.08
Nodes (15): Componentes, 1.1 Objetivo inicial, 2. Bitácora detallada de cambios (iteración por iteración), 5.6 Restricciones técnicas que no deben romperse, 5.7 Dependencias y entorno, Iteración 0: análisis del modelo (25/10/2026), Iteración 1: modelo de dominio y servicios simulados, Iteración 2: infraestructura de la interfaz (+7 more)

### Community 93 - "RepositoriosJpaTest.java"
Cohesion: 0.09
Nodes (3): App, RelojFijo, CrearPerfilDesdeLaGuiTest

### Community 94 - "ServicioPerfiles"
Cohesion: 0.09
Nodes (5): AreaEmpleado, Empleado, AlmacenDatos, ServicioPerfiles, 3.2 Capa de servicios simulada

### Community 96 - "Plan CU-ACC-006 Realizar Autenticación en Dos Pasos"
Cohesion: 0.12
Nodes (10): Especificación de la v16 del modelo (diagramas de secuencia desde el código), 1. Qué dice el modelo (resumen), 3. Archivos (con P1 = A, P2 = a, P3 = i), 4. Pruebas (un test por flujo y por rama del DA / fragmento del DS), 5. Orden de trabajo, Plan CU-ACC-006 Realizar Autenticación en Dos Pasos, Trazabilidad CU-ACC-002 Iniciar Sesión, Diferencias DS-ACC-006 v15 ↔ código (+2 more)

### Community 98 - "LoteMigracion"
Cohesion: 0.06
Nodes (6): EstadoMigracion, COMPLETADA, CON_ERRORES, EN_PROCESO, LoteMigracion, SwingWorker<>

### Community 100 - "SitioWeb"
Cohesion: 0.08
Nodes (4): ItemCatalogo, PeriodoPago, PlanHosting, SitioWeb

### Community 101 - "INotificador"
Cohesion: 0.15
Nodes (9): ErrorRed, INotificador, IRepositorioParametros, BandejaCorreoSimulada, CorreoSimulado, PuertoBandejaCorreo, Diferencias con DS-ACC-006 v15 y con el modelo estructural (decisión (b) → v16), DS-ACC-006 Realizar Autenticación en Dos Pasos — especificación para la v16 (desde el código) (+1 more)

### Community 102 - "DS-ACC-002 Iniciar Sesion"
Cohesion: 0.35
Nodes (14): BarraLateral, BarraSuperior, DS-ACC-002 Iniciar Sesion, IniciarSesionPanel, InicioAccesoPanel, Modulo, Navegador, PanelAcceso (+6 more)

### Community 103 - "DS-ACC-006 Realizar Autenticacion en Dos Pasos"
Cohesion: 0.26
Nodes (12): ExcepcionNegocio, Mensajes, Seguridad, ServicioAutenticacion, CrearPerfilPanel, VerificacionCorreoDialog, Componentes, NotificadorCorreo.CorreoEnviado (+4 more)

### Community 105 - "edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil"
Cohesion: 0.12
Nodes (4): CrearPerfilControlador, ValidarDatosControlador, ValidacionMapper, CrearDistribuidorPanel

### Community 107 - "Pagador"
Cohesion: 0.12
Nodes (7): Pagador, Seguridad, ServicioPagos, 6.1 Puntos abiertos, 6.2 Mejoras recomendadas, 6.3 Cómo retomar el proyecto, 6. Guía de continuidad y próximos pasos

### Community 108 - ".componerServicios"
Cohesion: 0.23
Nodes (3): RepositoriosAlmacenGui, IRepositorioPersonas, IRepositorioUsuarios

### Community 109 - "CU-DOM-002 Solicitar Registro de Dominio"
Cohesion: 0.12
Nodes (25): CU fuera de alcance (contrato, clausula segunda), CU-MIG-001..003 sin diagrama de actividades, EstadoMigracion, EstadoSolicitudDominio, LoteMigracion, OpcionDominio, Paquete Dominios, Paquete Migracion de Datos (+17 more)

### Community 110 - "ValidarDatos"
Cohesion: 0.11
Nodes (5): EnsambladorPersona, Candidata, ValidarDatos, ValidarRegistroCliente, IRepositorioPersonas

### Community 111 - "Persona"
Cohesion: 0.06
Nodes (4): PanelDetalle, Direccion, DetallesPersona, VistaEliminarPerfil

### Community 112 - "EnviarCodigoVerificacion.java"
Cohesion: 0.20
Nodes (3): IniciarSesion, ParametroSistema, CatalogoIncompleto

### Community 113 - "Plan de migración de la GUI Swing (ADR-003)"
Cohesion: 0.25
Nodes (7): Fase 0. Decisiones previas (resueltas), Fase 1. Importar la GUI sin cambios visuales (hecha), Fase 2. Extraer interfaces de servicio (hecha), Fase 3. CU-ACC-005 Validar Datos con TDD, Fase 4. Resto de los CU del contrato, Plan de migración de la GUI Swing (ADR-003), Riesgos

### Community 115 - ".iniciarSesion"
Cohesion: 0.11
Nodes (4): AppConPostgreSQLTest, BaseDePruebas, IniciarSesionDesdeLaGuiTest, TransicionGuiPostgreSQLTest

### Community 116 - "RepositoriosJpaTest.java"
Cohesion: 0.10
Nodes (8): AccesoJpa, RepositorioParametrosJpa, RepositorioPersonasJpa, RepositorioRolesJpa, GuardarPerfilJpaTest, Diferencias DS-ACC-004 v15 ↔ código, Matriz, Trazabilidad CU-ACC-004 Crear Perfil

### Community 118 - ".sembrar"
Cohesion: 0.13
Nodes (5): AsignacionPermisoJpa, ModuloSistemaJpa, PermisoJpa, TipoIdentificacionJpa, RepositoriosJpaTest

### Community 120 - "Tono"
Cohesion: 0.25
Nodes (7): Tono, ACENTO, ADVERTENCIA, ERROR, EXITO, INFO, NEUTRO

### Community 121 - "Venta"
Cohesion: 0.14
Nodes (4): EstadoVenta, ACTIVA, INACTIVA, Venta

### Community 122 - "5. Consideraciones críticas, supuestos y casos borde"
Cohesion: 0.13
Nodes (13): 1.2 Resultado alcanzado, 1.3 Origen de los requisitos: qué se extrajo del modelo `.qea`, 1. Visión general y estado final del proyecto, 3.3 Estética y Look & Feel, 3.4 Datos y estructuras, 3.5 Metodología de verificación, 3. Justificación de decisiones técnicas y metodológicas, 5.2 Matriz de acceso por rol (RF-31) (+5 more)

### Community 123 - "ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades"
Cohesion: 0.33
Nodes (5): ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 128 - "IPasarelaPago"
Cohesion: 0.10
Nodes (10): IPasarelaPago, PeriodoPago, PlanHosting, IRepositorioPeriodosPago, IRepositorioPlanesHosting, PasarelaPagoSimulada, Diagrama (Mermaid, guía para dibujarlo en EA), DS-ACC-005 Validar Datos — especificación para la v16 (desde el código) (+2 more)

### Community 129 - "ServicioPerfiles"
Cohesion: 0.11
Nodes (5): EstadoSolicitudEliminacion, ATENDIDA, CANCELADA, PENDIENTE, SolicitudEliminacion

### Community 130 - "Vista"
Cohesion: 0.16
Nodes (5): EncabezadoVista, MenuOpciones, Tile, Vista, GestionPagosPanel

### Community 131 - ".lasVerificacionesFuncionalesDeLaGuiPasan"
Cohesion: 0.05
Nodes (27): DatosPerfil, EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION, Rol, ADMINISTRADOR (+19 more)

### Community 133 - "EstadoCuenta"
Cohesion: 0.33
Nodes (5): EstadoCuenta, ACTIVA, BLOQUEADA, INACTIVA, PENDIENTE_VERIFICACION

### Community 134 - "Modo"
Cohesion: 0.14
Nodes (8): Modo, CREAR_DISTRIBUIDOR, CREAR_EMPLEADO, EDICION_CLIENTE, EDITAR_DISTRIBUIDOR, EDITAR_EMPLEADO, REGISTRO_CLIENTE, 3.1 Arquitectura de la interfaz

### Community 139 - "Componentes.java"
Cohesion: 0.09
Nodes (8): PuertoMigracion, ServicioMigracion, OrdenarEliminacionPanel, GestionMigracionPanel, MigrarDatosPanel, VerificarDatosPanel, GenerarTicketPanel, ResolverTicketDialog

### Community 141 - "ModeloTabla"
Cohesion: 0.09
Nodes (4): ModeloTabla, VistaSeleccionDetalle, ConsultarEmpleadoPanel, DetalleTicket

### Community 142 - "PersonaJpa"
Cohesion: 0.15
Nodes (3): DireccionJpa, PersonaJpa, UsuarioJpa

### Community 145 - "VerificacionCorreoDesdeLaGuiTest"
Cohesion: 0.17
Nodes (3): PuertoVerificacionCorreo, VerificacionCorreoDialog, VerificacionCorreoDesdeLaGuiTest

### Community 146 - "EmpleadoJpa"
Cohesion: 0.14
Nodes (3): AreaEmpleadoJpa, EmpleadoJpa, NivelSoporteJpa

### Community 150 - "SitioWebJpa"
Cohesion: 0.12
Nodes (4): ClienteJpa, PeriodoPagoJpa, PlanHostingJpa, SitioWebJpa

### Community 151 - "TokenSeguridad"
Cohesion: 0.11
Nodes (10): TipoToken, RECUPERACION_CREDENCIAL, VERIFICACION_CORREO, TokenSeguridad, TokenSeguridadTest, Apertura y primer envío, Formulario: `loop [mientras el diálogo modal esté visible]` con `alt` por la opción elegida, Mensajes (+2 more)

### Community 152 - "ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente"
Cohesion: 0.33
Nodes (5): ADR-006 Trazabilidad CU → DA → DS → código: el diagrama de secuencia representa el código literalmente, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 153 - "edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado"
Cohesion: 0.15
Nodes (5): PuertoEliminarPerfilEmpleado, PuertoListaEmpleados, PuertoModificarPerfilEmpleado, EliminarEmpleadoPanel, ModificarEmpleadoPanel

### Community 154 - "CodigoResultadoValidacion"
Cohesion: 0.29
Nodes (6): CodigoResultadoValidacion, DATOS_VALIDOS, DATOS_YA_REGISTRADOS, ERROR_CONEXION_BD, ESTRUCTURA_NO_VALIDA, TARJETA_NO_VALIDA

### Community 155 - "ArquitecturaCapasTest"
Cohesion: 0.19
Nodes (9): ArquitecturaCapasTest, Regla, ADR-005 Orden estricto de capas: GUI → Capa de Servicios → Modelo de dominio → Base de datos, Alternativas consideradas, Consecuencias, Contexto, Contraste del plan de CU-ACC-005 con esta regla, Correspondencia con los paquetes del modelo v15 (+1 more)

### Community 160 - "CorreoEnviado"
Cohesion: 0.19
Nodes (3): NotificadorCorreo, CorreoEnviado, ServicioVerificacionCorreo

### Community 166 - "PuertoValidarDatos"
Cohesion: 0.33
Nodes (3): PuertoModificarPerfilCliente, PuertoValidarDatos, 4. Archivos por capa

### Community 167 - "ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación"
Cohesion: 0.33
Nodes (5): ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación, Alternativas consideradas, Consecuencias, Contexto, Decisión

### Community 169 - "Tipo"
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
- **224 isolated node(s):** `CODIGO_ENVIADO`, `CODIGO_INVALIDO`, `CORREO_VERIFICADO`, `ERROR_DATOS`, `ERROR_RED` (+219 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 709 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **76 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `ADR-002 Identificadores de casos de uso y diagramas` connect `Discrepancias del modelo` to `Exportador EA (ea_export.py)`, `Indice del modelo`?**
  _High betweenness centrality (0.104) - this node is a cross-community bridge._
- **What connects `CODIGO_ENVIADO`, `CODIGO_INVALIDO`, `CORREO_VERIFICADO` to the rest of the system?**
  _224 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Exportador EA (ea_export.py)` be split into smaller, more focused modules?**
  _Cohesion score 0.0852994555353902 - nodes in this community are weakly interconnected._
- **Why does `Matriz de trazabilidad` connect `Indice del modelo` to `Indice del modelo`, `EntidadBase`, `Actor Personal RR.HH.`, `CU-DOM-002 Solicitar Registro de Dominio`, `Discrepancias del modelo`, `EstadoTicket`, `GrupoPermisos`?**
  _High betweenness centrality (0.086) - this node is a cross-community bridge._
- **Should `Clientes y Consultas` be split into smaller, more focused modules?**
  _Cohesion score 0.05323653962492438 - nodes in this community are weakly interconnected._

### Low-confidence Hints
_AMBIGUOUS edges — the extractor was unsure. Verify before acting on these._

- **What is the exact relationship between `Decision: Intentos fallidos < 3?` and `MAX_INTENTOS verificacion = 3`?**
  _Edge tagged AMBIGUOUS (relation: semantically_similar_to) - confidence is low._
- **What is the exact relationship between `RF-11 Clasificar distribuidor Basico o Premium segun cantidad de dominios` and `Decision: ventas activas <= 100 -> Basico, si no -> Premium`?**
  _Edge tagged AMBIGUOUS (relation: rationale_for) - confidence is low._