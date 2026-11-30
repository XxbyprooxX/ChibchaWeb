# ChibchaWeb · Interfaz gráfica de escritorio (Java Swing)

Implementación completa de las interfaces gráficas del sistema **ChibchaWeb**, derivadas del modelo
`Nuevo_Modelado_and-CL_22_10_2026.qea` (actores, 38 casos de uso, 30 requerimientos funcionales,
diagramas de actividades y modelo de dominio).

Es una sola ventana (`JFrame`) que alterna todas las vistas con `CardLayout`. La capa de servicios es
simulada y guarda los datos en memoria, así que todos los flujos se pueden probar sin base de datos.

## Requisitos y ejecución

* JDK 17 o superior.
* Con Maven: `mvn package` y luego `java -jar target/chibchaweb-gui.jar` (o `mvn exec:java`).
* Sin Maven: `./ejecutar.sh` (Linux/macOS) o `ejecutar.bat` (Windows).
  Si copia `flatlaf-3.5.1.jar` en `lib/`, se usa FlatLaf. Si no está, la aplicación usa Nimbus con la misma paleta.

### Cuentas de demostración (contraseña `Chibcha2026*`)

| Usuario | Rol | Módulos visibles |
|---|---|---|
| `admin` | Administrador | Inicio, Gestión del Cliente (solicitudes de eliminación), Empleados, Distribuidores, Consultas, Migración |
| `cliente` | Cliente | Inicio, Gestión del Cliente, Consultas (solo sus datos), Dominios, Soporte (generar ticket) |
| `distribuidor` | Distribuidor | Inicio, Consultas, Pagos y Facturación |
| `empleado` | Empleado (Facturación) | Inicio, Consultas, Pagos y Facturación |
| `rrhh` | Personal RR.HH. | Inicio, Empleados, Distribuidores, Consultas, Pagos |
| `soporte` / `soporte2` | Personal Soporte Técnico | Inicio, Consultas, Pagos, Soporte (consultar/escalar/resolver) |

### Simulación de errores

* `-Dchibchaweb.simularErrorBD=true` simula el "mensaje de error de base de datos con opción Aceptar".
* `-Dchibchaweb.simularErrorRed=true` simula el "mensaje de error de red" (correo y registrador).
* Los correos de verificación y recuperación aparecen en una **bandeja simulada** dentro de cada pantalla.

## Verificación

`herramientas/verificar.sh` compila el proyecto y ejecuta:

* `PruebasFuncionales`: 35 verificaciones sin interfaz gráfica (autenticación y bloqueo, ACC-005, tarjetas,
  comisiones, consultas por rol, tickets, dominios, recuperación, 2FA, pagos, montos, ordenamiento de
  tablas y concurrencia de la migración). Termina con código 1 si alguna falla.
* `CapturasPantallas`: recorre la aplicación con cada rol y regenera las 72 capturas de `docs/capturas/`
  (en Linux sin pantalla usa `xvfb-run`). Con `--sin-capturas` solo corre las pruebas.

La evolución del proyecto, las decisiones técnicas y los puntos abiertos están en
`REGISTRO_CAMBIOS_Y_CONSIDERACIONES.md`. El código completo, archivo por archivo, está en `CODIGO_FUENTE.md`.

## Estructura de paquetes

```
co.chibchaweb
├── app            ChibchaWebApp (main)
├── modelo         Entidades, enumeraciones, catálogos y DTO (DatosPerfil, ResultadoValidacion)
├── servicio       Almacén en memoria y servicios: Autenticación, Verificación 2FA, ValidadorDatos (ACC-005),
│                  Perfiles, Consultas (proxy por rol), Comisiones, Pagos, Dominios (XML), Soporte, Migración
└── ui
    ├── tema         Tema: paleta, tipografía, instalación de FlatLaf/Nimbus
    ├── navegacion   Navegador (CardLayout), Vista (superclase de pantallas), Rutas
    ├── componentes  Boton, CampoTexto, CampoClave, FormularioBuilder (GridBagLayout), ModeloTabla,
    │                Mensajes, MenuOpciones, PanelDetalle, FormularioPerfil, SelectorPersonas, ...
    ├── principal    VentanaPrincipal, PanelAcceso, PanelAplicacion, BarraLateral, BarraSuperior, PanelInicio
    └── vistas       acceso · clientes · empleados · distribuidores · consultas · pagos · dominios ·
                     soporte · migracion · comun (bases maestro-detalle reutilizables)
```

