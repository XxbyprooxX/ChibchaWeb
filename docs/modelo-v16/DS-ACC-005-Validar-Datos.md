# DS-ACC-005 Validar Datos — especificación para la v16 (desde el código)

Fuente: código de la rama `claude/project-thread-6qkizx` (commit d59376c en adelante). Representa el código
literalmente (ADR-006): cada línea de vida es una clase, interfaz o Repository real; cada mensaje es una llamada real,
en orden. Escenario dibujado: **ACC-004 incluye ACC-005** al registrar un cliente (`CrearPerfilPanel.confirmar`). Los
otros CU que lo incluyen (CLI-002, EMP-002/003, DIST-002/003) entran por el mensaje 1 con su propio panel y rol.

## Líneas de vida (de izquierda a derecha)

| # | Línea de vida | Clase / interfaz | Estereotipo | Capa (ADR-005) | Existe antes del evento |
|---|---|---|---|---|---|
| 1 | crearPerfilPanel | `CrearPerfilPanel` | «boundary» | GUI | sí |
| 2 | servicio | `PuertoCrearPerfil` (implementación en `ServiciosConCasosDeUso`) | «interface» | GUI | sí |
| 3 | controlador | `ValidarDatosControlador` | «boundary» (adaptador de entrada) | GUI | sí |
| 4 | ValidacionMapper | `ValidacionMapper` | «utility» | GUI | estática |
| 5 | validarDatos | `ValidarDatos` | «control» | Capa de Servicios | sí |
| 6 | ensamblador | `EnsambladorPersona` | «control» | Capa de Servicios | sí |
| 7 | tiposIdentificacion | `IRepositorioTiposIdentificacion` | «interface» Repository | Dominio | sí |
| 8 | planes / periodos / franquicias | `IRepositorioPlanesHosting`, `IRepositorioPeriodosPago`, `IRepositorioFranquicias` | «interface» Repository | Dominio | sí |
| 9 | cliente | `Cliente` | «entity» | Dominio | nace en «create» (m. 9) |
| 10 | tarjeta | `TarjetaCredito` | «entity» | Dominio | nace en «create» (m. 15) |
| 11 | informe | `InformeEstructura` | «entity» (objeto valor) | Dominio | nace en «create» (m. 18) |
| 12 | tipo | `TipoIdentificacion` | «entity» | Dominio | sí (lo devuelve m. 7) |
| 13 | direccion | `Direccion` | «entity» (objeto valor) | Dominio | nace en «create» (m. 8) |
| 13b | cuenta | `Usuario` | «entity» | Dominio | nace en «create» (m. 8) |
| 14 | Usuario | `Usuario` | «utility» (operaciones de clase) | Dominio | estática |
| 15 | personas | `IRepositorioPersonas` | «interface» Repository | Dominio | sí |
| 16 | usuarios | `IRepositorioUsuarios` | «interface» Repository | Dominio | sí |
| 17 | verificarTarjeta | `VerificarTarjeta` | «control» | Capa de Servicios | sí |
| 18 | pasarela | `IPasarelaPago` | «interface» (Adapter: Target) | Capa de Servicios (puerto) | sí |

Las implementaciones de los Repository (`RepositorioPersonasJpa`, … o el puente `RepositoriosAlmacenGui`) y de la
pasarela (`PasarelaPagoSimulada`) no se dibujan: el DS llega hasta la interfaz del dominio, como el modelo estructural.

## Mensajes

