# Plan CU-PAG-001 y CU-PAG-002 Pagos y Facturación

- **Estado:** decisiones G1–G5 tomadas por recomendación el 2026-12-01 (el usuario pidió avanzar sin esperar).
- **Trazabilidad:** sin DS. La cadena es **CU → DA → modelo de dominio → código → test** (ADR-006).

## 1. Qué dice el modelo

| CU | DA | Modelo v15 |
|---|---|---|
| PAG-001 Gestionar Pagos y Facturación | «Gestionar Pagos y Facturación» → opción Cargar Pago a Tarjeta de Crédito | — (menú) |
| PAG-002 Cargar Pago a Tarjeta de Crédito | 1. Listado de clientes y distribuidores (Seleccionar). <br>2. Datos de la persona (Cargar pago y Cancelar). <br>3. Formulario de cobro (Cargar y Cancelar). <br>4. Capturar información. <br>5. Buscar tarjeta según ID. <br>6. Enviar el cargo a la franquicia (simulado). <br>7. **¿Pago aprobado?** Sí: pago registrado; No: pago rechazado. <br>Evento de error: base de datos. | `ServicioPagos.listarPagadores()` → `repositorioPersonas.buscarPagadores()` → `ResumenPersona`. <br>`ServicioPagos.cargarPago(idPagador, idCobrador, motivo, monto)`: `buscarPorId(idPagador)`, `buscarPorId(idCobrador)`, `Pagador.obtenerTarjetaPredeterminada()`, `crear Cargo(pagador, tarjeta, cobrador, motivo, monto)`, `Cargo.validarMonto()`, `servicioTarjetas.verificarTarjeta(tarjeta, null, monto)`, `pasarela.autorizarCargo(tarjeta, monto, referencia)` → `aprobar(codigo)` / `rechazar()`, `repositorioCargos.guardar(cargo)`. |

Entidades: `Cargo` (pagador [1], tarjeta [1], cobrador Persona [1]), `EstadoCargo`, `Pagador`, `TarjetaCredito.cupoDisponible`. Adapter: `IPasarelaPago.autorizarCargo` ← `AdaptadorFranquiciaSimulada`.

## 2. Decisiones (tomadas por recomendación)

| # | Hueco | Decisión |
|---|---|---|
| G1 | **Tarjeta.** El modelo cobra a la tarjeta predeterminada; la GUI presentada deja escoger entre las tarjetas del pagador («Buscar tarjeta según ID»). | Se respeta la pantalla: el servicio recibe el número de la tarjeta escogida y la busca entre las del pagador; sin número usa la predeterminada. Δ para la v16. |
| G2 | **Cobrador.** El modelo pide una Persona [1]; la GUI tiene un campo de texto con el nombre de quien está en sesión. | El cobrador es la persona en sesión (por su nombre de usuario). El campo de la pantalla sigue mostrando su nombre. Δ para la v16. |
| G3 | **Franquicia simulada.** El modelo tiene `TarjetaCredito.cupoDisponible` y un Adapter, pero no la regla de aprobación. | La de la GUI presentada: se rechaza si no hay cupo o al azar (8 %), con azar inyectado. Un cargo aprobado descuenta el cupo (`descontarCupo`, Δ) y se guarda con el cargo en una transacción. Las tarjetas sin cupo guardado empiezan con el de la GUI (5 000 000). |
| G4 | **Transición.** El historial de cobros (pantalla fuera de los CU del contrato) lee la memoria de la GUI. | El cargo va a PostgreSQL (`cargo`) y se refleja en la copia de la GUI, como en los demás módulos. |
| G5 | **Listado de pagadores.** | `listarPagadores` lee PostgreSQL; el controlador devuelve los objetos de la GUI por nombre de usuario (como CONS, R2). |

## 3. Archivos

| Capa | Cambio |
|---|---|
| modelo.dominio | `Cargo`, `EstadoCargo`; `TarjetaCredito.cupoDisponible`; `IRepositorioCargos` |
| modelo.servicios | `CargarPago` y `ListarPagadores` (interactores); `IPasarelaPago.autorizarCargo` + `ResultadoTransaccion`; DTO de resultado |
| modelo.integracion | `PasarelaPagoSimulada.autorizarCargo` |
| modelo.persistencia | `CargoJpa`, `RepositorioCargosJpa`; columna `cupo_disponible` |
| controlador | `CargarPagoControlador` (implementa `PuertoCargarPago`, con espejo en la GUI) |
| tests | `CuPag002CargarPagoTest` y `PagosDesdeLaGuiTest` |
