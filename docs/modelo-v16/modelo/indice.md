<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# Índice del modelo

Fuente: `Nuevo_Modelado_and-CL_01_12_2026_v16.qea`

| Artefacto | Cantidad |
|---|---|
| Casos de uso | 38 |
| Actores | 7 |
| Clasificadores del dominio | 57 |
| Diagramas de secuencia | 21 |
| Diagramas de actividades | 35 |
| Requisitos | 30 |

## Actores

- Administrador
- Cliente
- Distribuidor
- Empleado
- Personal RR.HH.
- Personal Soporte Tecnico
- Usuario

## Casos de uso

| ID | Nombre | Paquete | Actores | DA | DS | Requisitos |
|---|---|---|---|---|---|---|
| [CU-ACC-001](casos-de-uso/CU-ACC-001-cargar-interfaz.md) | Cargar Interfaz | Acceso y Seguridad | Cliente, Usuario | [DA-ACC-001](actividades/DA-ACC-001-cargar-interfaz.md) | [DS-ACC-001](secuencia/DS-ACC-001-cargar-interfaz.md) [DS-ACC-001.1](secuencia/DS-ACC-001.1-ejemplificar-panelacceso.md) [DS-ACC-001.2](secuencia/DS-ACC-001.2-ejemplificar-inicioaccesopanel.md) [DS-ACC-001.3](secuencia/DS-ACC-001.3-ejemplificar-iniciarsesionpanel.md) [DS-ACC-001.4](secuencia/DS-ACC-001.4-ejemplificar-crearperfilpanel.md) [DS-ACC-001.5](secuencia/DS-ACC-001.5-ejemplificar-recuperarcontrasenapanel.md) [DS-ACC-001.6](secuencia/DS-ACC-001.6-componer-servicios.md) | RF-31 |
| [CU-ACC-002](casos-de-uso/CU-ACC-002-iniciar-sesion.md) | Iniciar Sesion | Acceso y Seguridad | Cliente, Usuario | [DA-ACC-002](actividades/DA-ACC-002-iniciar-sesion.md) | [DS-ACC-002](secuencia/DS-ACC-002-iniciar-sesion.md) [DS-ACC-002.1](secuencia/DS-ACC-002.1-ejemplificar-panelaplicacion.md) [DS-ACC-002.2](secuencia/DS-ACC-002.2-registrar-vistas.md) [DS-ACC-002.3](secuencia/DS-ACC-002.3-ejemplificar-barralateral.md) [DS-ACC-002.4](secuencia/DS-ACC-002.4-ejemplificar-panelinicio.md) | RF-29, RF-31 |
| [CU-ACC-003](casos-de-uso/CU-ACC-003-recuperar-contrasena.md) | Recuperar Contraseña | Acceso y Seguridad | Cliente, Usuario | [DA-ACC-003](actividades/DA-ACC-003-recuperar-contrasena.md) |  | RF-31 |
| [CU-ACC-004](casos-de-uso/CU-ACC-004-crear-perfil.md) | Crear Perfil | Acceso y Seguridad | Cliente, Usuario | [DA-ACC-004](actividades/DA-ACC-004-crear-perfil.md) | [DS-ACC-004](secuencia/DS-ACC-004-crear-perfil.md) [DS-ACC-004.1](secuencia/DS-ACC-004.1-obtener-datos-del-formulario.md) [DS-ACC-004.2](secuencia/DS-ACC-004.2-armar-la-solicitud-de-validacion.md) | RF-01 |
| [CU-ACC-005](casos-de-uso/CU-ACC-005-validar-datos.md) | Validar Datos | Acceso y Seguridad | Administrador, Cliente, Personal RR.HH., Usuario | [DA-ACC-005](actividades/DA-ACC-005-validar-datos.md) | [DS-ACC-005](secuencia/DS-ACC-005-validar-datos.md) [DS-ACC-005.1](secuencia/DS-ACC-005.1-ensamblar-persona.md) [DS-ACC-005.2](secuencia/DS-ACC-005.2-verificar-tarjeta.md) | RF-04 |
| [CU-ACC-006](casos-de-uso/CU-ACC-006-realizar-autenticacion-en-dos-pasos.md) | Realizar Autenticacion en Dos Pasos | Acceso y Seguridad | Cliente, Usuario | [DA-ACC-006](actividades/DA-ACC-006-realizar-autenticacion-en-dos-pasos.md) | [DS-ACC-006](secuencia/DS-ACC-006-realizar-autenticacion-en-dos-pasos.md) [DS-ACC-006.1](secuencia/DS-ACC-006.1-ejemplificar-verificacioncorreodialog.md) [DS-ACC-006.2](secuencia/DS-ACC-006.2-enviar-codigo.md) |  |
| [CU-CLI-001](casos-de-uso/CU-CLI-001-gestionar-perfil-cliente.md) | Gestionar Perfil Cliente | Clientes | Cliente, Usuario | [DA-CLI-001](actividades/DA-CLI-001-gestionar-perfil-cliente.md) |  | RF-01, RF-02, RF-03 |
| [CU-CLI-002](casos-de-uso/CU-CLI-002-modificar-perfil-cliente.md) | Modificar Perfil Cliente | Clientes | Cliente, Usuario | [DA-CLI-002](actividades/DA-CLI-002-modificar-perfil-cliente.md) |  | RF-02 |
| [CU-CLI-003](casos-de-uso/CU-CLI-003-eliminar-perfil-cliente.md) | Eliminar Perfil Cliente | Clientes | Cliente, Usuario | [DA-CLI-003](actividades/DA-CLI-003-eliminar-perfil-cliente.md) |  | RF-03 |
| [CU-CLI-004](casos-de-uso/CU-CLI-004-ordenar-eliminacion-perfil-cliente.md) | Ordenar Eliminacion Perfil Cliente | Clientes | Cliente, Usuario | [DA-CLI-004](actividades/DA-CLI-004-ordenar-eliminacion-perfil-cliente.md) |  |  |
| [CU-CONS-001](casos-de-uso/CU-CONS-001-gestionar-consultas.md) | Gestionar Consultas | Consultas | Administrador, Distribuidor, Empleado, Usuario | [DA-CONS-001](actividades/DA-CONS-001-gestionar-consultas.md) |  | RF-12, RF-13, RF-14, RF-15 |
| [CU-CONS-002](casos-de-uso/CU-CONS-002-consultar-cliente.md) | Consultar Cliente | Consultas | Administrador, Distribuidor, Empleado, Usuario | [DA-CONS-002](actividades/DA-CONS-002-consultar-cliente.md) |  | RF-12, RF-15 |
| [CU-CONS-003](casos-de-uso/CU-CONS-003-consultar-distribuidor.md) | Consultar Distribuidor | Consultas | Administrador, Distribuidor, Empleado, Usuario | [DA-CONS-003](actividades/DA-CONS-003-consultar-distribuidor.md) |  | RF-13, RF-15 |
| [CU-CONS-004](casos-de-uso/CU-CONS-004-consultar-empleado.md) | Consultar Empleado | Consultas | Administrador, Distribuidor, Empleado, Usuario | [DA-CONS-004](actividades/DA-CONS-004-consultar-empleado.md) |  | RF-14, RF-15 |
| [CU-DIST-001](casos-de-uso/CU-DIST-001-gestionar-distribuidores-y-comisiones.md) | Gestionar Distribuidores y Comisiones | Distribuidores y Comisiones | Administrador, Personal RR.HH. | [DA-DIST-001](actividades/DA-DIST-001-gestionar-distribuidores-y-comisiones.md) |  | RF-08, RF-09, RF-10, RF-11, RF-21, RF-22 |
| [CU-DIST-002](casos-de-uso/CU-DIST-002-crear-perfil-distribuidor.md) | Crear Perfil Distribuidor | Distribuidores y Comisiones | Administrador, Personal RR.HH. | [DA-DIST-002](actividades/DA-DIST-002-crear-perfil-distribuidor.md) |  | RF-08 |
| [CU-DIST-003](casos-de-uso/CU-DIST-003-modificar-perfil-distribuidor.md) | Modificar Perfil Distribuidor | Distribuidores y Comisiones | Administrador, Personal RR.HH. | [DA-DIST-003](actividades/DA-DIST-003-modificar-perfil-distribuidor.md) |  | RF-09 |
| [CU-DIST-004](casos-de-uso/CU-DIST-004-eliminar-perfil-distribuidor.md) | Eliminar Perfil Distribuidor | Distribuidores y Comisiones | Administrador, Personal RR.HH. | [DA-DIST-004](actividades/DA-DIST-004-eliminar-perfil-distribuidor.md) |  | RF-10 |
| [CU-DIST-005](casos-de-uso/CU-DIST-005-generar-cheque-a-distribuidor.md) | Generar Cheque a Distribuidor | Distribuidores y Comisiones | Administrador, Personal RR.HH. | [DA-DIST-005](actividades/DA-DIST-005-generar-cheque-a-distribuidor.md) |  | RF-11, RF-21, RF-22 |
| [CU-DIST-006](casos-de-uso/CU-DIST-006-calcular-comision-de-distribuidor.md) | Calcular Comision de Distribuidor | Distribuidores y Comisiones | Administrador, Personal RR.HH. | [DA-DIST-006](actividades/DA-DIST-006-calcular-comision-de-distribuidor.md) |  | RF-21 |
| [CU-DIST-007](casos-de-uso/CU-DIST-007-clasificar-distribuidor.md) | Clasificar Distribuidor | Distribuidores y Comisiones | Administrador, Personal RR.HH. | [DA-DIST-007](actividades/DA-DIST-007-clasificar-distribuidor.md) |  | RF-11 |
| [CU-DOM-001](casos-de-uso/CU-DOM-001-gestionar-dominios.md) | Gestionar Dominios | Dominios | Cliente | [DA-DOM-001](actividades/DA-DOM-001-gestionar-dominios.md) |  | RF-18, RF-19, RF-20 |
| [CU-DOM-002](casos-de-uso/CU-DOM-002-solicitar-registro-de-dominio.md) | Solicitar Registro de Dominio | Dominios | Cliente | [DA-DOM-002](actividades/DA-DOM-002-solicitar-registro-de-dominio.md) |  | RF-18, RF-19, RF-20 |
| [CU-DOM-003](casos-de-uso/CU-DOM-003-transferir-dominio-existente.md) | Transferir Dominio Existente | Dominios | Cliente | [DA-DOM-003](actividades/DA-DOM-003-transferir-dominio-existente.md) |  | RF-20 |
| [CU-EMP-001](casos-de-uso/CU-EMP-001-gestionar-empleado.md) | Gestionar Empleado | Empleados | Administrador, Personal RR.HH. | [DA-EMP-001](actividades/DA-EMP-001-gestionar-empleado.md) |  | RF-05, RF-06, RF-07 |
| [CU-EMP-002](casos-de-uso/CU-EMP-002-crear-perfil-empleado.md) | Crear Perfil Empleado | Empleados | Administrador, Personal RR.HH. | [DA-EMP-002](actividades/DA-EMP-002-crear-perfil-empleado.md) |  | RF-05 |
| [CU-EMP-003](casos-de-uso/CU-EMP-003-modificar-perfil-empleado.md) | Modificar Perfil Empleado | Empleados | Administrador, Personal RR.HH. | [DA-EMP-003](actividades/DA-EMP-003-modificar-perfil-empleado.md) |  | RF-06 |
| [CU-EMP-004](casos-de-uso/CU-EMP-004-eliminar-perfil-empleado.md) | Eliminar Perfil Empleado | Empleados | Administrador, Personal RR.HH. | [DA-EMP-004](actividades/DA-EMP-004-eliminar-perfil-empleado.md) |  | RF-07 |
| [CU-MIG-001](casos-de-uso/CU-MIG-001-gestionar-migracion-de-datos.md) | Gestionar Migracion de Datos | Migracion de Datos | Administrador |  |  | RF-27 |
| [CU-MIG-002](casos-de-uso/CU-MIG-002-migrar-datos-de-sistema-anterior.md) | Migrar Datos de Sistema Anterior | Migracion de Datos | Administrador |  |  | RF-27 |
| [CU-MIG-003](casos-de-uso/CU-MIG-003-verificar-datos-insertados.md) | Verificar Datos Insertados | Migracion de Datos | Administrador |  |  | RF-28 |
| [CU-PAG-001](casos-de-uso/CU-PAG-001-gestionar-pagos-y-facturacion.md) | Gestionar Pagos Y Facturacion | Pagos y Facturacion | Distribuidor, Empleado | [DA-PAG-001](actividades/DA-PAG-001-gestionar-pagos-y-facturacion.md) |  | RF-16, RF-17 |
| [CU-PAG-002](casos-de-uso/CU-PAG-002-cargar-pago-a-tarjeta-de-credito.md) | Cargar Pago a Tarjeta de Credito | Pagos y Facturacion | Distribuidor, Empleado | [DA-PAG-002](actividades/DA-PAG-002-cargar-pago-a-tarjeta-de-credito.md) |  | RF-16, RF-17 |
| [CU-TCK-001](casos-de-uso/CU-TCK-001-gestionar-soporte-tecnico.md) | Gestionar Soporte Tecnico | Soporte Tecnico | Cliente, Personal Soporte Tecnico | [DA-TCK-001](actividades/DA-TCK-001-gestionar-soporte-tecnico.md) |  | RF-23, RF-24, RF-25, RF-26 |
| [CU-TCK-002](casos-de-uso/CU-TCK-002-generar-ticket.md) | Generar Ticket | Soporte Tecnico | Cliente, Personal Soporte Tecnico | [DA-TCK-002](actividades/DA-TCK-002-generar-ticket.md) |  | RF-23 |
| [CU-TCK-003](casos-de-uso/CU-TCK-003-consultar-tickets.md) | Consultar Tickets | Soporte Tecnico | Cliente, Personal Soporte Tecnico | [DA-TCK-003](actividades/DA-TCK-003-consultar-tickets.md) |  | RF-25 |
| [CU-TCK-004](casos-de-uso/CU-TCK-004-escalar-ticket.md) | Escalar Ticket | Soporte Tecnico | Cliente, Personal Soporte Tecnico | [DA-TCK-004](actividades/DA-TCK-004-escalar-ticket.md) |  | RF-24 |
| [CU-TCK-005](casos-de-uso/CU-TCK-005-resolver-ticket.md) | Resolver Ticket | Soporte Tecnico | Cliente, Personal Soporte Tecnico | [DA-TCK-005](actividades/DA-TCK-005-resolver-ticket.md) |  | RF-26 |

