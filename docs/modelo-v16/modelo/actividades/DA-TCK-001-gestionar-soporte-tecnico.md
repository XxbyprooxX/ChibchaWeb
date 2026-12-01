<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-TCK-001 Gestionar Soporte Tecnico

- **ID estable:** `DA-TCK-001` · **ea_guid:** `{33EE4458-6026-4862-BFDE-4506D12EC799}`
- **Paquete:** Model / Diagrama de actividades / Soporte Tecnico / TCK-001 Gestionar Soporte Tecnico
- **Caso de uso:** CU-TCK-001 Gestionar Soporte Tecnico

## Carriles

- **Actor:** nodos 1, 2, 9
- **Sistema:** nodos 3, 4, 5, 6, 7, 8, 10, 11, 12, 13, 14

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Gestionar Soporte Tecnico" | Actor |
| 3 | Action | Identificar el rol | Sistema |
| 4 | Decision | ¿Cuál es el rol del usuario? | Sistema |
| 5 | Action | Mostrar pantalla de soporte con opción Generar ticket | Sistema |
| 6 | Action | Mostrar pantalla de soporte con opción Consultar tickets | Sistema |
| 7 | StateNode | Final de actividad (Final) | Sistema |
| 8 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 9 | Action | Seleccionar "Aceptar" | Actor |
| 10 | Action | Cerrar mensaje y mostrar menú principal | Sistema |
| 11 | ActionPin | Usuario | Sistema |
| 12 | Event | Error al conectar a la base de datos | Sistema |
| 13 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 14 | Object «datastore» | Usuario | Sistema |

## Decisiones

- **4. ¿Cuál es el rol del usuario?**
  - [Cliente] → 5. Mostrar pantalla de soporte con opción Generar ticket
  - [Personal Soporte Técnico] → 6. Mostrar pantalla de soporte con opción Consultar tickets

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 3 | 4 | ControlFlow |  |
| 4 | 5 | ControlFlow | Cliente |
| 4 | 6 | ControlFlow | Personal Soporte Técnico |
| 5 | 7 | ControlFlow |  |
| 6 | 7 | ControlFlow |  |
| 8 | 9 | ControlFlow |  |
| 9 | 10 | ControlFlow |  |
| 10 | 7 | ControlFlow |  |
| 12 | 8 | InterruptFlow |  |
| 14 | 11 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n324(["1. Inicio (Inicio)"])
    n326["2. Seleccionar la opcion #quot;Gestionar Soporte Tecnico#quot;"]
    n330["3. Identificar el rol"]
    n337{{"4. ¿Cuál es el rol del usuario?"}}
    n335["5. Mostrar pantalla de soporte con opción Generar ticket"]
    n339["6. Mostrar pantalla de soporte con opción Consultar tickets"]
    n332(["7. Final de actividad (Final)"])
    n421["8. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2445["9. Seleccionar #quot;Aceptar#quot;"]
    n2446["10. Cerrar mensaje y mostrar menú principal"]
    n419["11. Usuario"]
    n420["12. Error al conectar a la base de datos"]
    n423["13. Region Interrumpible"]
    n336["14. Usuario"]
    n324 --> n326
    n336 -.-> n419
    n330 --> n337
    n337 -->|"Cliente"| n335
    n337 -->|"Personal Soporte Técnico"| n339
    n420 -.-> n421
    n335 --> n332
    n339 --> n332
    n326 --> n330
    n421 --> n2445
    n2445 --> n2446
    n2446 --> n332
```
