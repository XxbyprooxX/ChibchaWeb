# Trazabilidad CU-TCK-001 Gestionar Soporte Técnico

- **Estado:** implementado. Es el menú del módulo y no tiene lógica de negocio propia.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** K1–K7 ([plan](../planes/plan-cu-tck.md)). Patrón del modelo: State (`Ticket` = Context; `EstadoTicket` con `EstadoPendiente`, `EstadoEnAtencion`, `EstadoNoResuelto` y `EstadoResuelto`).

## Matriz

| Paso de DA-TCK-001 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Gestionar Soporte Técnico» | `ModuloSistema` (módulo SOPORTE), `Rol.obtenerModulosHabilitados()` | `BarraLateral` → `Navegador.ir(Rutas.SOPORTE)` | `IniciarSesionDesdeLaGuiTest.cuAcc002_fp_cadaRolVeLosMismosModulosQueAntes` | ✓ |
| 3 Identificar el rol → 5 Opción Generar ticket (cliente) / 6 Opción Consultar tickets (soporte) | `Rol` | `GestionSoportePanel` (según `Sesion.rol()`) | `SoporteDesdeLaGuiTest.*` | ✓ |
| Evento «Error al conectar a la base de datos» → 8 | `ErrorAccesoDatos` | `SoporteControlador.sincronizarGui` (registra el error y deja la lista como estaba) | `SoporteDesdeLaGuiTest.cuTck003_fe1_errorDeBaseDeDatosLlegaALaPantalla` | ✓ |