## Diagramas de secuencia

- [DS-ACC-001](secuencia/DS-ACC-001-cargar-interfaz.md) Cargar Interfaz — 23 lifelines, 80 mensajes
- [DS-ACC-001.1](secuencia/DS-ACC-001.1-ejemplificar-panelacceso.md) Ejemplificar PanelAcceso — 6 lifelines, 10 mensajes
- [DS-ACC-001.2](secuencia/DS-ACC-001.2-ejemplificar-inicioaccesopanel.md) Ejemplificar InicioAccesoPanel — 6 lifelines, 12 mensajes
- [DS-ACC-001.3](secuencia/DS-ACC-001.3-ejemplificar-iniciarsesionpanel.md) Ejemplificar IniciarSesionPanel — 16 lifelines, 42 mensajes
- [DS-ACC-001.4](secuencia/DS-ACC-001.4-ejemplificar-crearperfilpanel.md) Ejemplificar CrearPerfilPanel — 47 lifelines, 185 mensajes
- [DS-ACC-001.5](secuencia/DS-ACC-001.5-ejemplificar-recuperarcontrasenapanel.md) Ejemplificar RecuperarContrasenaPanel — 28 lifelines, 74 mensajes
- [DS-ACC-001.6](secuencia/DS-ACC-001.6-componer-servicios.md) Componer servicios — 34 lifelines, 36 mensajes
- [DS-ACC-002](secuencia/DS-ACC-002-iniciar-sesion.md) Iniciar Sesion — 39 lifelines, 134 mensajes
- [DS-ACC-002.1](secuencia/DS-ACC-002.1-ejemplificar-panelaplicacion.md) Ejemplificar PanelAplicacion — 12 lifelines, 29 mensajes
- [DS-ACC-002.2](secuencia/DS-ACC-002.2-registrar-vistas.md) Registrar vistas — 36 lifelines, 154 mensajes
- [DS-ACC-002.3](secuencia/DS-ACC-002.3-ejemplificar-barralateral.md) Ejemplificar BarraLateral — 10 lifelines, 19 mensajes
- [DS-ACC-002.4](secuencia/DS-ACC-002.4-ejemplificar-panelinicio.md) Ejemplificar PanelInicio — 16 lifelines, 32 mensajes
- [DS-ACC-004](secuencia/DS-ACC-004-crear-perfil.md) Crear Perfil — 59 lifelines, 146 mensajes
- [DS-ACC-004.1](secuencia/DS-ACC-004.1-obtener-datos-del-formulario.md) Obtener datos del formulario — 28 lifelines, 40 mensajes
- [DS-ACC-004.2](secuencia/DS-ACC-004.2-armar-la-solicitud-de-validacion.md) Armar la solicitud de validacion — 12 lifelines, 18 mensajes
- [DS-ACC-005](secuencia/DS-ACC-005-validar-datos.md) Validar Datos — 16 lifelines, 63 mensajes
- [DS-ACC-005.1](secuencia/DS-ACC-005.1-ensamblar-persona.md) Ensamblar persona — 15 lifelines, 38 mensajes
- [DS-ACC-005.2](secuencia/DS-ACC-005.2-verificar-tarjeta.md) Verificar tarjeta — 6 lifelines, 35 mensajes
- [DS-ACC-006](secuencia/DS-ACC-006-realizar-autenticacion-en-dos-pasos.md) Realizar Autenticacion en Dos Pasos — 22 lifelines, 73 mensajes
- [DS-ACC-006.1](secuencia/DS-ACC-006.1-ejemplificar-verificacioncorreodialog.md) Ejemplificar VerificacionCorreoDialog — 9 lifelines, 19 mensajes
- [DS-ACC-006.2](secuencia/DS-ACC-006.2-enviar-codigo.md) Enviar codigo — 23 lifelines, 97 mensajes

