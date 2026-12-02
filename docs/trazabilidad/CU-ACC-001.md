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
| 4 Cargar Datos Iniciales De Empresa | `ParametroSistema` (catálogo de datos iniciales de la empresa), `ParametroSistema.comoEntero()`, `IRepositorioParametros.buscarPorCodigo`, `Rol` | `VentanaPrincipal.cargarInterfaz` → `PuertoCargarInterfaz.cargarInterfaz` → `CargarInterfazControlador.cargarInterfaz` → `CargarInterfaz.ejecutar` → `cargarDatosInicialesDeEmpresa` → `LectorParametros.entero/texto` (umbrales > 0) → `RepositorioParametrosJpa.buscarPorCodigo`; `IRepositorioRoles.buscarPorCodigo(ROL_CLIENTE)` | `cuAcc001_fp_conLosDatosDeLaEmpresaSeMuestranLasOpcionesDeAcceso`, `CargarInterfazDesdeLaGuiTest.cuAcc001_fp_*` | ✓ |
| 5 Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar Contraseña | puntos de extensión de ACC-002, ACC-004 y ACC-003 | `ResultadoCargaInterfaz.cargada()` → `VentanaPrincipal.cargarInterfaz` devuelve `true` → `App.main` → `ventana.setVisible(true)` con `InicioAccesoPanel` (las tres opciones) | `cuAcc001_fp_*` | ✓ |
| (sin nodo) Faltan datos iniciales o no son válidos | `CatalogoIncompleto` | `CargarInterfaz.ejecutar` (catch) → `DATOS_INICIALES_INCOMPLETOS` → `ExcepcionNegocio` → `Mensajes.error` y cierre | `cuAcc001_fe1_*` (falta, no numérico, umbral en cero, rol inexistente), `CargarInterfazDesdeLaGuiTest.cuAcc001_fe1_*` | Δ J1 (S2 = a) |
| (sin nodo) Error al conectar a la base de datos | `ErrorAccesoDatos` | `CargarInterfaz.ejecutar` (catch) → `ERROR_CONEXION_BD` → `ExcepcionBaseDatos` → `Mensajes.errorBaseDatos` y cierre | `cuAcc001_fe2_*`, `CargarInterfazDesdeLaGuiTest.cuAcc001_fe2_*` | Δ J1 (S2 = a) |

## DS-ACC-001 ↔ código

DS-ACC-001 está en el .qea v16 (paquete `Modelado Dinamico/Diagramas de Secuencia/ACC-001 Cargar Interfaz`) y en
texto en [`docs/modelo-v16/modelo/secuencia/DS-ACC-001-cargar-interfaz.md`](../modelo-v16/modelo/secuencia/DS-ACC-001-cargar-interfaz.md).
Lo genera `scripts/generar_ds_v16.py` (contenido en `scripts/ds_acc_001.py`, tomado del código línea por línea).

| Paso de DA-ACC-001 | Mensajes de DS-ACC-001 | Código | Diagrama de detalle (`ref`) |
|---|---|---|---|
| 2 Abre la aplicación | 1 `main(args)`, 2 `instalar()` | `App.main` | — |
| (composition root) | 3–11 `componerServicios()`, «create» de los repositorios, `CargarInterfaz`, `CargarInterfazControlador` y `ServiciosConCasosDeUso` | `App.componerServicios` | — |
| 11 Error al conectar a la base de datos (al componer) | 12–13 `break [catch (PersistenceException \| ErrorAccesoDatos e)]` | `App.main` (catch) | — |
| 3 Carga interfaz de arranque | 19–33 `invokeLater`, «create» `VentanaPrincipal`, `JPanel`, `PanelAcceso`, `mostrarAcceso()` | `VentanaPrincipal(servicios)` | ACC-001.1 PanelAcceso → ACC-001.2…5 (InicioAccesoPanel, IniciarSesionPanel, CrearPerfilPanel, RecuperarContrasenaPanel) |
| 4 Cargar Datos Iniciales De Empresa / 5 ¿Datos iniciales completos? | 34–84 `cargarInterfaz()` → `ejecutar()` → `cargarDatosInicialesDeEmpresa()` (`loop`, `alt`) | `VentanaPrincipal.cargarInterfaz`, `CargarInterfazControlador`, `CargarInterfaz`, `LectorParametros` | — |
| 7 / 10 Mostrar mensaje y cerrar | 76–83, 85 `Mensajes.error*`, `exit(1)` | `VentanaPrincipal.cargarInterfaz`, `App.main` | — |
| 6 Mostrar opciones de acceso | 86 `setVisible(true)` | `App.main` | — |

## Diferencias DA / modelo ↔ código

| ID | Diferencia | Salida |
|---|---|---|
| J1 | DA-ACC-001 no tiene eventos de error. El código interrumpe la carga si no hay conexión o faltan datos iniciales, muestra el mensaje y cierra la app. | Decisión S2 = a. v16: región interrumpible con «Error al conectar a la base de datos» y decisión «¿Datos iniciales completos?» en el DA. |
| J3 | El código atrapa `RuntimeException` en `App.main` y en `VentanaPrincipal.cargarInterfaz`; el DA no tiene esas ramas. | Se dibujan en DS-ACC-001 (decisión del usuario, 2026-12-02). El DA lo decide el equipo (`discrepancias.md`). |
| J2 | El DA no dice qué son los «datos iniciales de la empresa». Se toman los parámetros de `ParametroSistema` que usan los CU de acceso (`MAX_INTENTOS_SESION`, `MAX_ENVIOS_CODIGO`, `MAX_INTENTOS_CODIGO`, `VIGENCIA_TOKEN_MINUTOS`, `ROL_CLIENTE`). La siembra de la base (`DatosInicialesDesdeGui`) es de la transición. | Decisión S1 = a. Confirmar con el equipo la lista de parámetros. |

## Sin prueba automática

- `VentanaPrincipal.cargarInterfaz` muestra el diálogo (`Mensajes`) y devuelve `false`; `App.main` cierra la app. Los diálogos son modales y no se prueban en el build; la rama de servicio y controlador sí está probada.