| # | Desde → hacia | Mensaje (parámetros) : retorno | Fragmento |
|---|---|---|---|
| 1 | crearPerfilPanel → servicio | `validar(datos, Rol.CLIENTE, null) : ResultadoValidacion` | — |
| 2 | servicio → controlador | `validar(datos, rol, excluir) : ResultadoValidacion` | — |
| 3 | controlador → ValidacionMapper | `aSolicitud(datos, rol, excluir) : SolicitudValidacion` | — |
| 4 | controlador → validarDatos | `ejecutar(solicitud) : ResultadoValidacion` | `break [ErrorAccesoDatos]` (región interrumpible, ver m. 32) cubre 5–31 |
| 5 | validarDatos → ensamblador | `ensamblar(solicitud) : Candidata` | — |
| 6 | ensamblador → personas | `buscarPorId(idExistente) : Optional<Persona>` | `opt [solicitud.idExistente() presente]` (al modificar) |
| 7 | ensamblador → tiposIdentificacion | `buscarPorCodigo(codigoTipoIdentificacion) : Optional<TipoIdentificacion>` | — |
| 8 | ensamblador → cuenta : Usuario | «create» `Usuario(null, nombreUsuario)` (cuenta candidata); luego «create» `Direccion(linea, ciudad, departamento, pais, codigoPostal)` | — |
| 9 | ensamblador → cliente | «create» `Cliente(id, tipo, identificacion, nombreCompleto, correo, telefono, direccion, cuenta)` | `alt [tipo == CLIENTE]` (los otros operandos crean `Empleado`/`Distribuidor` con `IRepositorioAreasEmpleado`, `IRepositorioNivelesSoporte`, `IRepositorioCategoriasDistribuidor`) |
| 10 | ensamblador → planes | `buscarPorCodigo(codigoPlan) : Optional<PlanHosting>` | — |
| 11 | ensamblador → periodos | `buscarPorCodigo(codigoPeriodoPago) : Optional<PeriodoPago>` | — |
| 12 | ensamblador → cliente | `agregarSitio(new SitioWeb(…, plan, periodo, true))` | `opt [plan y periodo presentes]` |
| 13 | ensamblador → franquicias | `buscarPorCodigo(codigoFranquicia) : Optional<FranquiciaTarjeta>` | `opt [datos.incluyeTarjeta]` |
| 15 | ensamblador → tarjeta | «create» `TarjetaCredito(null, numero, titular, mes, anio, franquicia)` | `opt [datos.incluyeTarjeta && franquicia presente]` |
| 16 | ensamblador → cliente | `restaurarTarjeta(t.copia())` | `loop [cada tarjeta del perfil existente] ` dentro de `opt [sin tarjeta nueva y existente es Pagador]` |
| 17 | ensamblador → cliente | `agregarTarjeta(tarjeta)` | `opt [tarjeta nueva]` |
| 18 | validarDatos → informe | «create» `InformeEstructura()` | `opt [candidata.construida()]` (si no, devuelve los errores de construcción) |
| 19 | validarDatos → cliente | `verificarEstructura(informe) : boolean` (método plantilla, Template Method) | — |
| 20 | cliente → cliente | `tieneCamposObligatorios()`; `validarIdentificacion()` → **tipo**.`validarFormato(identificacion)`; `validarNombreCompleto()`; `validarFormatoCorreo()`; `validarFormatoTelefono()` — cada resultado con `informe.exigir(condición, mensaje)` | — |
| 21 | cliente → cliente | `verificarEstructuraEspecifica(informe)` (paso variable) → **direccion**.`estaCompleta()`, `validarCodigoPostal()`; `informe.exigir(...)` para dirección, sitio y tarjeta | — |
| 22 | validarDatos → Usuario | `esNombreUsuarioValido(nombreUsuario) : boolean` → `informe.exigir(…, MENSAJE_USUARIO)` | — |
| 23 | validarDatos → Usuario | `esCredencialSegura(credencial) : boolean` → `informe.exigir(…, MENSAJE_CLAVE)`; si es segura, `informe.exigir(credencial.equals(confirmacion), MENSAJE_CONFIRMACION)` | `opt [datos.incluyeCredencial]` |
| 24 | validarDatos → informe | `errores() : List<String>` | — |
| 25 | validarDatos → validarDatos | «create» `ResultadoValidacion(ESTRUCTURA_NO_VALIDA, errores unidos)` y retorno | `break [!errores.isEmpty()]` **FE-1** |
| 26 | validarDatos → personas | `existeIdentificacion(codigoTipo, identificacion) : boolean` | `opt [cambiaIdentificacion]` |
| 27 | validarDatos → personas | `existeCorreo(correo) : boolean` | `opt [cambiaCorreo]` |
| 28 | validarDatos → usuarios | `existeNombreUsuario(nombreUsuario) : boolean` | `opt [cambiaUsuario]` |
| 29 | validarDatos → validarDatos | «create» `ResultadoValidacion(DATOS_YA_REGISTRADOS, "Ya existe un perfil registrado con: …")` y retorno | `break [registrados no vacío]` **FE-2** (para EMPLEADO/DISTRIBUIDOR se añaden `existeCodigoEmpleado` / `existeCodigoDistribuidor`) |
| 30 | validarDatos → validarDatos | `verificarTarjetaNueva(candidata, datos) : ResultadoValidacion` | `opt [esCliente(solicitud) && datos.incluyeTarjeta]` («¿Es Cliente?» = Sí) |
| 30.1 | validarDatos → validarDatos | «create» `ResultadoValidacion(TARJETA_NO_VALIDA, "Seleccione la franquicia de la tarjeta (VISA, MASTERCARD o DINERS).")` | `alt [tarjetaNueva == null]` **FE-3** (D6) |
| 30.2 | validarDatos → verificarTarjeta | `ejecutar(tarjeta, codigoSeguridad) : ResultadoValidacion` | `alt [else]` |
| 30.3 | verificarTarjeta → tarjeta | `numeroSoloDigitos()`, `verificarNumeroDigitos()`, `verificarFranquicia()`, `verificarDigitoControl()`, `tieneTitular()`, `tieneMesVencimientoValido()`, `verificarVigencia(reloj.hoy())`, `verificarCodigoSeguridad(cvv)` | cada uno `break [false]` → `ResultadoValidacion(TARJETA_NO_VALIDA, mensaje)` **FE-3** |
| 30.4 | verificarTarjeta → pasarela | `validarTarjeta(tarjeta) : boolean` | `break [false]` → "La franquicia rechazó la tarjeta." **FE-3** |
| 30.5 | verificarTarjeta → validarDatos | `ResultadoValidacion.datosValidos()` | — |
| 31 | validarDatos → controlador | `ResultadoValidacion.datosValidos()` | **FP / FA-1** |
| 32 | (región) validarDatos → controlador | `catch (ErrorAccesoDatos e)` → `ResultadoValidacion(ERROR_CONEXION_BD, e.getMessage())` | **FE-4**, lanzado por cualquier Repository de 6–28 |
| 33 | controlador → ValidacionMapper | `aPantalla(resultado) : ResultadoValidacion` (de la GUI) | — |
| 34 | controlador → servicio → crearPerfilPanel | retorno `r : ResultadoValidacion` | — |

