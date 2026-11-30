# Plan CU-ACC-005 Validar Datos

**Estado:** aprobado el 2026-11-30 con las 3 propuestas e implementado (ver §7). Corregido según ADR-005: la Persona la construye la Capa de Servicios, no la GUI.

## 1. Qué se construye (resumen)

ACC-005 es un CU incluido por ACC-004, CLI-002, EMP-002, EMP-003, DIST-002 y DIST-003 (RF-04). Recibe los
datos de un formulario de perfil y **devuelve un `ResultadoValidacion`** con su código; no lanza excepciones de
negocio. Según el modelo v15:

1. **Estructura:** la verifica el propio dominio con el método plantilla `Persona.verificarEstructura()`
   (Template Method): campos obligatorios → identificación (`TipoIdentificacion.validarFormato`) → correo →
   teléfono → `verificarEstructuraEspecifica()`, que cada subtipo implementa (Cliente: dirección completa y código
   postal, tarjeta y sitio web; Empleado: código, área y nivel solo si es de soporte; Distribuidor: código).
2. **No registrado:** `ValidadorPerfil.verificarNoRegistrado()` consulta `IRepositorioPersonas.existeIdentificacion /
   existeCorreo` e `IRepositorioUsuarios.existeNombreUsuario`, excluyendo la propia persona al modificar.
3. **Tarjeta:** `ServicioVerificacionTarjeta.verificarTarjeta()` orquesta las verificaciones atómicas de
   `TarjetaCredito` (dígitos, franquicia, Luhn, CVV, vigencia) y la validación ante la franquicia por `IPasarelaPago`
   (Adapter, simulada).
4. **Error de base de datos:** si un repositorio falla, el resultado es `ERROR_CONEXION_BD` (evento de interrupción).

## 2. Flujos derivados de DA-ACC-005 (ADR-004)

| ID | Rama del DA | Resultado |
|---|---|---|
| CU-ACC-005/FP | estructura válida → no registrado → es Cliente → tarjeta válida | `DATOS_VALIDOS` |
| CU-ACC-005/FA-1 | estructura válida → no registrado → no es Cliente (empleado o distribuidor) | `DATOS_VALIDOS` sin verificar tarjeta |
| CU-ACC-005/FE-1 | ¿Estructura válida? = No | `ESTRUCTURA_NO_VALIDA` |
| CU-ACC-005/FE-2 | ¿Datos ya registrados? = Sí | `DATOS_YA_REGISTRADOS` |
| CU-ACC-005/FE-3 | ¿Tarjeta válida? = No | `TARJETA_NO_VALIDA` |
| CU-ACC-005/FE-4 | evento "Error al conectar a la base de datos" | `ERROR_CONEXION_BD` |

## 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`)

1. **Persistencia durante la transición.** ACC-005 solo *lee* (existe identificación/correo/usuario), pero ACC-004,
   EMP-002 y DIST-002 todavía *guardan* en el almacén en memoria de la GUI. Si ACC-005 consultara PostgreSQL ya,
   no vería los perfiles recién creados y dejaría pasar duplicados.
   **Propuesta:** implementar los repositorios JPA con sus pruebas de integración contra `chibchaweb-db`, pero que
   `App` conecte de momento un adaptador sobre el almacén en memoria; se cambia a JPA cuando migren los CU que
   guardan perfiles (un cambio de una línea en el composition root).
2. **¿Cuándo se verifica la tarjeta?** El DA dice "¿Es Cliente?"; `IValidadorPerfil` dice "si los datos traen
   tarjeta". **Propuesta:** seguir el DA (es Cliente → se verifica la tarjeta), que coincide con el formulario.
3. **Reglas exactas y contraseña.** El modelo estructural dice "verifica la estructura del correo/teléfono" sin el
   detalle; el detalle (patrones, longitudes, mensajes, contraseña segura y su confirmación) solo está en
   DS-ACC-005, que salió del código de la GUI. `DatosPerfil` del modelo no tiene `confirmacionCredencial`.
   **Propuesta:** tomar las reglas y los mensajes de DS-ACC-005 (así la GUI muestra los mismos textos), y validar
   contraseña segura + confirmación como parte de la estructura, agregando `confirmacionCredencial` al DTO.

## 4. Archivos por capa

**domain** (`@trace dominio:<Clase>`, sin JPA):
- `entities/`: `EntidadBase`, `Persona` (abstracta, método plantilla final), `Pagador` (abstracta), `Cliente`,
  `Empleado`, `Distribuidor`, `TarjetaCredito`, `SitioWeb`; catálogos `TipoIdentificacion`, `FranquiciaTarjeta`,
  `AreaEmpleado`, `NivelSoporte`, `CategoriaDistribuidor`, `PlanHosting`, `PeriodoPago` (solo los atributos y
  operaciones que usa ACC-005; el resto llega con su CU).
