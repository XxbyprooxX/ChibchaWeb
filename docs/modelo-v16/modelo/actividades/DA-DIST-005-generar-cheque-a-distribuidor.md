<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DIST-005 Generar Cheque a Distribuidor

- **ID estable:** `DA-DIST-005` · **ea_guid:** `{AD399394-125D-6112-AA78-934D34DDE8D0}`
- **Paquete:** Model / Diagrama de actividades / Distribuidores y Comisiones / DIST-005 Generar Cheque a Distribuidor
- **Caso de uso:** CU-DIST-005 Generar Cheque a Distribuidor

## Carriles

- **Actor:** nodos 1, 2, 4, 6, 14
- **Sistema:** nodos 3, 5, 7, 8, 9, 10, 11, 12, 13, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicial) | Actor |
| 2 | Action | Seleccionar "Generar Cheques por Comisiones" | Actor |
| 3 | Action | Mostrar lista de distribuidores con opción Seleccionar | Sistema |
| 4 | Action | Seleccionar Distribuidor para pago | Actor |
| 5 | Action | Mostrar información del distribuidor con opción Generar cheque | Sistema |
| 6 | Action | Seleccionar "Generar cheque" | Actor |
| 7 | Action | DIST-007 Clasificar Distribuidor | Sistema |
| 8 | Action | DIST-006 Calcular Comision de Distribuidor | Sistema |
| 9 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 10 | Action | Generar documento de cheque | Sistema |
| 11 | Action | Notificar al distribuidor del pago | Sistema |
| 12 | Action | Realizar pago a cuenta del distribuidor | Sistema |
| 13 | Action | Mostrar mensaje de cheque generado con opción Aceptar | Sistema |
| 14 | Action | Seleccionar "Aceptar" | Actor |
| 15 | Action | Cerrar mensaje y mostrar menú de distribuidores | Sistema |
| 16 | ActionPin | Distribuidor | Sistema |
| 17 | ActionPin | Distribuidor | Sistema |
| 18 | ActionPin | ComisionDistribuidor | Sistema |
| 19 | ActionPin | ComisionDistribuidor | Sistema |
| 20 | ActionPin | categoria | Sistema |
| 21 | ActionPin | categoria | Sistema |
| 22 | Event | Error al conectar a la base de datos | Sistema |
| 23 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 24 | MergeNode | Merge | Sistema |
| 25 | Object «datastore» | Distribuidor | Sistema |
| 26 | StateNode | Final de actividad (Final) | Sistema |

## Decisiones

_No hay decisiones._

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 3 | 4 | ControlFlow |  |
| 4 | 5 | ControlFlow |  |
| 5 | 6 | ControlFlow |  |
| 6 | 7 | ControlFlow |  |
| 9 | 24 | ControlFlow |  |
| 10 | 12 | ControlFlow |  |
| 11 | 13 | ControlFlow |  |
| 12 | 11 | ControlFlow |  |
| 13 | 24 | ControlFlow |  |
| 14 | 15 | ControlFlow |  |
| 15 | 26 | ControlFlow |  |
| 18 | 19 | ObjectFlow |  |
| 20 | 21 | ObjectFlow |  |
| 22 | 9 | InterruptFlow |  |
| 24 | 14 | ControlFlow |  |
| 25 | 16 | ObjectFlow |  |
| 25 | 17 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n2123(["1. Inicio (Inicial)"])
    n2125["2. Seleccionar #quot;Generar Cheques por Comisiones#quot;"]
    n2127["3. Mostrar lista de distribuidores con opción Seleccionar"]
    n2126["4. Seleccionar Distribuidor para pago"]
    n2130["5. Mostrar información del distribuidor con opción Generar cheque"]
    n2132["6. Seleccionar #quot;Generar cheque#quot;"]
    n2143["7. DIST-007 Clasificar Distribuidor"]
    n2134["8. DIST-006 Calcular Comision de Distribuidor"]
    n2136["9. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2138["10. Generar documento de cheque"]
    n2139["11. Notificar al distribuidor del pago"]
    n2140["12. Realizar pago a cuenta del distribuidor"]
    n2141["13. Mostrar mensaje de cheque generado con opción Aceptar"]
    n2412["14. Seleccionar #quot;Aceptar#quot;"]
    n2413["15. Cerrar mensaje y mostrar menú de distribuidores"]
    n2128["16. Distribuidor"]
    n2131["17. Distribuidor"]
    n2146["18. ComisionDistribuidor"]
    n2147["19. ComisionDistribuidor"]
    n2409["20. categoria"]
    n2410["21. categoria"]
    n2135["22. Error al conectar a la base de datos"]
    n2137["23. Region Interrumpible"]
    n2411(["24. Merge"])
    n2129["25. Distribuidor"]
    n2124(["26. Final de actividad (Final)"])
    n2123 --> n2125
    n2125 --> n2127
    n2126 --> n2130
    n2127 --> n2126
    n2129 -.-> n2128
    n2129 -.-> n2131
    n2130 --> n2132
    n2132 --> n2143
    n2135 -.-> n2136
    n2138 --> n2140
    n2139 --> n2141
    n2140 --> n2139
    n2146 -.-> n2147
    n2409 -.-> n2410
    n2141 --> n2411
    n2136 --> n2411
    n2411 --> n2412
    n2412 --> n2413
    n2413 --> n2124
```
