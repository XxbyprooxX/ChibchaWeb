# Plan de migración de la GUI Swing (ADR-003)

**Estado:** aprobado por el equipo el 2026-11-29. Fases 0, 1 y 2 hechas; fase 3 (CU-ACC-005) implementada, ver docs/planes/plan-cu-acc-005.md.

Objetivo: conservar las pantallas de `chibchaweb-gui` tal como se presentaron y sustituir sus servicios
simulados por la capa `application` + JPA de la v15, caso de uso por caso de uso, sin romper la aplicación.

## Fase 0. Decisiones previas (resueltas)

1. **Flujos de los CU** (ADR-004): ningún CU tiene escenarios en EA. Aprobado: el diagrama de actividades es la fuente
   (FP = camino principal; FA/FE = cada rama de decisión o evento de interrupción).
2. **Pantallas fuera del contrato** (DIST-005…007, DOM-003, MIG-001…003). Aprobado: se importan sin cambios,
   visibles y con sus servicios simulados; sus clases llevan la nota "Fuera de alcance" en el Javadoc.
3. **PostgreSQL:** hace falta levantar el contenedor `chibchaweb-db` (comando en `CLAUDE.md`) para la fase 3.

## Fase 1. Importar la GUI sin cambios visuales (hecha)

- Copiar `co.chibchaweb.ui.*` a `edu.udistrital.ChibchaWeb.presentation.*`. Mientras dure la transición,
  `modelo` y `servicio` se copian a `presentation.simulado` (código heredado, sin `@trace`).
- `App` abre `VentanaPrincipal` (en Gradle, `run` lanza la GUI).
- Compilar con Java 25 y corregir solo lo que no compile. No se cambia ningún texto, color ni flujo.
- Verificación: `gradlew.bat build`, abrir la app con cada cuenta de demostración y comparar con las 72 capturas
  de `docs/capturas/`. `PruebasFuncionales` (35 verificaciones) se pasa a JUnit como red de seguridad.
- Commit: `refactor: importa la GUI Swing en presentation (ADR-003)`.

## Fase 2. Extraer interfaces de servicio (hecha)

- Por cada `new ServicioX()` y cada acceso estático a `AlmacenDatos` en las pantallas, definir un puerto de
  entrada en `application` con los métodos que usa esa pantalla (ISP: uno por CU o grupo de CU).
- Los servicios simulados implementan esos puertos temporalmente; `App` los inyecta por constructor.
- Verificación: la misma de la fase 1 (la app se ve y se comporta igual).
- Commit: `refactor: las pantallas dependen de puertos de aplicación`.

**Resultado.** Los puertos quedaron en `presentation.puertos`, no en `application`, porque sus firmas usan las
clases de la GUI (`DatosPerfil`, `Usuario`…) y `application` no puede depender de `presentation`. Hay 30 puertos,
uno por CU o grupo de CU; los que incluyen ACC-005 lo extienden (`PuertoCrearPerfil extends PuertoValidarDatos`).
`ServiciosPresentacion` es la fábrica que reciben las vistas a través de `Navegador` y `PanelAcceso`; `App` crea
`ServiciosSimulados`, que entrega una instancia nueva por llamada, como cuando cada pantalla hacía `new ServicioX()`.
Ninguna pantalla crea servicios ni lee `AlmacenDatos`. La sesión (`Sesion`) sigue siendo estática por ahora.
En la fase 3, cada puerto pasa a implementarlo un adaptador que llama al interactor de `application` y convierte
los datos con `presentation/mappers`.

## Fase 3. CU-ACC-005 Validar Datos con TDD

- Leer CU-ACC-005, DA-ACC-005, DS-ACC-005 y las clases del dominio involucradas; resumir y confirmar los flujos.
- Test de aceptación del FP en rojo → dominio (validadores, `TarjetaCredito`, etc.) → interactor → adaptadores
  → verde. Repetir con cada rama del DA.
- Conectar las pantallas que lo incluyen (ACC-004, CLI-002, EMP-002, EMP-003, DIST-002, DIST-003) al interactor real.
- Trazabilidad: `@trace`, `docs/trazabilidad.md` y commit `feat(CU-ACC-005): ...`.

## Fase 4. Resto de los CU del contrato

Mismo ciclo que la fase 3, un CU por rama `feature/CU-...`. Orden propuesto según dependencias:

1. ACC-002, ACC-006, ACC-004, ACC-003, ACC-001 (acceso, sesión y roles; RNF-07 hash con sal).
2. CLI-001…004 y EMP-001…004.
3. DIST-001…004 y CONS-001…004 (Proxy de protección, RNF-01).
4. DOM-001, DOM-002 (XML al registrador mediante puerto externo), PAG-001, PAG-002 (tarjeta enmascarada, RNF-07).
5. TCK-001…005 (máquina de estados del ticket).
6. RNF-08: persistencia de contingencia cifrada (Strategy), cuando el repositorio JPA esté estable.

Al terminar todos, se retiran los servicios simulados que ya no use ninguna pantalla del contrato.

## Riesgos

- La GUI se hizo con el modelo de octubre: algunos nombres y datos difieren de la v15. Manda la v15; cada
  diferencia visible se anota en `docs/modelo/discrepancias.md` y se pregunta antes de cambiar una pantalla.
- La GUI se compiló para JDK 17; en Java 25 pueden aparecer avisos de APIs obsoletas.