## Diagramas de actividades

- [DA-ACC-001](actividades/DA-ACC-001-cargar-interfaz.md) Cargar Interfaz — 12 nodos, 1 decisiones
- [DA-ACC-002](actividades/DA-ACC-002-iniciar-sesion.md) Iniciar Sesion — 20 nodos, 1 decisiones
- [DA-ACC-003](actividades/DA-ACC-003-recuperar-contrasena.md) Recuperar Contraseña — 38 nodos, 3 decisiones
- [DA-ACC-004](actividades/DA-ACC-004-crear-perfil.md) Crear Perfil — 33 nodos, 3 decisiones
- [DA-ACC-005](actividades/DA-ACC-005-validar-datos.md) Validar Datos — 32 nodos, 4 decisiones
- [DA-ACC-006](actividades/DA-ACC-006-realizar-autenticacion-en-dos-pasos.md) Realizar Autenticacion en dos pasos — 30 nodos, 4 decisiones
- [DA-CLI-001](actividades/DA-CLI-001-gestionar-perfil-cliente.md) Gestionar Perfil Cliente — 4 nodos, 0 decisiones
- [DA-CLI-002](actividades/DA-CLI-002-modificar-perfil-cliente.md) Modificar Perfil Cliente — 26 nodos, 1 decisiones
- [DA-CLI-003](actividades/DA-CLI-003-eliminar-perfil-cliente.md) Eliminar Perfil Cliente — 23 nodos, 1 decisiones
- [DA-CLI-004](actividades/DA-CLI-004-ordenar-eliminacion-perfil-cliente.md) Ordenar Eliminacion Perfil Cliente — 20 nodos, 2 decisiones
- [DA-CONS-001](actividades/DA-CONS-001-gestionar-consultas.md) Gestionar Consultas — 4 nodos, 0 decisiones
- [DA-CONS-002](actividades/DA-CONS-002-consultar-cliente.md) Consultar Cliente — 33 nodos, 2 decisiones
- [DA-CONS-003](actividades/DA-CONS-003-consultar-distribuidor.md) Consultar Distribuidor — 33 nodos, 2 decisiones
- [DA-CONS-004](actividades/DA-CONS-004-consultar-empleado.md) Consultar Empleado — 33 nodos, 2 decisiones
- [DA-DIST-001](actividades/DA-DIST-001-gestionar-distribuidores-y-comisiones.md) Gestionar Distribuidores y Comisiones — 4 nodos, 0 decisiones
- [DA-DIST-002](actividades/DA-DIST-002-crear-perfil-distribuidor.md) Crear Perfil Distribuidor — 28 nodos, 2 decisiones
- [DA-DIST-003](actividades/DA-DIST-003-modificar-perfil-distribuidor.md) Modificar Perfil Distribuidor — 30 nodos, 2 decisiones
- [DA-DIST-004](actividades/DA-DIST-004-eliminar-perfil-distribuidor.md) Eliminar Perfil Distribuidor — 21 nodos, 0 decisiones
- [DA-DIST-005](actividades/DA-DIST-005-generar-cheque-a-distribuidor.md) Generar Cheque a Distribuidor — 26 nodos, 0 decisiones
- [DA-DIST-006](actividades/DA-DIST-006-calcular-comision-de-distribuidor.md) Calcular Comision de Distribuidor — 19 nodos, 0 decisiones
- [DA-DIST-007](actividades/DA-DIST-007-clasificar-distribuidor.md) Clasificar Distribuidor — 23 nodos, 1 decisiones
- [DA-DOM-001](actividades/DA-DOM-001-gestionar-dominios.md) Gestionar Dominios — 4 nodos, 0 decisiones
- [DA-DOM-002](actividades/DA-DOM-002-solicitar-registro-de-dominio.md) Solicitar Registro de Dominio — 32 nodos, 2 decisiones
- [DA-DOM-003](actividades/DA-DOM-003-transferir-dominio-existente.md) Transferir Dominio Existente — 19 nodos, 1 decisiones
- [DA-EMP-001](actividades/DA-EMP-001-gestionar-empleado.md) Gestionar Empleado — 4 nodos, 0 decisiones
- [DA-EMP-002](actividades/DA-EMP-002-crear-perfil-empleado.md) Crear Perfil Empleado — 28 nodos, 2 decisiones
- [DA-EMP-003](actividades/DA-EMP-003-modificar-perfil-empleado.md) Modificar Perfil Empleado — 30 nodos, 2 decisiones
- [DA-EMP-004](actividades/DA-EMP-004-eliminar-perfil-empleado.md) Eliminar Perfil Empleado — 23 nodos, 1 decisiones
- [DA-PAG-001](actividades/DA-PAG-001-gestionar-pagos-y-facturacion.md) Gestionar Pagos Y Facturacion — 4 nodos, 0 decisiones
- [DA-PAG-002](actividades/DA-PAG-002-cargar-pago-a-tarjeta-de-credito.md) Cargar Pago a Tarjeta de Credito — 33 nodos, 1 decisiones
- [DA-TCK-001](actividades/DA-TCK-001-gestionar-soporte-tecnico.md) Gestionar Soporte Tecnico — 14 nodos, 1 decisiones
- [DA-TCK-002](actividades/DA-TCK-002-generar-ticket.md) Generar Ticket — 17 nodos, 0 decisiones
- [DA-TCK-003](actividades/DA-TCK-003-consultar-tickets.md) Consultar Tickets — 24 nodos, 1 decisiones
- [DA-TCK-004](actividades/DA-TCK-004-escalar-ticket.md) Escalar Ticket — 15 nodos, 0 decisiones
- [DA-TCK-005](actividades/DA-TCK-005-resolver-ticket.md) Resolver Ticket — 18 nodos, 0 decisiones