## Diagrama (Mermaid, guía para dibujarlo en EA)

```mermaid
sequenceDiagram
    participant P as crearPerfilPanel : CrearPerfilPanel
    participant S as servicio : PuertoCrearPerfil
    participant C as controlador : ValidarDatosControlador
    participant V as validarDatos : ValidarDatos
    participant E as ensamblador : EnsambladorPersona
    participant RP as personas : IRepositorioPersonas
    participant RU as usuarios : IRepositorioUsuarios
    participant CL as cliente : Cliente
    participant VT as verificarTarjeta : VerificarTarjeta
    participant PG as pasarela : IPasarelaPago
    P->>S: validar(datos, Rol.CLIENTE, null)
    S->>C: validar(datos, rol, excluir)
    C->>C: ValidacionMapper.aSolicitud(datos, rol, excluir)
    C->>V: ejecutar(solicitud)
    V->>E: ensamblar(solicitud)
    E->>CL: «create» Cliente(...), agregarSitio, agregarTarjeta
    E-->>V: candidata
    V->>CL: verificarEstructura(informe)
    alt errores de estructura
        V-->>C: ResultadoValidacion(ESTRUCTURA_NO_VALIDA)
    else
        V->>RP: existeIdentificacion / existeCorreo
        V->>RU: existeNombreUsuario
        alt registrados
            V-->>C: ResultadoValidacion(DATOS_YA_REGISTRADOS)
        else es Cliente y trae tarjeta
            V->>VT: ejecutar(tarjeta, cvv)
            VT->>PG: validarTarjeta(tarjeta)
            VT-->>V: resultado
            V-->>C: resultado (TARJETA_NO_VALIDA o DATOS_VALIDOS)
        end
    end
    C-->>S: ValidacionMapper.aPantalla(resultado)
    S-->>P: r
```
