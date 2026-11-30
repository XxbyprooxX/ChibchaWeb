# REGISTRO DE CAMBIOS Y CONSIDERACIONES — ChibchaWeb GUI (Java Swing)

> Documento de cierre del proyecto. Permite entender el proyecto completo sin leer el historial de la
> conversación en que se construyó: qué se pidió, qué se entregó, cómo evolucionó, por qué se tomó cada
> decisión, qué se descartó y qué queda pendiente.
>
> * Proyecto: `co.chibchaweb:chibchaweb-gui:1.0.0`, Java 17, Swing/AWT.
> * Fuente del análisis: modelo de Enterprise Architect `Nuevo_Modelado_and-CL_22_10_2026.qea`.
> * Sesiones: construcción el 25/10/2026, preguntas de alcance esa misma noche, auditoría y cierre el 29/11/2026.

---

## Índice

1. [Visión general y estado final del proyecto](#1-visión-general-y-estado-final-del-proyecto)
2. [Bitácora detallada de cambios (iteración por iteración)](#2-bitácora-detallada-de-cambios-iteración-por-iteración)
3. [Justificación de decisiones técnicas y metodológicas](#3-justificación-de-decisiones-técnicas-y-metodológicas)
4. [Enfoques descartados y errores resueltos](#4-enfoques-descartados-y-errores-resueltos)
5. [Consideraciones críticas, supuestos y casos borde](#5-consideraciones-críticas-supuestos-y-casos-borde)
6. [Guía de continuidad y próximos pasos](#6-guía-de-continuidad-y-próximos-pasos)

---

## 1. Visión general y estado final del proyecto

### 1.1 Objetivo inicial

La solicitud original pedía, actuando como desarrollador senior de Java Desktop, el **código completo en Java
Swing de todas las interfaces gráficas** del sistema descrito en el modelo `.qea`, con estas condiciones:

| Requisito original | Cómo se cumplió |
|---|---|
| Cubrir todas las pantallas y submenús del sistema | 43 pantallas (36 vistas y 7 diálogos) para los 38 casos de uso del modelo |
| Navegación con `CardLayout` sin cerrar la ventana principal | Dos niveles de `CardLayout`: `VentanaPrincipal` (acceso o aplicación) y `Navegador` (vistas de los módulos) |
| Código íntegro, sin `// TODO` ni omisiones | Verificado con búsqueda en todo el código: solo hay coincidencias con la palabra "todos" |
| Layouts adecuados (`GridBagLayout`, `BorderLayout`, `BoxLayout`) | `FormularioBuilder` y `PanelDetalle` usan `GridBagLayout`; las estructuras usan `BorderLayout`; los menús y cabeceras usan `BoxLayout` |
| Estética moderna con `UIManager` o FlatLaf | `Tema.instalar()` usa FlatLaf si está en el classpath y, si no, Nimbus con la misma paleta; los componentes propios se pintan igual con ambos |
| Buenas prácticas con `JButton`, `JTextField`, `JPasswordField`, `JLabel`, `JComboBox` y `JTable` | Subclases y fábricas propias: `Boton`, `CampoTexto`, `CampoClave`, `Componentes.combo`, `Componentes.tabla` |
| Código delimitado por clase con paquete e importaciones | `CODIGO_FUENTE.md` contiene todos los archivos completos, y el zip incluye el proyecto Maven |

### 1.2 Resultado alcanzado

* **143 clases Java** en producción (unas 10.100 líneas) y 2 herramientas de verificación.
* Las vistas usan **datos reales en memoria**: los formularios validan, guardan, listan, filtran, escalan
  tickets, generan cheques, XML y lotes de migración. La capa de servicios simula la base de datos, el
  correo, la franquicia de la tarjeta y el registrador de dominios (ver §3.2).
* **Menús según el rol** (RF-31): cada uno de los 6 roles solo registra y ve las vistas de sus módulos.
* **Verificación automatizada**: 35 pruebas funcionales (35/35 correctas) y 72 capturas generadas
  automáticamente, con todos los roles, pantallas y diálogos.
* Compila sin errores ni advertencias con `javac --release 17 -Xlint:all` (se excluyen solo `serial` y
  `this-escape`, ver §5.6).

### 1.3 Origen de los requisitos: qué se extrajo del modelo `.qea`

El archivo `.qea` es una base de datos **SQLite** (formato de Enterprise Architect 16). Se consultó
directamente con Python (`sqlite3`) en las tablas `t_package`, `t_object`, `t_attribute` y `t_connector`:

* **Actores**: Usuario (generalización), Cliente, Administrador, Empleado, Distribuidor, Personal RR.HH. y
  Personal Soporte Técnico. Los dos últimos especializan a Empleado.
* **38 casos de uso** en 9 paquetes: ACC (6), CLI (4), EMP (4), DIST (7), CONS (4), PAG (2), DOM (3),
  TCK (5), MIG (3), además de requerimientos funcionales RF-xx citados en las notas.
* **Diagramas de actividades**: acciones como "Mostrar formulario con opciones Enviar y Cancelar",
  "Mostrar mensaje de error en los datos con opciones Reintentar y Salir" o "Mostrar lista … con opción
  Seleccionar". Estas acciones definieron los botones, mensajes y transiciones de cada pantalla.
* **Clases del dominio y sus atributos** (Persona, Pagador, Cliente, Distribuidor, Empleado, Ticket,
  SolicitudDominio, LoteMigracion, catálogos, etc.). Dieron origen al paquete `modelo`.
* **Notas con reglas de negocio**, por ejemplo: "Se simulará de forma aleatoria si es válida o no la
  URL" (dominios), los clientes solo consultan sus propios datos, la categoría Básico llega hasta 100
  ventas activas y Premium supera 100.
* **Laguna detectada**: el paquete de Migración **no tiene diagrama de actividades**. Sus pantallas se
  diseñaron a partir de los casos de uso y de las entidades `LoteMigracion` y `RegistroMigrado` (ver §5.3).

### 1.4 Estructura definitiva del proyecto

```
chibchaweb-gui/
├── pom.xml                                   Build Maven (Java 17, FlatLaf 3.5.1, jar con dependencias, exec)
├── ejecutar.sh / ejecutar.bat                Compilar y ejecutar sin Maven (usa lib/*.jar si existe)
├── README.md                                 Guía de uso, cuentas demo, mapa casos de uso → clases
├── REGISTRO_CAMBIOS_Y_CONSIDERACIONES.md     Este documento
├── CODIGO_FUENTE.md                          Contenido íntegro de todos los archivos del proyecto
├── lib/.gitkeep                              Carpeta opcional para flatlaf-3.5.1.jar
├── docs/capturas/*.png                       72 capturas generadas por CapturasPantallas
├── herramientas/
│   ├── verificar.sh                          Compila, corre pruebas y regenera capturas
│   ├── PruebasFuncionales.java               35 verificaciones sin interfaz gráfica
│   └── CapturasPantallas.java                Recorre la aplicación con cada rol y captura cada pantalla
└── src/main/java/co/chibchaweb/
    ├── app/            (1)  Punto de entrada
    ├── modelo/        (40)  Dominio, enumeraciones, catálogos y DTO
    ├── servicio/      (19)  Almacén en memoria, servicios por caso de uso, utilidades
    └── ui/
        ├── tema/        (1)  Paleta, tipografía, Look & Feel
        ├── navegacion/  (3)  CardLayout de vistas
        ├── componentes/(23)  Componentes visuales reutilizables
        ├── principal/   (6)  Ventana, marco de acceso, shell de la aplicación, inicio
        └── vistas/     (44)  acceso(6) clientes(4) empleados(4) distribuidores(6) consultas(6)
                              pagos(4) dominios(5) soporte(7) migracion(3) comun(5)
```

#### 1.4.1 Rol de cada archivo: `app`, `ui.tema`, `ui.navegacion`, `ui.principal`

| Archivo | Rol |
|---|---|
| `app/ChibchaWebApp` | `main`: activa el antialiasing, instala el tema y abre `VentanaPrincipal` en el hilo de eventos (EDT) |
| `ui/tema/Tema` | Constantes de color, `fuente()`, elección de la familia tipográfica disponible, FlatLaf o Nimbus y valores de `UIManager` |
| `ui/navegacion/Navegador` | Contenedor con `CardLayout`: `registrar(ruta, vista)` e `ir(ruta)` (llama a `alMostrar`), con oyentes para la barra lateral y la barra superior |
| `ui/navegacion/Vista` | Superclase abstracta de las vistas: encabezado (título, descripción, Volver), panel de contenido y `alMostrar()` |
| `ui/navegacion/Rutas` | Constantes de las 32 rutas (`modulo/accion`) y `moduloDe(ruta)` |
| `ui/principal/VentanaPrincipal` | `JFrame` único; `CardLayout` raíz entre acceso y aplicación; `alIniciarSesion` y `alCerrarSesion` |
| `ui/principal/PanelAcceso` | `CardLayout` de las 4 pantallas de acceso más el panel de marca con degradado |
| `ui/principal/PanelAplicacion` | Shell autenticado: registra solo las vistas que permite el rol, con barra lateral, barra superior y navegador |
| `ui/principal/BarraLateral` | Menú de módulos según `Modulo.permite(rol)`, tarjeta del usuario y "Cerrar sesión" |
| `ui/principal/BarraSuperior` | Migas de pan (módulo / vista), fecha, insignia del rol y nombre |
| `ui/principal/PanelInicio` | Tablero con indicadores según el rol y accesos rápidos a los módulos |

#### 1.4.2 Rol de cada archivo: `ui.componentes`

| Archivo | Rol |
|---|---|
| `Avatar` | Círculo o cuadrado con iniciales; reemplaza a los iconos binarios |
| `BarraDesplazamientoUI` | `ScrollBarUI` delgada y redondeada, sin flechas |
| `BordeCampo` | Borde redondeado con estado de foco y de error (`PROPIEDAD_ERROR`) |
| `Boton` | `JButton` con 6 variantes (PRIMARIO, SECUNDARIO, PELIGRO, EXITO, FANTASMA, ACENTO) pintadas a mano |
| `CampoTexto` / `CampoClave` | Campos con texto guía, `marcarError()` y `valor()`; `CampoClave.mostrar()` revela la contraseña |
| `ComparadorCeldas` | Comparador de ordenamiento para fechas, montos, insignias y códigos (cierre, §2 iteración 10) |
| `Componentes` | Fábrica: etiquetas, `parrafo`, `combo`, `tabla`, `envolverTabla`, `desplazable`, `dividir`, `pestanas`, `barraProgreso`, `selectorFechaHora`, `barraAcciones`, `ventanaDe`, `fijarTamanoHtml` |
| `EncabezadoVista` | Botón Volver, título, descripción y zona de acciones |
| `FormularioBuilder` | Constructor fluido de formularios sobre `GridBagLayout`, en N columnas, con secciones y campos obligatorios (*) |
| `FormularioPerfil` | Formulario de perfil reutilizado en 6 modos (registro y edición de cliente, crear y editar empleado o distribuidor) |
| `Insignia` | Píldora de estado con tono automático (`tonoPara`) |
| `Mensajes` | Diálogos modales: éxito, info, advertencia, error, error de base de datos o de red, Reintentar/Salir, confirmar, sin resultados (Finalizar) |
| `MenuOpciones` | Cuadrícula de tarjetas clicables para los menús "Gestionar …" |
| `ModeloTabla<T>` | `AbstractTableModel` genérico definido por columnas (nombre y extractor) |
| `OyenteDocumento` | Adaptador de `DocumentListener` a un `Runnable` |
| `PanelDesplazable` | Panel `Scrollable` que sigue el ancho y conserva la altura |
| `PanelDetalle` | Pares clave/valor de solo lectura en `GridBagLayout`, con secciones y `datoAncho` |
| `PanelTarjeta` | Superficie blanca redondeada |
| `PanelVacio` | Estado vacío ("Sin selección", "Realice una búsqueda") |
| `PestanasUI` | `TabbedPaneUI` plana con subrayado |
| `SelectorPersonas<T>` | Tabla filtrable con botón Seleccionar ("Mostrar lista … con opción Seleccionar") |
| `TarjetaMetrica` | Indicador numérico del tablero |

#### 1.4.3 Rol de cada archivo: `ui.vistas`

| Paquete / archivo | Caso de uso | Rol |
|---|---|---|
| `acceso/MarcoAcceso` | — | Tarjeta centrada común a las pantallas de acceso |
| `acceso/InicioAccesoPanel` | ACC-001 | Opciones de acceso y tabla de cuentas de demostración |
| `acceso/IniciarSesionPanel` | ACC-002 | Usuario y contraseña, Ingresar/Cancelar, "¿Olvidó su contraseña?" |
| `acceso/CrearPerfilPanel` | ACC-004 (+005, +006) | Registro de cliente, Confirmar/Cancelar |
| `acceso/VerificacionCorreoDialog` | ACC-006 | Código 2FA: Verificar, Reenviar código y Cancelar |
| `acceso/RecuperarContrasenaPanel` | ACC-003 | Tres pasos internos con `CardLayout` |
| `clientes/GestionClientePanel` | CLI-001 | Menú según el rol y resumen del perfil del cliente |
| `clientes/ModificarPerfilClientePanel` | CLI-002 | Edición con Guardar/Cancelar |
| `clientes/OrdenarEliminacionPanel` | CLI-004 | Confirmar/Cancelar la solicitud de eliminación |
| `clientes/SolicitudesEliminacionPanel` | CLI-003 | Lista y detalle de solicitudes, Eliminar/Cancelar (Administrador) |
| `comun/VistaSeleccionDetalle<T>` | — | Base maestro-detalle (lista a la izquierda, `CardLayout` a la derecha) |
| `comun/VistaCrearPerfil` | — | Base del flujo de creación (Enviar, ACC-005, Reintentar/Salir, éxito) |
| `comun/VistaModificarPerfil<T>` | — | Base de la modificación (información, Modificar, formulario, Enviar) |
| `comun/VistaEliminarPerfil<T>` | — | Base de la eliminación (información, Eliminar perfil o Cancelar) |
| `comun/DetallesPersona` | — | Rellena un `PanelDetalle` con los datos básicos o detallados de una persona |
| `empleados/*` (4) | EMP-001 a 004 | Menú y especializaciones de las bases `comun` |
| `distribuidores/*` (4 CRUD) | DIST-001 a 004 | Ídem |
| `distribuidores/GenerarChequePanel` | DIST-005 (+006, +007) | Clasificación, comisión, ventas activas, cheques emitidos y botón Generar cheque |
| `distribuidores/ChequeDialog` | DIST-005 | Documento del cheque dibujado con Java2D y el valor en letras |
| `consultas/GestionConsultasPanel` | CONS-001 | Menú filtrado según los permisos del rol |
| `consultas/ConsultaPersonasPanel<T>` | — | Base de las consultas: filtros, resultados, datos básicos, Más detalles/Salir |
| `consultas/Consultar{Cliente,Distribuidor,Empleado}Panel` | CONS-002, 003, 004 | Columnas y criterios de cada tipo |
| `consultas/DetallePersonaDialog` | RF-15 | Vista detallada con pestañas (sitios, dominios, ventas) |
| `pagos/GestionPagosPanel` | PAG-001 | Menú de pagos |
| `pagos/CargarPagoPanel` | PAG-002 | Lista de clientes y distribuidores, información, Cargar pago |
| `pagos/FormularioCobroDialog` | PAG-002 | Cobrador, ID, motivo, monto y tarjeta; Cargar/Cancelar |
| `pagos/HistorialCobrosPanel` | RF-16, RF-17 | Historial con indicadores y filtro por estado |
| `dominios/GestionDominiosPanel` | DOM-001 | Menú y tabla de "Mis dominios" |
| `dominios/SolicitarRegistroDominioPanel` | DOM-002 | Cédula/NIT y 3 URL; Enviar/Cancelar |
| `dominios/TransferirDominioPanel` | DOM-003 | Cédula/NIT y URL; validación aleatoria |
| `dominios/SolicitudesDominioPanel` | RF-18, RF-20 | Historial de solicitudes y "Ver archivo XML" |
| `dominios/XmlSolicitudDialog` | RF-19 | XML generado y disponibilidad de cada opción |
| `soporte/GestionSoportePanel` | TCK-001 | Pantalla según el rol (cliente o personal de soporte) |
| `soporte/GenerarTicketPanel` | TCK-002 | Título, sitio, acciones, comportamiento anómalo, fecha y hora |
| `soporte/MisTicketsPanel` | RF-23 | Seguimiento de los tickets del cliente |
| `soporte/ConsultarTicketsPanel` | TCK-003 | Filtros por ID, estado, nivel y rango de fechas; Escalar/Resolver |
| `soporte/EscalarTicketDialog` | TCK-004 | Nivel 2 o Nivel 3 (solo niveles superiores al actual) |
| `soporte/ResolverTicketDialog` | TCK-005 | Solución y estado Resuelto o No resuelto |
| `soporte/DetalleTicket` | — | Columnas y detalle compartidos por las vistas de tickets |
| `migracion/GestionMigracionPanel` | MIG-001 | Menú e historial de lotes |
| `migracion/MigrarDatosPanel` | MIG-002 (+003) | SwingWorker, barra de progreso, bitácora y verificación automática |
| `migracion/VerificarDatosPanel` | MIG-003 | Verificación de un lote, filtro de inconsistencias |

#### 1.4.4 Rol de cada archivo: `modelo` y `servicio`

| Grupo | Archivos | Rol |
|---|---|---|
| Roles y módulos | `Rol`, `Modulo` | 6 roles; 9 módulos con sus roles permitidos (RF-31) |
| Jerarquía de personas | `Persona` → `Pagador` → `Cliente`/`Distribuidor`; `Persona` → `Empleado`; `Usuario` | Perfiles y credenciales |
| Catálogos | `ItemCatalogo` → `PlanHosting`, `PeriodoPago`, `FranquiciaTarjeta`, `TipoIdentificacion`, `AreaEmpleado`, `CategoriaDistribuidor`, `NivelSoporte` | Valores parametrizables con sus reglas (prefijos, longitudes, porcentajes) |
| Entidades | `Direccion`, `TarjetaCredito`, `SitioWeb`, `Dominio`, `Venta`, `ChequeComision`, `Cargo`, `SolicitudEliminacion`, `SolicitudDominio`, `OpcionDominio`, `Ticket`, `LoteMigracion`, `RegistroMigrado` | Dominio del negocio |
| Enumeraciones | `EstadoCuenta`, `EstadoSolicitudEliminacion`, `EstadoVenta`, `EstadoCargo`, `TipoSolicitudDominio`, `EstadoSolicitudDominio`, `EstadoTicket`, `EstadoMigracion`, `CodigoResultadoValidacion` | Estados con etiqueta en español |
| DTO | `DatosPerfil`, `ResultadoValidacion` | Contrato entre `FormularioPerfil` y `ValidadorDatos`/`ServicioPerfiles` |
| Infraestructura | `AlmacenDatos`, `Sesion`, `Seguridad`, `Formatos`, `NumeroEnLetras`, `NotificadorCorreo` | Base de datos simulada con datos semilla, sesión, hash SHA-256, formato es-CO, valor en letras, bandeja de correo |
| Excepciones | `ExcepcionBaseDatos`, `ExcepcionRed`, `ExcepcionNegocio` | Corresponden a los tres tipos de mensaje de error de los diagramas |
| Servicios | `ServicioAutenticacion`, `ServicioVerificacionCorreo`, `ValidadorDatos`, `ServicioPerfiles`, `ServicioConsultas`, `ServicioComisiones`, `ServicioPagos`, `ServicioDominios`, `ServicioSoporte`, `ServicioMigracion` | Un servicio por grupo de casos de uso |

---

## 2. Bitácora detallada de cambios (iteración por iteración)

Cada cambio indica **qué** se modificó, **dónde**, **por qué** y con qué **impacto**.

### Iteración 0: análisis del modelo (25/10/2026)

* **Qué**: lectura del `.qea` como SQLite; inventario de actores, casos de uso, paquetes, clases con
  atributos, relaciones actor–caso de uso, acciones de los diagramas de actividades y notas.
* **Por qué**: el `.qea` pesa 5,1 MB y es binario; leerlo por partes como texto no servía, pero consultar
  sus tablas sí.
* **Impacto**: definió el inventario de pantallas, la matriz rol–módulo, los textos de los botones y
  mensajes, y detectó que MIG no tiene diagrama de actividades.

### Iteración 1: modelo de dominio y servicios simulados

* **Qué**: 40 clases en `modelo` y 19 en `servicio`. Datos semilla en `AlmacenDatos.sembrarDatos()`:
  5 clientes, 5 empleados más el administrador, 3 distribuidores (uno con 124 ventas activas para tener
  un caso Premium), 3 tickets, 1 solicitud de eliminación, 2 cargos y 1 solicitud de dominio.
* **Ajuste dentro de la iteración**: en `ServicioComisiones.generarCheque` y
  `ServicioPerfiles.ordenarEliminacion` los bloques `catch (ExcepcionRed)` tenían instrucciones sin efecto
  (`ch.getNumero()` y un `setEstado(PENDIENTE)` redundante). Se reemplazaron por
  `Logger.warning(...)`. **Por qué**: un fallo al notificar no debe abortar la operación principal, pero
  tampoco debe ocultarse. **Impacto**: ninguno en la interfaz; se agregaron los imports de
  `java.util.logging.Logger`.
* **Verificación**: compilación limpia de las 59 clases.

### Iteración 2: infraestructura de la interfaz

* **Qué**: `Tema`, `Navegador`, `Vista`, `Rutas` y los componentes base (`Boton`, `CampoTexto`,
  `CampoClave`, `BordeCampo`, `PanelTarjeta`, `Insignia`, `Avatar`, `EncabezadoVista`, `MenuOpciones`,
  `FormularioBuilder`, `ModeloTabla`, `Componentes`, `Mensajes`, `PanelDetalle`, `PanelVacio`,
  `TarjetaMetrica`, `FormularioPerfil`, `SelectorPersonas`).
* **Corrección: `Insignia.tonoPara`**. En la primera versión se evaluaba primero el grupo de "éxito",
  donde estaba `contains("activa")`. Como "inactiva" contiene "activa", la palabra "Inactiva" se pintaba en
  verde. **Cambio**: se evalúan primero los términos de error. **Impacto**: los estados Inactiva,
  No resuelto y Rechazado se colorean bien en todas las tablas.
* **Refactor: `Mensajes.mostrar`**. Tenía un ternario redundante (`... ? PRIMARIO : PRIMARIO`) y se
  simplificó a `i == 0 ? PRIMARIO : SECUNDARIO`.
* **Refactor: `Componentes.barraAcciones`**. Se agregó al detectar que `ModificarPerfilClientePanel`
  definía una clase interna `JPanelBotones` solo para una fila de botones. **Impacto**: todas las barras
  inferiores usan el mismo helper.

### Iteración 3: vistas de los 9 módulos

* **Qué**: las pantallas de acceso, clientes, empleados, distribuidores, consultas, pagos, dominios,
  soporte y migración, más `PanelAplicacion`, `BarraLateral`, `BarraSuperior` y `PanelInicio`.
* **Decisión estructural**: crear el paquete `vistas/comun` con `VistaSeleccionDetalle`,
  `VistaCrearPerfil`, `VistaModificarPerfil`, `VistaEliminarPerfil` y `DetallesPersona`. **Por qué**:
  EMP-002/003/004 y DIST-002/003/004 tienen diagramas casi idénticos. **Impacto**: cada vista concreta de
  esos casos queda en 40 a 70 líneas, y `GenerarChequePanel` y `CargarPagoPanel` reutilizan la misma base.
* **Ajustes**:
  * Se eliminaron helpers sin uso que habían quedado en `SolicitarRegistroDominioPanel.estilo()` y
    `GenerarTicketPanel.fila()`.
  * En `ChequeDialog` la línea MICR usaba los glifos `⑈ ⑆`, que no tienen cobertura en las fuentes
    comunes, y se reemplazaron por ASCII (`|`, `:`).
  * Se agregaron `NumeroEnLetras` (valor del cheque en letras) y `Mensajes.sinResultados` (botón
    "Finalizar", como dice el diagrama).
* **Verificación**: compilación limpia del proyecto completo.

### Iteración 4: primera verificación visual (arnés de capturas, 72 imágenes)

Se ejecutó la aplicación bajo Xvfb con un arnés que inicia sesión con cada rol, navega por cada ruta y
captura la pantalla con `java.awt.Robot`. Problemas encontrados y corregidos:

| # | Síntoma | Causa raíz | Corrección (dónde) | Impacto |
|---|---|---|---|---|
| 4a | La tarjeta de inicio de acceso aparecía colapsada | `MarcoAcceso` fijaba `setPreferredSize(ancho, alturaActual)` en el constructor, cuando la altura aún era casi 0 | `getPreferredSize()` sobrescrito: ancho fijo y altura calculada | Las 3 pantallas de acceso basadas en el marco |
| 4b | Texto del panel de marca recortado | El motor HTML de Swing escala las longitudes CSS en px por ≈4/3 | Anchos reducidos; luego `Componentes.anchoCss()` (×0,75) centraliza la compensación en `parrafo()` | Todos los párrafos HTML con ancho fijo |
| 4c | Tarjetas del tablero y los menús estiradas verticalmente | `ViewportLayout` estira la vista a la altura del viewport cuando no es `Scrollable` | Nueva clase `PanelDesplazable implements Scrollable` (sigue el ancho, no la altura); `Componentes.desplazable` la usa | Todos los menús, formularios y tableros |
| 4d | Barras de desplazamiento de Nimbus anticuadas | Estilo por defecto del Look & Feel | Nueva clase `BarraDesplazamientoUI`; `Componentes.estilizarScroll` aplicado a tablas, áreas y paneles desplazables | Consistencia visual |
| 4e | Divisor de `JSplitPane` con el agarre de Nimbus | Estilo por defecto | `Componentes.dividir()` con `BasicSplitPaneUI` y divisor sin borde; reemplazo por expresión regular en 4 vistas | Todas las vistas maestro-detalle |
| 4f | Encabezado "Datos básicos" duplicado en las consultas | La tarjeta y `DetallesPersona.basicos` tenían cada uno un título | Se quitó la cabecera de la tarjeta en `ConsultaPersonasPanel` | Solo visual |
| 4g | Error de compilación tras 4e | El reemplazo por expresión regular introdujo `Componentes.dividir` en `VistaSeleccionDetalle` sin su import | Import agregado | Ninguno |

### Iteración 5: segunda pasada visual

| # | Síntoma | Causa raíz | Corrección | Impacto |
|---|---|---|---|---|
| 5a | Campo ID de los filtros de tickets aplastado | 9 controles en una fila de `GridBagLayout` excedían el ancho y Swing aplicaba el tamaño mínimo | `ConsultarTicketsPanel` con dos filas: ID, estado, nivel y botones arriba; rango de fechas abajo; `setMinimumSize` en el campo ID | Filtros legibles a 1366 px |
| 5b | Textos largos del detalle del ticket truncados | Dos columnas estrechas en `PanelDetalle` | Nuevo `PanelDetalle.datoAncho()`; título, sitio, acciones, comportamiento anómalo y solución ocupan todo el ancho | `DetalleTicket` |
| 5c | Barra de progreso naranja | Color fijo de Nimbus | `Componentes.barraProgreso()` con `BasicProgressBarUI` y colores del tema | `MigrarDatosPanel` |
| 5d | Pestañas con degradado azul | Estilo de Nimbus | Nueva clase `PestanasUI` (plana con subrayado) y `Componentes.pestanas()` | `GenerarChequePanel`, `DetallePersonaDialog` |
| 5e | Diálogos sin ventana propietaria cuando el padre es el `JFrame` | `SwingUtilities.getWindowAncestor(frame)` devuelve `null` si el componente ya es una ventana | `Componentes.ventanaDe()`; reemplazo en todos los diálogos y en `Mensajes` | Centrado y modalidad correctos en cualquier contexto |
| 5f | Algunas capturas de diálogos vacías | El arnés esperaba solo 500 ms | El arnés espera 1200 ms en los diálogos | Solo afecta a la herramienta |

### Iteración 6: campo del código 2FA invisible (diagnóstico en tres hipótesis)

* **Síntoma**: en `VerificacionCorreoDialog` el campo del código tenía altura 0.
* **Hipótesis 1** (descartada como causa, conservada como práctica): en X11, `setResizable(false)` después
  de `pack()` puede encoger la ventana. Se invirtió el orden en todos los diálogos. No resolvió el
  síntoma.
* **Hipótesis 2** (descartada como causa, conservada como mejora): las etiquetas HTML con ajuste de línea
  informan alturas preferidas distintas antes y después del layout. Se agregó
  `Componentes.fijarTamanoHtml()`, usada en `parrafo`, `Mensajes`, `MarcoAcceso` y `MenuOpciones`. No
  resolvió el síntoma.
* **Causa raíz** (encontrada volcando los `getBounds()` de cada componente): el texto del buzón simulado
  se asigna en `enviar()`, que se ejecuta **después** de `pack()` en el constructor. El diálogo nunca
  reservó espacio para esas dos líneas, y el `BorderLayout.CENTER` (el campo) se quedó sin altura.
* **Corrección**: `VerificacionCorreoDialog.verificar()` llama a `pack()` y `setLocationRelativeTo()`
  después del primer envío. **Impacto**: ACC-006 funciona visualmente; las mejoras de las hipótesis 1 y 2
  quedan como protección general.

### Iteración 7: datos semilla y truncamientos

* **XML vacío** en la solicitud de dominio semilla: `AlmacenDatos` creaba la solicitud sin
  `contenidoXml`. Se volvió `static` `ServicioDominios.generarXml` y se llama desde la semilla.
  **Por qué static**: llamar a un servicio de instancia dentro del constructor del singleton crearía una
  dependencia circular durante su inicialización.
* **CLI-003**: el motivo y la dirección se truncaban y ahora usan `datoAncho` con `parrafo`.

### Iteración 8: pruebas, empaquetado y documentación

* 22 pruebas funcionales iniciales, todas correctas; revisión de imports sin uso (ninguno); búsqueda de
  TODO (solo la palabra "todos"); `pom.xml`, `ejecutar.sh`, `ejecutar.bat`, `README.md`, 72 capturas,
  `CODIGO_FUENTE.md` y zip.
* Se comprobó que el zip compila desde cero en un directorio limpio.

### Iteración 9: preguntas de alcance (25/10/2026)

* **¿Cuántas vistas?** 43: 4 de acceso, 32 de la aplicación y 7 diálogos. El diálogo genérico de
  `Mensajes` y las 4 bases de `comun` no se cuentan porque son infraestructura compartida.
* **¿Todos los casos de uso tienen vista?** 35 tienen pantalla propia. Los 3 restantes son casos
  `<<include>>` del sistema, sin pantalla propia por diseño del modelo: ACC-005 (se ve como los mensajes
  de validación), DIST-006 y DIST-007 (se ven como campos de `GenerarChequePanel`). MIG-003 también es
  `<<include>>`, pero además se le hizo una pantalla propia.
* No hubo cambios de código.

### Iteración 10: auditoría de cierre (29/11/2026)

Se reconstruyó el proyecto desde el zip entregado y se auditó:

* **Integridad**: el zip compila; los 142 bloques de `CODIGO_FUENTE.md` coincidían byte a byte con los
  fuentes.
* **Consistencia cruzada** (automatizada): las 32 constantes de `Rutas` están registradas en
  `PanelAplicacion`; toda ruta que se navega (`nav.ir`, o la ruta padre de las vistas) está registrada;
  las clases que cita el README existen; los 9 valores de `Modulo` coinciden con la barra lateral.
* **Defectos encontrados y corregidos**:

| # | Defecto | Dónde | Corrección | Por qué / impacto |
|---|---|---|---|---|
| 10a | Ordenar una tabla por fecha, monto o código lo hacía alfabéticamente ("02/01/2026" quedaba antes que "31/12/2025", "$ 459.000" antes que "$ 25.000"); por estado, según el `toString()` interno de la `JLabel` | `Componentes.tabla` | Nueva clase `ComparadorCeldas`, instalada por columna en un `TableRowSorter` explícito | Corrige el ordenamiento en todas las tablas sin tocar ninguna vista |
| 10b | `Insignia` sin texto como valor | `Insignia.toString()` | Devuelve `getText()` | Ordenamiento, copia y accesibilidad coherentes |
| 10c | La lista de lotes de migración se escribe desde el hilo del `SwingWorker` mientras el EDT puede recorrerla (posible `ConcurrentModificationException`) | `AlmacenDatos.lotesMigracion` | `CopyOnWriteArrayList` | Seguridad entre hilos con escrituras poco frecuentes |
| 10d | "150000.50" se interpretaba como 15.000.050 | `FormularioCobroDialog.cargar` | Nuevo `Formatos.parsearMonto()`: acepta separador de miles, decimales con coma, punto decimal sin separador de miles y "$" | Evita cobros 100 veces mayores |

* **Herramientas reconstruidas e incorporadas al proyecto**: el arnés de capturas y las pruebas existían
  solo en un directorio temporal que se perdió al reemplazarse el entorno de trabajo. Se reconstruyeron
  como `herramientas/CapturasPantallas.java` y `herramientas/PruebasFuncionales.java`, esta última
  ampliada a **35 verificaciones** con casos para 10a–10d, el bloqueo de la cuenta y el XML semilla.
  `herramientas/verificar.sh` las orquesta.
* **Regeneración**: `README.md` (sección de verificación), `CODIGO_FUENTE.md` (ahora incluye todos los
  archivos de texto del proyecto, no solo los `.java`), las 72 capturas y el zip.
* **Resultado**: compilación sin advertencias, 35/35 pruebas correctas y 72/72 capturas.

---

## 3. Justificación de decisiones técnicas y metodológicas

### 3.1 Arquitectura de la interfaz

* **Una ventana y dos niveles de `CardLayout`.** Era un requisito explícito y además separa limpiamente
  el área pública (acceso) del área autenticada. `PanelAplicacion` se **reconstruye en cada inicio de
  sesión**, de modo que la barra lateral, las vistas registradas y el estado interno corresponden siempre
  al rol actual, sin restos de la sesión anterior. *Alternativa descartada*: un único `CardLayout` con
  todas las vistas y menús que se ocultan; obligaría a limpiar el estado a mano y facilitaría fugas de
  datos entre roles.
* **Rutas como cadenas `modulo/accion`.** `Rutas.moduloDe()` deriva el módulo del prefijo, y con eso la
  barra lateral resalta el módulo activo y la barra superior arma las migas sin tablas auxiliares.
  *Alternativa*: usar las clases como claves; se descartó porque acopla la navegación a las clases
  concretas.
* **`Vista.alMostrar()`.** Las vistas recargan los datos cada vez que se muestran, así una eliminación o
  un cobro se refleja al volver a la lista sin un bus de eventos. Coste: recargas baratas sobre datos en
  memoria.
* **Registro según el rol (RF-31) en dos capas**: `Modulo.permite(rol)` filtra la barra lateral y
  `PanelAplicacion` solo registra las rutas permitidas. Una ruta no registrada es ignorada por
  `Navegador.ir`, así que un rol no puede llegar a una vista ajena ni por código.
* **Herencia de plantillas en `vistas/comun`** (patrón *Template Method*): las bases definen el flujo del
  diagrama y las subclases aportan columnas, carga de datos y la operación concreta. Se prefirió a la
  composición pura porque los flujos son idénticos y la herencia deja visible el diagrama en un solo lugar.
* **`FormularioPerfil` con un enum `Modo`** en lugar de 6 formularios: los campos se reparten entre roles
  según las notas del modelo (ubicación y tarjeta solo para clientes, ID y área para empleados, ID para
  distribuidores, contraseña temporal al crear desde la administración).

### 3.2 Capa de servicios simulada

* **Por qué hay servicios funcionales** si se pedía la interfaz: una interfaz sin datos no permite
  verificar los flujos de los diagramas (validación, Reintentar/Salir, listas, filtros, escalado). Los
  servicios replican los nombres y responsabilidades de los servicios del modelo, así que sustituirlos
  por una persistencia real no exige cambios en la interfaz (§6).
* **`AlmacenDatos` como singleton en memoria** con datos semilla: simple, determinista y sin
  dependencias. Hace de repositorio y simula la base de datos con `verificarConexion()`.
* **Simulaciones exigidas por el modelo**:
  * Validez aleatoria de las URL en el registro y la transferencia de dominios (nota del modelo).
  * Aprobación de la franquicia: se rechaza si no hay cupo, y un 8 % de las veces al azar.
  * Correo: bandeja visible en pantalla, porque no hay servidor SMTP.
* **Tres excepciones verificadas** (`ExcepcionBaseDatos`, `ExcepcionRed`, `ExcepcionNegocio`), una por
  cada tipo de mensaje de los diagramas. Las vistas las traducen a `Mensajes.errorBaseDatos`,
  `Mensajes.errorRed` y a mensajes de error o advertencia.
* **`ResultadoValidacion` con `CodigoResultadoValidacion`**: replica las salidas del diagrama ACC-005
  (datos válidos, estructura no válida, datos ya registrados, tarjeta no válida, error de conexión).
* **Seguridad**: las contraseñas se guardan como hash SHA-256 (`Seguridad.hash`) y los códigos 2FA y
  tokens se generan con `SecureRandom`. `CampoClave.valor()` limpia el `char[]` intermedio. Es suficiente
  para la simulación; ver §6 para producción.

### 3.3 Estética y Look & Feel

* **FlatLaf opcional por reflexión** (`Class.forName("com.formdev.flatlaf.FlatLightLaf")`): el proyecto
  compila y corre sin dependencias externas, y mejora automáticamente si el jar está presente. Maven
  Central no era accesible desde el entorno de construcción, lo que confirmó el valor de este diseño.
* **Componentes pintados a mano** (`Boton`, `BordeCampo`, `PanelTarjeta`, `Insignia`, barras de
  desplazamiento, pestañas y barra de progreso): garantizan la misma apariencia con FlatLaf y con Nimbus.
  *Alternativa descartada*: depender solo de `UIManager`, que Nimbus ignora en buena parte.
* **Iconos con iniciales (`Avatar`)** en lugar de imágenes o símbolos Unicode: sin recursos binarios y sin
  depender de la cobertura de las fuentes (el problema de los glifos MICR lo confirmó).
* **Paleta**: azul institucional (`PRIMARIO #1F4E8C`), dorado de acento (`#D4952B`, referencia al oro
  muisca) y lateral azul noche. Los colores semánticos (éxito, error, advertencia, información) tienen
  variantes suaves para las insignias.

### 3.4 Datos y estructuras

* **`ModeloTabla<T>` genérico** con extractores `Function<T,Object>`: un solo modelo de tabla para más de
  20 tablas, sin subclases de `AbstractTableModel`.
* **`BigDecimal` para dinero** (precios, comisiones, cargos) con redondeo `HALF_UP`: evita los errores de
  `double` en montos.
* **`java.time`** para todas las fechas; `JSpinner` con `SpinnerDateModel`, convertido con
  `Componentes.valorFecha` y `fijarFecha`.
* **`SwingWorker`** en la migración: el trabajo largo sale del EDT y el progreso se publica con
  `publish`/`process`. `CopyOnWriteArrayList` protege la colección compartida (10c).

### 3.5 Metodología de verificación

* **Verificación visual automatizada** (Xvfb, `Robot`, 72 capturas) en lugar de confiar en que "compila":
  detectó 14 defectos visuales y de datos que el compilador no podía ver (iteraciones 4 a 7).
* **Diagnóstico por evidencia**: en el caso 2FA se descartaron dos hipótesis plausibles volcando las
  medidas reales de los componentes hasta hallar la causa (§2, iteración 6).
* **Pruebas funcionales sin interfaz** de las reglas de negocio, más la auditoría cruzada de rutas y
  referencias en el cierre.

---

## 4. Enfoques descartados y errores resueltos

| Enfoque o intento | Resultado | Causa raíz o motivo del descarte |
|---|---|---|
| Leer el `.qea` como texto por partes | Descartado de entrada | Es SQLite binario; se consultó con `sqlite3` |
| Descargar FlatLaf con Maven para compilar | Imposible en el entorno | Maven Central bloqueado por la red; se usó carga por reflexión y el `pom.xml` queda listo para entornos con red |
| Fijar el tamaño preferido de la tarjeta en el constructor (`MarcoAcceso`) | Tarjeta colapsada | La altura aún no existía; se calcula en `getPreferredSize()` |
| Anchos CSS en px "reales" en las etiquetas HTML | Texto recortado | Swing escala las longitudes CSS (≈4/3); se compensa con `anchoCss()` |
| `JScrollPane` directo sobre un `JPanel` | Contenido estirado y desbordamiento horizontal | `ViewportLayout` con vistas no `Scrollable`; se creó `PanelDesplazable` |
| Una sola fila de filtros en tickets | Campos aplastados | Ancho insuficiente a 1366 px; se pasó a dos filas |
| `getWindowAncestor(componente)` para obtener la ventana propietaria | `null` si el componente es la ventana | Se creó `Componentes.ventanaDe()` |
| Hipótesis "`setResizable` después de `pack`" para el 2FA | No era la causa | Se mantiene el orden correcto como práctica en X11 |
| Hipótesis "altura inestable de las etiquetas HTML" para el 2FA | No era la causa | Se mantiene `fijarTamanoHtml` como robustez |
| Llamar a un servicio de instancia desde el constructor de `AlmacenDatos` | Descartado | Dependencia circular durante la inicialización del singleton; se usa el método `static` `generarXml` |
| Glifos MICR (`⑈ ⑆`) en el cheque | Se veían como cuadros | Sin cobertura en las fuentes; se usa ASCII |
| `setAutoCreateRowSorter(true)` | Ordenamiento incorrecto de fechas, montos y estados | Sin comparadores, los valores se comparan como texto; se usa un `TableRowSorter` con `ComparadorCeldas` |
| Reemplazar quitando todos los puntos y cambiando la coma por punto al leer montos | "150000.50" daba 15.000.050 | Confunde el punto decimal con el separador de miles; se usa `Formatos.parsearMonto` |
| `ArrayList` para los lotes de migración | Riesgo de `ConcurrentModificationException` | Escritura desde el `SwingWorker`; se usa `CopyOnWriteArrayList` |
| Pantallas propias para ACC-005, DIST-006 y DIST-007 | No implementadas | Son `<<include>>` del sistema sin interacción propia en los diagramas; se ofreció agregarlas (§6) |

---

## 5. Consideraciones críticas, supuestos y casos borde

### 5.1 Reglas de negocio implementadas

| Regla | Dónde |
|---|---|
| Bloqueo de la cuenta tras **5** intentos fallidos; un login exitoso reinicia el contador; la recuperación desbloquea | `ServicioAutenticacion` (`MAX_INTENTOS = 5`) |
| Cuentas `INACTIVA` no pueden ingresar | `ServicioAutenticacion.iniciarSesion` |
| 2FA: código de 6 dígitos, **3 intentos**, **5 envíos** | `ServicioVerificacionCorreo` |
| Contraseña: mínimo 8 caracteres con mayúscula, minúscula, número y símbolo | `ValidadorDatos.claveSegura` |
| Identificación: CC de 6 a 10 dígitos; NIT de 9 dígitos con dígito de verificación opcional (`-d`); CE de 6 a 12 caracteres alfanuméricos | `AlmacenDatos.tiposIdentificacion` |
| Usuario: empieza con letra, de 4 a 20 caracteres (letras, números, `.` o `_`); teléfono de 7 a 13 dígitos | `ValidadorDatos` |
| Formato de ID: empleado `EMP-000`, distribuidor `DIS-000` | `ValidadorDatos` |
| Unicidad de identificación, correo, usuario, ID de empleado e ID de distribuidor | `ValidadorDatos` (fase de duplicados) |
| Tarjetas: VISA (prefijo 4; 13, 16 o 19 dígitos), MASTERCARD (51–55 y 22–27; 16), DINERS (300–305, 36, 38, 39; 14); Luhn; no vencida; CVV de 3 dígitos | `FranquiciaTarjeta`, `ValidadorDatos.validarTarjeta` |
| Clasificación: hasta 100 ventas activas = Básico 10 %; más de 100 = Premium 15 % | `CategoriaDistribuidor`, `ServicioComisiones.clasificar` |
| Comisión = suma de las ventas **activas** × porcentaje, redondeada a pesos | `ServicioComisiones.calcular` |
| No se genera un cheque con comisión 0 | `ServicioComisiones.generarCheque` |
| Planes: Plata $25.000, Oro $45.000, Platino $80.000 al mes; descuentos 0/5/10/15 % (mensual, trimestral, semestral, anual) | `AlmacenDatos.planes` y `periodos` |
| Ticket nuevo: Nivel 1, Pendiente, usuario y correo de la sesión; fecha del incidente no futura | `ServicioSoporte.generarTicket` |
| Escalado solo a un nivel superior y nunca de un ticket resuelto | `ServicioSoporte.escalar` |
| Dominios: tres URL distintas con formato válido; la primera disponible se asigna | `ServicioDominios` |
| Solo una solicitud de eliminación pendiente por cliente | `ServicioPerfiles.ordenarEliminacion` |
| Un empleado no puede eliminar su propio perfil con la sesión activa | `ServicioPerfiles.eliminarEmpleado` |

### 5.2 Matriz de acceso por rol (RF-31)

| Módulo | Admin | Cliente | Distribuidor | Empleado | RR.HH. | Soporte |
|---|:-:|:-:|:-:|:-:|:-:|:-:|
| Inicio | ✔ | ✔ | ✔ | ✔ | ✔ | ✔ |
| Gestión del Cliente | ✔ (solicitudes) | ✔ (modificar, ordenar) | | | | |
| Empleados | ✔ | | | | ✔ | |
| Distribuidores | ✔ | | | | ✔ | |
| Consultas | ✔ todo | solo sus datos de cliente | clientes, y solo sus datos de distribuidor | clientes, distribuidores y sus propios datos de empleado | todo | clientes, distribuidores y sus propios datos de empleado |
| Pagos | | | ✔ | ✔ | ✔ | ✔ |
| Dominios | | ✔ | | | | |
| Soporte | | ✔ (generar, mis tickets) | | | | ✔ (consultar, escalar, resolver) |
| Migración | ✔ | | | | | |

### 5.3 Supuestos tomados donde el modelo no era explícito

1. **Migración**: sin diagrama de actividades. Se asumió un sistema de origen a elegir, entidades a
   migrar, lectura, validación (se rechazan los registros con correo vacío), inserción y verificación por
   hash, con MIG-003 ejecutado automáticamente al final y también disponible como pantalla.
2. **CLI-003 "Cancelar"** cancela la operación del administrador; la solicitud **queda pendiente** (el
   diagrama no indica que se rechace).
3. **Consultar Empleado**: Personal RR.HH. ve a todos los empleados porque administra sus perfiles; los
   demás empleados solo ven los suyos.
4. **Pagos**: "Empleado" incluye a sus especializaciones RR.HH. y Soporte, por la generalización del
   modelo.
5. **El administrador** se modela como `Empleado` con el código `ADM-001` y sin área, para reutilizar la
   jerarquía `Persona`.
6. **Contraseña temporal** al crear empleados o distribuidores; el cambio se hace con Recuperar
   Contraseña.
7. **Distribuidor nuevo** entra como Básico; la clasificación se recalcula al calcular la comisión.

### 5.4 Manejo de excepciones y mensajes

* `ExcepcionBaseDatos` → `Mensajes.errorBaseDatos` (Aceptar). Se fuerza con `-Dchibchaweb.simularErrorBD=true`.
* `ExcepcionRed` → `Mensajes.errorRed` (Aceptar). Se fuerza con `-Dchibchaweb.simularErrorRed=true`.
* `ExcepcionNegocio` → error o advertencia con el mensaje del servicio.
* Errores de validación en los flujos de administración → `Mensajes.errorDatosReintentar`: **Reintentar**
  conserva el formulario y **Salir** vuelve al menú del módulo. En ACC-004 y CLI-002 el diagrama indica un
  error con Aceptar y así se implementó.
* Búsquedas sin resultados → `Mensajes.sinResultados` (Finalizar).
* Un fallo al notificar por correo **no** revierte la operación principal y queda en el log.

### 5.5 Casos borde cubiertos

* Lista vacía o sin selección → `PanelVacio`; los botones de acción validan la selección.
* Cliente con una solicitud pendiente → el botón Confirmar de CLI-004 queda deshabilitado.
* Ticket resuelto → Escalar y Resolver deshabilitados; ticket en nivel 3 → Escalar deshabilitado.
* Pagador sin tarjeta → error de negocio al cargar.
* Montos: `$`, separadores de miles, coma o punto decimal y texto inválido (10d).
* Cancelar la migración durante su ejecución → `tarea.cancel(true)`; el lote no se registra.
* Diálogo cuyo padre es la propia ventana → `ventanaDe()` (5e).
* Contenido dinámico después de `pack()` → hay que volver a empaquetar (lección de la iteración 6).

### 5.6 Restricciones técnicas que no deben romperse

* **Java 17 o superior**: se usan `switch` con flechas, *pattern matching* de `instanceof` y `HexFormat`.
* **Todo acceso a Swing en el EDT**: `ChibchaWebApp` usa `invokeLater`; el trabajo largo va en
  `SwingWorker`. No crear ni modificar componentes desde otros hilos.
* **Llamadas a métodos sobrescribibles desde constructores**: `VistaSeleccionDetalle` llama a
  `columnas()` y `ConsultaPersonasPanel` a `columnas()` durante la construcción. Las implementaciones
  **no deben usar campos de instancia de la subclase** (aún no están inicializados); hoy solo construyen
  `ModeloTabla` con lambdas. Por esto se excluye la advertencia `this-escape` de `-Xlint`.
* **Llamar a `setResizable(false)` antes de `pack()`** en los diálogos (X11).
* **Usar `Componentes.parrafo()` o `fijarTamanoHtml()`** para el HTML con ajuste de línea; no fijar
  anchos CSS a mano sin `anchoCss()`.
* **Agregar tablas con `Componentes.tabla()`** para heredar el estilo y el ordenamiento correcto.
* **Una ruta nueva** requiere la constante en `Rutas`, el registro en `PanelAplicacion` bajo la condición
  de rol correcta y que el prefijo coincida con un `Modulo` (o `moduloDe` lanzará
  `IllegalArgumentException`).
* **`AlmacenDatos`** no es seguro entre hilos salvo `lotesMigracion`; escribir solo desde el EDT, excepto
  la migración.

### 5.7 Dependencias y entorno

* JDK 17 o superior. Opcional: `com.formdev:flatlaf:3.5.1`.
* La construcción con Maven (`pom.xml`) **no se pudo ejecutar** en el entorno de desarrollo por falta de
  acceso a Maven Central; la compilación se verificó con `javac --release 17`. Validar `mvn package` en
  un entorno con red.
* Las capturas se generaron en Linux con Xvfb a 1366×860; las fuentes reales dependen del sistema (Segoe
  UI en Windows, la primera disponible de la lista en `Tema.elegirFamilia`).

---

## 6. Guía de continuidad y próximos pasos

### 6.1 Puntos abiertos

1. **Validar `mvn package`** con red y confirmar el jar con dependencias y FlatLaf.
2. **Persistencia real**: reemplazar `AlmacenDatos` por repositorios JDBC o JPA. Recomendación: extraer
   interfaces (`RepositorioClientes`, etc.) a partir de los métodos que ya usan los servicios e inyectarlas
   en los servicios; las vistas no cambian porque solo dependen de los servicios.
3. **Integraciones reales**: SMTP para `NotificadorCorreo`, pasarela de pagos para `ServicioPagos`
   (tokenizar la tarjeta y **no guardar el número completo ni el CVV**, como exige PCI DSS) y API del
   registrador para `ServicioDominios`.
4. **Seguridad de producción**: reemplazar SHA-256 sin sal por **bcrypt o Argon2** con sal, dar caducidad
   a los tokens de recuperación y a los códigos 2FA (hoy el texto dice "vence en 10 minutos", pero no se
   controla) y escribir un log de auditoría.
5. **Pantallas opcionales**: un simulador de comisiones (DIST-006/007) o un validador independiente
   (ACC-005), si el negocio lo requiere.
6. **Pruebas JUnit 5**: migrar `PruebasFuncionales` a `src/test/java` cuando haya Maven con red, y
   agregar pruebas de interfaz (AssertJ Swing) basadas en el recorrido de `CapturasPantallas`.

### 6.2 Mejoras recomendadas

* **Internacionalización**: mover los textos a `ResourceBundle` (hoy están en español en el código).
* **Accesibilidad**: `getAccessibleContext().setAccessibleName` en los componentes pintados a mano,
  mnemónicos (`setMnemonic`) y navegación completa con teclado en `MenuOpciones` y `BarraLateral` (hoy
  responden solo al ratón).
* **Escalado HiDPI**: probar con factores de 150 % y 200 %; los tamaños fijos (38 px de alto en los
  controles, anchos de tarjetas) pueden requerir ajustes.
* **Tema oscuro**: la paleta está centralizada en `Tema`; bastaría un segundo conjunto de constantes y
  FlatDarkLaf.
* **Rendimiento con volúmenes reales**: paginar las tablas y filtrar en el servicio y no en memoria
  (`SelectorPersonas` filtra la lista completa).
* **Progreso en vivo** de los contadores de la migración (hoy se actualizan al terminar).

### 6.3 Cómo retomar el proyecto

1. Descomprimir `chibchaweb-gui.zip` y ejecutar `herramientas/verificar.sh`: debe mostrar
   `Correctas=35 Fallidas=0` y `Capturas generadas: 72`.
2. Leer `README.md` (uso y mapa caso de uso → clase) y la §5.6 de este documento antes de modificar.
3. Para agregar una pantalla: extender `Vista` (o una base de `vistas/comun`), crear su ruta en `Rutas`,
   registrarla en `PanelAplicacion` según el rol y enlazarla desde el menú del módulo con
   `MenuOpciones.agregar`.
4. Después de cualquier cambio visual, regenerar las capturas y revisarlas; la mayoría de los defectos de
   este proyecto solo se vieron así.
