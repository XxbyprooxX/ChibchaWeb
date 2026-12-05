# Trazabilidad CU-ACC-001 Cargar Interfaz

- **Estado:** implementado.
- **Cadena:** CU → DA → DS → código → test (ADR-006). Desde el 2026-12-02 ACC-001 tiene DS: es el diagrama base
  «Iniciar aplicación» donde se ejemplifican los widgets que reutilizan los demás DS (decisión del usuario; el profesor
  había fijado DS solo para ACC-002, 004, 005 y 006).
- **Decisiones (2026-11-30):** S1 = a y S2 = a, tomadas por recomendación a pedido del usuario ([plan](../planes/plan-cu-acc-001.md)).

## Matriz

| Paso de DA-ACC-001 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Abre la aplicación | — | `App.main` | (arranque) | ✓ |
| 3 Carga interfaz de arranque | — | `App.componerServicios` → `new VentanaPrincipal(servicios)` (paneles de acceso) | `AppConPostgreSQLTest.*` | ✓ |
| 4 Cargar Datos Iniciales De Empresa | `ParametroSistema` (catálogo de datos iniciales de la empresa), `ParametroSistema.comoEntero()`, `IRepositorioParametros.buscarPorCodigo`, `Rol` | `VentanaPrincipal.cargarInterfaz` → `PuertoCargarInterfaz.cargarInterfaz` → `CargarInterfazControlador.cargarInterfaz` → `ServicioCargarInterfaz.cargarInterfaz` → `cargarDatosInicialesDeEmpresa` → `LectorParametros.entero/texto` (umbrales > 0) → `RepositorioParametrosJpa.buscarPorCodigo`; `IRepositorioRoles.buscarPorCodigo(ROL_CLIENTE)` | `cuAcc001_fp_conLosDatosDeLaEmpresaSeMuestranLasOpcionesDeAcceso`, `CargarInterfazDesdeLaGuiTest.cuAcc001_fp_*` | ✓ |
| 5 Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar Contraseña | puntos de extensión de ACC-002, ACC-004 y ACC-003 | `ResultadoCargaInterfaz.cargada()` → `VentanaPrincipal.cargarInterfaz` devuelve `true` → `App.main` → `ventana.setVisible(true)` con `InicioAccesoPanel` (las tres opciones) | `cuAcc001_fp_*` | ✓ |
| (sin nodo) Faltan datos iniciales o no son válidos | `CatalogoIncompleto` | `ServicioCargarInterfaz.cargarInterfaz` (catch) → `DATOS_INICIALES_INCOMPLETOS` → `ExcepcionNegocio` → `Mensajes.error` y cierre | `cuAcc001_fe1_*` (falta, no numérico, umbral en cero, rol inexistente), `CargarInterfazDesdeLaGuiTest.cuAcc001_fe1_*` | Δ J1 (S2 = a) |
| (sin nodo) Error al conectar a la base de datos | `ErrorAccesoDatos` | `ServicioCargarInterfaz.cargarInterfaz` (catch) → `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` → `Mensajes.errorBaseDatos` y cierre | `cuAcc001_fe2_*`, `CargarInterfazDesdeLaGuiTest.cuAcc001_fe2_*` | Δ J1 (S2 = a) |

## DS-ACC-001 ↔ código

DS-ACC-001 está en el .qea v16 (paquete `Modelado Dinamico/Diagramas de Secuencia/ACC-001 Cargar Interfaz`) y en
texto en [`docs/modelo-v16/modelo/secuencia/DS-ACC-001-cargar-interfaz.md`](../modelo-v16/modelo/secuencia/DS-ACC-001-cargar-interfaz.md).
Lo genera `scripts/generar_ds_v16.py` (contenido en `scripts/ds_acc_001.py`, tomado del código línea por línea).

Desde el 2026-12-03 DS-ACC-001 es **un solo diagrama** (UML 2.x, sin diagramas de detalle): el cuerpo de
`App.componerServicios` y de los constructores de las pantallas de acceso se dibuja en el punto del código en que se
ejecuta. Los `try` van en su propio marco y sus `catch` en un `opt` (uno) o un `alt` (varios). El único `ref` lleva a
DS-ACC-002 con gates.

| Paso de DA-ACC-001 | Parte de DS-ACC-001 | Código |
|---|---|---|
| 2 Abre la aplicación | `main(args)`, `instalar()` | `App.main` |
| (composition root) | marco `try`: `componerServicios()` y los «create» de los Repository, casos de uso y controladores | `App.componerServicios` |
| 11 Error al conectar a la base de datos (al componer) | `alt [catch (PersistenceException \| ErrorAccesoDatos e)] / [catch (RuntimeException e)]` | `App.main` (catch) |
| 3 Carga interfaz de arranque | `invokeLater`, «create» `VentanaPrincipal`, `JPanel`, `PanelAcceso` y, en el mismo diagrama, las cuatro pantallas de acceso con sus widgets; `mostrarAcceso()` (`alt [Sesion.activa()]` con `ref` DS-ACC-002) | `VentanaPrincipal(servicios)`, `PanelAcceso(...)`, `InicioAccesoPanel`, `IniciarSesionPanel`, `CrearPerfilPanel`, `RecuperarContrasenaPanel` |
| 4 Cargar Datos Iniciales De Empresa / 5 ¿Datos iniciales completos? | marco `try` de `cargarInterfaz()` → `ejecutar()` (marco `try` con `alt` de dos `catch`) → `cargarDatosInicialesDeEmpresa()` (`loop`, `alt`, `try` de `comoEntero` con `opt [catch (NumberFormatException e)]`) | `VentanaPrincipal.cargarInterfaz`, `CargarInterfazControlador`, `CargarInterfaz`, `LectorParametros`, `ParametroSistema.comoEntero` |
| 7 / 10 Mostrar mensaje y cerrar | `alt` con los tres `catch` de `cargarInterfaz()`, `exit(1)` | `VentanaPrincipal.cargarInterfaz`, `App.main` |
| 6 Mostrar opciones de acceso | `setVisible(true)` | `App.main` |

## Diferencias DA / modelo ↔ código

| ID | Diferencia | Salida |
|---|---|---|
| J1 | DA-ACC-001 no tiene eventos de error. El código interrumpe la carga si no hay conexión o faltan datos iniciales, muestra el mensaje y cierra la app. | Decisión S2 = a. v16: región interrumpible con «Error al conectar a la base de datos» y decisión «¿Datos iniciales completos?» en el DA. |
| J3 | El código atrapa `RuntimeException` en `App.main` y en `VentanaPrincipal.cargarInterfaz`; el DA no tiene esas ramas. | Se dibujan en DS-ACC-001 (decisión del usuario, 2026-12-02). El DA lo decide el equipo (`discrepancias.md`). |
| J2 | El DA no dice qué son los «datos iniciales de la empresa». Se toman los parámetros de `ParametroSistema` que usan los CU de acceso (`MAX_INTENTOS_SESION`, `MAX_ENVIOS_CODIGO`, `MAX_INTENTOS_CODIGO`, `VIGENCIA_TOKEN_MINUTOS`, `ROL_CLIENTE`). La siembra de la base (`DatosInicialesDesdeGui`) es de la transición. | Decisión S1 = a. Confirmar con el equipo la lista de parámetros. |

## Sin prueba automática

- `VentanaPrincipal.cargarInterfaz` muestra el diálogo (`Mensajes`) y devuelve `false`; `App.main` cierra la app. Los diálogos son modales y no se prueban en el build; la rama de servicio y controlador sí está probada.