## Cobertura de casos de uso → pantallas

| Caso de uso | Pantalla (clase) | Flujo implementado según el diagrama de actividades |
|---|---|---|
| ACC-001 Cargar Interfaz | `InicioAccesoPanel`, `VentanaPrincipal` | Opciones Iniciar sesión, Crear perfil y Recuperar contraseña; si hay sesión activa abre la ventana principal |
| ACC-002 Iniciar Sesión | `IniciarSesionPanel` | Ingresar/Cancelar, error de credenciales, bloqueo tras 5 intentos, módulos según el rol (RF-31) |
| ACC-003 Recuperar Contraseña | `RecuperarContrasenaPanel` | 3 pasos: cuenta → enlace recibido en el correo → nueva contraseña (Guardar/Cancelar) |
| ACC-004 Crear Perfil | `CrearPerfilPanel` + `FormularioPerfil` | Datos personales, ubicación, credenciales, paquete, plan de pago y tarjeta; Confirmar/Cancelar |
| ACC-005 Validar Datos | `ValidadorDatos` (mensajes en formularios) | Estructura según el rol, duplicados, verificación de tarjeta (Luhn, prefijo, longitud, CVV, vencimiento) |
| ACC-006 Autenticación en dos pasos | `VerificacionCorreoDialog` | Verificar / Reenviar código / Cancelar, 3 intentos, 5 envíos |
| CLI-001 Gestionar Perfil Cliente | `GestionClientePanel` | Menú según el rol y resumen del perfil |
| CLI-002 Modificar Perfil Cliente | `ModificarPerfilClientePanel` | Formulario con los datos actuales y opciones Guardar/Cancelar |
| CLI-003 Eliminar Perfil Cliente | `SolicitudesEliminacionPanel` | Lista de solicitudes → detalle → Eliminar/Cancelar (Administrador) |
| CLI-004 Ordenar Eliminación | `OrdenarEliminacionPanel` | Confirmar/Cancelar, notificación al Administrador |
| EMP-001…004 | `GestionEmpleadosPanel`, `CrearEmpleadoPanel`, `ModificarEmpleadoPanel`, `EliminarEmpleadoPanel` | Enviar/Cancelar, Reintentar/Salir, lista → información → Modificar o Eliminar perfil |
| DIST-001…004 | `GestionDistribuidoresPanel`, `Crear/Modificar/EliminarDistribuidorPanel` | Igual que empleados |
| DIST-005/006/007 | `GenerarChequePanel`, `ChequeDialog` | Clasificación Básico (≤100) / Premium, comisión del 10 % o 15 %, cheque con el valor en letras y notificación |
| CONS-001…004 | `GestionConsultasPanel`, `ConsultarCliente/Distribuidor/EmpleadoPanel`, `DetallePersonaDialog` | Filtros (Buscar/Limpiar), lista, datos básicos (Más detalles/Salir), vista detallada (Cerrar), restricción por rol |
| PAG-001/002 | `GestionPagosPanel`, `CargarPagoPanel`, `FormularioCobroDialog`, `HistorialCobrosPanel` | Lista de clientes y distribuidores → Cargar pago → formulario (cobrador, ID, motivo, monto) → aprobado/rechazado |
| DOM-001/002/003 | `GestionDominiosPanel`, `SolicitarRegistroDominioPanel`, `TransferirDominioPanel`, `SolicitudesDominioPanel`, `XmlSolicitudDialog` | Tres URL + Cédula/NIT, XML enviado al registrador, validación aleatoria de la transferencia |
| TCK-001…005 | `GestionSoportePanel`, `GenerarTicketPanel`, `MisTicketsPanel`, `ConsultarTicketsPanel`, `EscalarTicketDialog`, `ResolverTicketDialog` | Pantalla según el rol, ticket creado en Nivel 1 con estado Pendiente, filtros por fecha/estado/ID/nivel, escalar a Nivel 2/3, Resuelto/No resuelto |
| MIG-001/002/003 | `GestionMigracionPanel`, `MigrarDatosPanel`, `VerificarDatosPanel` | SwingWorker con barra de progreso y bitácora, verificación de hashes por lote |

`docs/capturas/` contiene 72 capturas de todas las pantallas y diálogos, tomadas por rol.