## Requisitos

- **RF-01** Crear perfil de cliente (datos personales, sitio Web, modo de pago)
- **RF-02** Modificar perfil de cliente
- **RF-03** Eliminar (borrar) perfil de cliente
- **RF-04** Validar dirección y tarjeta de crédito del cliente antes de persistir en la base de datos
- **RF-05** Crear perfil de empleado
- **RF-06** Modificar perfil de empleado
- **RF-07** Eliminar perfil de empleado
- **RF-08** Crear perfil de distribuidor
- **RF-09** Modificar perfil de distribuidor
- **RF-10** Eliminar perfil de distribuidor
- **RF-11** Clasificar al distribuidor como Básico o Premium según cantidad de dominios
- **RF-12** Consultar cliente (vista básica)
- **RF-13** Consultar distribuidor (vista básica)
- **RF-14** Consultar empleado (vista básica)
- **RF-15** Ver más detalles (vista detallada) de cliente/distribuidor/empleado
- **RF-16** Cargar pago de hosting a la tarjeta de crédito del cliente (VISA, MASTERCARD, DINERS)
- **RF-17** Registrar el cobro a distribuidores autorizados por parte de ChibchaWeb
- **RF-18** Registrar solicitud de registro de dominio nuevo (diligenciar datos)
- **RF-19** Generar archivo XML con los datos de la solicitud de dominio
- **RF-20** Enviar la solicitud de dominio al registrador externo
- **RF-21** Calcular la comisión del distribuidor (10% Básico / 15% Premium)
- **RF-22** Generar el cheque de pago de comisión al distribuidor
- **RF-23** Generar ticket de soporte técnico por novedad reportada en un sitio Web
- **RF-24** Enrutar el ticket a través de los niveles de servicio de soporte técnico
- **RF-25** Consultar diariamente los tickets generados (equipo de soporte)
- **RF-26** Resolver el ticket de soporte técnico
- **RF-27** Migrar los registros del sistema legado a la nueva versión del sistema
- **RF-28** Validar los registros de hosting migrados para garantizar su confiabilidad
- **RF-29** Iniciar sesión en el sistema
- **RF-31** Cargar la interfaz principal según el perfil del usuario

