# Trazabilidad CU-PAG-002 Cargar Pago a Tarjeta de Crédito

- **Estado:** implementado; las diferencias marcadas Δ están registradas en `discrepancias.md` y las decide el equipo (v16).
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** G1–G5 ([plan](../planes/plan-cu-pag.md)). Patrón del modelo: Adapter para la franquicia (`IPasarelaPago` → `AdaptadorFranquiciaSimulada`, «AdaptadorFranquiciaSimulada»).

## Matriz

| Paso de DA-PAG-002 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 «Cargar Pago a Tarjeta de Crédito» / 3 Listado de clientes y distribuidores | `ServicioPagos.listarPagadores()`, `Pagador` (Cliente, Distribuidor) | `CargarPagoPanel` → `CargarPagoControlador.pagadores` → `ServicioCargarPago.listarPagadores` (`IRepositorioPersonas.listarPorTipo`) | `cuPag002_fp_listaClientesYDistribuidores`, `PagosDesdeLaGuiTest.cuPag002_fp_elListadoTraeClientesYDistribuidoresDePostgreSQL` | Δ AP2 (G5) |
| 4 Seleccionar / 5 Información (Cargar pago y Cancelar) / 6 «Cargar pago» / 7 Formulario de cobro / 8 Diligenciar y «Cargar» | — | `CargarPagoPanel`, `FormularioCobroDialog` (valor sugerido: cálculo de la pantalla) | `PagosDesdeLaGuiTest.cuPag002_fp_*` | ✓ |
| 9 Capturar información | `Cargo(pagador, tarjeta, cobrador, motivo, monto)`, `Cargo.validarMonto()` | `ServicioCargarPago.cargar` → `errorDeDatos` (monto, motivo y `ServicioValidarDatos.verificarTarjeta(tarjeta, null)`) | `cuPag002_fe1_montoNoValidoNoSeEnviaALaFranquicia`, `cuPag002_fe1_motivoObligatorio`, `cuPag002_fe1_tarjetaQueLaFranquiciaNoValidaNoSeCobra`, `cuPag002_fe1_unEmpleadoNoEsPagador`, `PagosDesdeLaGuiTest.cuPag002_fe1_montoNoValidoLlegaALaPantalla` | Δ AP3 (G2) |
| 10 Buscar tarjeta según ID | `Pagador.obtenerTarjetaPredeterminada()` | `ServicioCargarPago.buscarTarjeta` (la escogida en la pantalla o la predeterminada) | `cuPag002_fp_seCobraALaTarjetaEscogidaEnLaPantalla`, `cuPag002_fe1_tarjetaQueNoEsDelPagador` | Δ AP4 (G1) |
| 11 Enviar el cargo a la franquicia (simulado) | `IPasarelaPago.autorizarCargo(tarjeta, monto, referencia)` → `ResultadoTransaccion`; `TarjetaCredito.cupoDisponible` | `AdaptadorFranquiciaSimulada.autorizarCargo` (cupo y azar inyectado); el cupo de la copia de la GUI se toma de PostgreSQL al listar (`CargarPagoControlador.pagadores`) | `CargoTest.cupoDisponible_*`, `PasarelaPagoSimuladaTest.*`, `PagosDesdeLaGuiTest.cuPag002_fp_laGuiMuestraElCupoDePostgreSQL`, `PagosDesdeLaGuiTest.cuPag002_fa1_unCargoRechazadoNoTocaElCupoGuardado` | Δ AP5 (G3) |
| 12 ¿Pago aprobado? [Sí] → 13 Pago registrado (Aceptar) | `Cargo.aprobar(codigo)`, `IRepositorioCargos.guardar` | `ServicioCargarPago.enviarALaFranquicia` → `TarjetaCredito.descontarCupo` → `RepositorioCargosJpa.guardar` (cargo y cupo en una transacción) | `cuPag002_fp_pagoAprobadoQuedaRegistradoYDescuentaElCupo`, `cuPag002_fp_unDistribuidorTambienEsPagador`, `PagosDesdeLaGuiTest.cuPag002_fp_unCargoAprobadoDescuentaElCupoGuardado` | ✓ |
| 12 [No] → 14 Pago rechazado (Aceptar) | `Cargo.rechazar()` | `ServicioCargarPago.enviarALaFranquicia` | `cuPag002_fa1_pagoRechazadoPorLaFranquiciaQuedaRegistradoSinCodigo`, `PagosDesdeLaGuiTest.cuPag002_fa1_elEstadoDeLaGuiCoincideConElDePostgreSQL` | ✓ |
| 16 «Aceptar» → 17 Cerrar mensaje y mostrar menú de pagos | — | `FormularioCobroDialog` / `CargarPagoPanel` | — | ✓ |
| Evento «Error al conectar a la base de datos» → 19 | `ErrorAccesoDatos` | `ResultadoCargo.ERROR_CONEXION_BD` / `ListadoPagadores.errorConexionBd` → `ExcepcionBaseDatos` → `Mensajes.errorBaseDatos` | `cuPag002_fe2_errorAlConectarALaBaseDeDatos`, `cuPag002_fe2_elListadoInformaElErrorDeBaseDeDatos`, `cuPag002_fe2_siFallaAlGuardarElCargoNoSeInforma`, `PagosDesdeLaGuiTest.cuPag002_fe2_errorDeBaseDeDatosLlegaALaPantalla` | ✓ |
| Transición: copia de la GUI | — | `CargarPagoControlador.reflejarEnLaGui` | `PagosDesdeLaGuiTest.cuPag002_fp_elCargoQuedaEnPostgreSQLYEnElHistorialConElMismoResultado` | ✓ (G4) |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AP2 | `listarPagadores` devuelve `ResumenPersona`; aquí devuelve el nombre de usuario de cada pagador, con el que la pantalla busca su copia (los ids de la GUI no son los de PostgreSQL). | Mientras dure la transición. |
| AP3 | El cobrador del modelo es una Persona [1] (`idCobrador`); la pantalla tiene un campo de texto. Se toma la persona en sesión. El motivo obligatorio es regla de la GUI. | v16: confirmar. |
| AP4 | El modelo cobra a la tarjeta predeterminada; la pantalla deja escoger la tarjeta. | v16: `cargarPago(..., numeroTarjeta)`. |
| AP5 | La regla de aprobación de la franquicia simulada (cupo y 8 % al azar) y `descontarCupo` no están en el modelo; vienen de la GUI presentada. | v16: agregar `descontarCupo` a `TarjetaCredito`. |

## Cambios 2026-12-01 (auditoría y modelo v16)

- `TarjetaCredito.tieneCupo` se renombró a `verificarSaldo`, el nombre de la operación en el modelo de dominio.
- Ramas del DA cubiertas en `app/src/test/resources/trazabilidad/ramas-da.tsv` (`ConformidadDiagramasActividadesTest`).
