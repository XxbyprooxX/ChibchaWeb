# Plan CU-ACC-001 Cargar Interfaz

- **Estado:** S1 = a y S2 = a, decididas por recomendación (el usuario pidió avanzar sin esperar); implementado (matriz en `docs/trazabilidad/CU-ACC-001.md`).
- **Orden:** último CU de acceso en `docs/plan-migracion-gui.md` (después de ACC-002, ACC-006, ACC-004 y ACC-003).
- **Trazabilidad:** ACC-001 **no tiene DS** (decisión del profesor). Su cadena es **CU → DA → modelo de dominio → código → test** (ADR-006).
- **Paquetes:** ADR-007 (`vista` → `controlador` → `modelo.servicios` → `modelo.dominio` ← `modelo.persistencia`).

## 1. Qué dice el modelo

**CU-ACC-001** (actores Cliente y Usuario, RF-31). Lo extienden ACC-002, ACC-003 y ACC-004. No tiene descripción,
escenarios ni pre/postcondiciones en EA (ya registrado en `discrepancias.md`).

**DA-ACC-001** es lineal, sin decisiones ni eventos de error:

1. (Actor) Abre la aplicación.
2. (Sistema) Carga interfaz de arranque.
3. (Sistema) **Cargar Datos Iniciales De Empresa.**
4. (Sistema) Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar Contraseña.

**Modelo de dominio (v15):** `ParametroSistema` es el «catálogo clave-valor con los datos iniciales de la empresa y
los umbrales operativos». Su origen es justo este paso de ACC-001. Se lee con `IRepositorioParametros` y
`comoEntero()`. `ModuloSistema` y `Rol.obtenerModulosHabilitados()` (RF-31) ya los usa ACC-002 al entrar.

**Qué hay hoy en el código:** al arrancar, `App` siembra PostgreSQL con `DatosInicialesDesdeGui` (transición), y
`VentanaPrincipal` muestra `InicioAccesoPanel` con las tres opciones. Falta el paso 3 como caso de uso real: nada
en la Capa de Servicios carga ni comprueba los datos de la empresa antes de mostrar las opciones.

## 2. Decisiones que necesito

| # | Hueco | Opciones | Recomendación |
|---|---|---|---|
| S1 | **Qué hace «Cargar Datos Iniciales De Empresa».** | **(a)** Un interactor `CargarInterfaz` en la Capa de Servicios lee de PostgreSQL, por `IRepositorioParametros`, los parámetros que usan los CU de acceso (`MAX_INTENTOS_SESION`, `MAX_ENVIOS_CODIGO`, `MAX_INTENTOS_CODIGO`, `VIGENCIA_TOKEN_MINUTOS`, `ROL_CLIENTE`) y comprueba que sean válidos. Solo entonces se muestran las opciones de acceso. La siembra (`DatosInicialesDesdeGui`) se queda como está, en la transición. **(b)** Además, pasar la siembra de datos a la Capa de Servicios con Repository. Son bastantes más archivos y no lo pide el DA. | **(a)**. Es lo que dice el DA y el dominio (`ParametroSistema`), con pocos cambios. La siembra es de la transición y se retira con ella. |
| S2 | **Error al arrancar.** El DA no tiene eventos de error, pero sin PostgreSQL o con parámetros faltantes la app no puede seguir. | **(a)** Mantener lo que hace hoy la app: mensaje «No fue posible establecer conexión con la base de datos» (o «datos iniciales incompletos») y cierre. Se registra como rama nueva para el DA v16. **(b)** Solo lo del DA, sin rama de error: si falla, la app se cae sin mensaje. | **(a)**. Es igual que el evento «Error al conectar a la base de datos» de ACC-002 a ACC-006, y no deja al usuario con una ventana vacía. |

## 3. Decisiones que tomo salvo que digas otra cosa

- Las tres opciones de acceso son las del DA y no cambian: la pantalla se queda igual.
- La tarjeta de «Cuentas de demostración» de `InicioAccesoPanel` lee la GUI simulada; se deja como está (es de la demo, no del CU).
- Un parámetro que no es un entero válido cuenta como «datos iniciales incompletos» (igual que en ACC-002).

## 4. Archivos (con S1 = a, S2 = a)

| Capa | Cambio |
|---|---|
| modelo.dominio | sin cambios (`ParametroSistema`, `IRepositorioParametros` ya existen) |
| modelo.servicios | `CargarInterfaz` (interactor) y su DTO de resultado (`ResultadoCargaInterfaz`) |
| controlador | `CargarInterfazControlador` (implementa un puerto nuevo `PuertoCargarInterfaz`); `ServiciosPresentacion`, `ServiciosConCasosDeUso` y `ServiciosSimulados` lo exponen |
| vista | `VentanaPrincipal`: pide la carga antes de mostrar `InicioAccesoPanel`; si falla, muestra el mensaje y cierra |
| App | composición |
| tests | `CuAcc001CargarInterfazTest` (aceptación) y `CargarInterfazDesdeLaGuiTest` (integración con PostgreSQL) |
| docs | `docs/trazabilidad/CU-ACC-001.md`, `trazabilidad.md`, `discrepancias.md` |

## 5. Pruebas (una por rama)

| Flujo | Prueba | Qué comprueba |
|---|---|---|
| FP | `cuAcc001_fp_conLosDatosDeLaEmpresaSeMuestranLasOpcionesDeAcceso` | Se leen los parámetros y se devuelven las tres opciones de acceso |
| FE-1 | `cuAcc001_fe1_faltanDatosInicialesDeLaEmpresa` | Un parámetro ausente o no numérico (solo con S2 = a) |
| FE-2 | `cuAcc001_fe2_errorAlConectarALaBaseDeDatos` | `ErrorAccesoDatos` → mensaje de error de base de datos (solo con S2 = a) |