## Clases del dominio

`AccesoDenegado`, `AlcancePermiso`, `AreaEmpleado`, `AsignacionPermiso`, `Cargo`, `CatalogoBase`, `CatalogoIncompleto`, `CategoriaDistribuidor`, `ChequeComision`, `Cliente`, `Direccion`, `Distribuidor`, `Dominio`, `Empleado`, `EntidadBase`, `ErrorAccesoDatos`, `EstadoCargo`, `EstadoCuenta`, `EstadoEnAtencion`, `EstadoMigracion`, `EstadoNoResuelto`, `EstadoPendiente`, `EstadoResuelto`, `EstadoSolicitudDominio`, `EstadoSolicitudEliminacion`, `EstadoTicket`, `EstadoVenta`, `FranquiciaTarjeta`, `GrupoPermisos`, `InformeEstructura`, `IteradorVentas`, `IteradorVentasPorEstado`, `LoteMigracion`, `ModuloSistema`, `NivelSoporte`, `OpcionDominio`, `Pagador`, `ParametroSistema`, `PeriodoPago`, `Permiso`, `PermisoSimple`, `Persona`, `PlanHosting`, `RegistroMigrado`, `Rol`, `SitioWeb`, `SolicitudDominio`, `SolicitudEliminacion`, `TarjetaCredito`, `Ticket`, `TipoIdentificacion`, `TipoSolicitudDominio`, `TipoToken`, `TokenSeguridad`, `TransicionNoPermitida`, `Usuario`, `Venta`

Detalle en [dominio.md](dominio.md).