- `valueobjects/`: `Direccion`.
- `repositories/`: `IRepositorioPersonas` (existeIdentificacion, existeCorreo), `IRepositorioUsuarios` (existeNombreUsuario).
- `exceptions/`: `ErrorAccesoDatos` (lo traduce el validador a `ERROR_CONEXION_BD`).

**application** (`@trace CU-ACC-005 DS-ACC-005 DA-ACC-005`):
- `usecases/ValidarDatos` (interactor, `ejecutar(persona, datos)`; equivale a `ValidadorPerfil` del modelo, que
  realiza `IValidadorPerfil`).
- `usecases/VerificarTarjeta` (`ServicioVerificacionTarjeta` del modelo; también lo usará PAG-002).
- `dto/`: `DatosPerfil`, `ResultadoValidacion`, `CodigoResultadoValidacion`.
- `ports/`: `IPasarelaPago` (validarTarjeta), `Reloj` (fecha actual para la vigencia; inyectado).

**infrastructure**:
- `external/PasarelaPagoSimulada` (Adapter de `IPasarelaPago`).
- `persistence/`: entidades JPA de persona/usuario/catálogos + `RepositorioPersonasJpa`, `RepositorioUsuariosJpa`,
  `persistence.xml` con la conexión a `chibchaweb-db` (usuario y clave por variables de entorno, con los valores de
  desarrollo por defecto).

**presentation**:
- `mappers/DatosPerfilMapper` (GUI → DTO de aplicación y Persona del subtipo según el rol).
- `controllers/ValidarDatosAdaptador` implementa `PuertoValidarDatos` llamando al interactor.
- Transición: `simulado/RepositoriosEnMemoria` (adaptador de los dos repositorios sobre `AlmacenDatos`, decisión 1).
- `ServiciosSimulados.validarDatos()` y el `validar()` de `ServicioPerfiles` pasan a usar el adaptador.

## 5. Tests

- `acceptance/CuAcc005ValidarDatosTest`: `cuAcc005_fp_clienteConDatosYTarjetaValidos`,
  `cuAcc005_fa1_empleadoValidoNoVerificaTarjeta`, `cuAcc005_fa1_distribuidorValidoNoVerificaTarjeta`,
  `cuAcc005_fe1_estructuraNoValida`, `cuAcc005_fe2_datosYaRegistrados` (identificación, correo y usuario, y que
  al modificar no se cuente a sí misma), `cuAcc005_fe3_tarjetaNoValida`, `cuAcc005_fe4_errorConexionBaseDatos`.
  Usan dobles en memoria de los repositorios, de la pasarela y del reloj.
- `unit/domain`: método plantilla (orden de pasos y que es final), contrato LSP de `Persona` ejecutado contra
  Cliente, Empleado y Distribuidor; `TarjetaCredito` (dígitos, prefijo, Luhn, CVV, vigencia); `Direccion`;
  `TipoIdentificacion.validarFormato`; `FranquiciaTarjeta`.
- `unit/application`: `VerificarTarjeta` (orden de verificaciones y rechazo de la pasarela).
- `integration`: repositorios JPA contra PostgreSQL (`existeIdentificacion`, `existeCorreo`, `existeNombreUsuario`).
- Red de seguridad: `PruebasFuncionalesTest` y las capturas de ACC-004, CLI-002, EMP-002/003 y DIST-002/003.

## 6. Dependencias

No se agregan librerías: Hibernate y el driver de PostgreSQL ya están (ADR-001). Las pruebas de integración
usan el contenedor `chibchaweb-db` y se saltan con un mensaje claro si no está arriba (`Assumptions`), para que
`gradlew build` siga funcionando sin Docker.

## 7. Resultado

- 45 pruebas en verde: 11 de aceptación, 21 unitarias, 10 de integración (6 por el camino de la GUI y 4 JPA contra
  PostgreSQL), 2 de arquitectura y la red de seguridad de la GUI.
- Cadena en la app: pantalla → `ValidarDatosControlador` → `ValidarDatos` → dominio → Repository
  (`RepositoriosAlmacenGui` mientras migran los CU que guardan perfiles; los JPA ya están probados).
- Capturas: mismos mensajes que antes; cambia solo el orden de algunos (registrado en discrepancias.md).
- Pendiente para "hecho": cobertura con JaCoCo y lint (CLAUDE.md §8, requieren aprobación) y pasar la app a JPA.
