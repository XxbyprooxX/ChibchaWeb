<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DIST-004 Eliminar Perfil Distribuidor

- **ID estable:** `DA-DIST-004` · **ea_guid:** `{978E1212-FA5B-A4CB-AEE2-9531CD07D628}`
- **Paquete:** Model / Diagrama de actividades / Distribuidores y Comisiones / DIST-004 Eliminar Perfil Distribuidor
- **Caso de uso:** CU-DIST-004 Eliminar Perfil Distribuidor

## Carriles

- **Actor:** nodos 1, 2, 4, 6, 10
- **Sistema:** nodos 3, 5, 7, 8, 9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Eliminar Perfil Distribuidor" | Actor |
| 3 | Action | Mostrar lista de distribuidores con opción Seleccionar | Sistema |
| 4 | Action | Seleccionar distribuidor | Actor |
| 5 | Action | Mostrar información del distribuidor con opciones: Eliminar perfil y Cancelar | Sistema |
| 6 | Action | Seleccionar "Eliminar perfil" | Actor |
| 7 | Action | Eliminar perfil | Sistema |
| 8 | Action | Mostrar mensaje de eliminación exitosa con opción Aceptar | Sistema |
| 9 | MergeNode | Merge | Sistema |
| 10 | Action | Seleccionar "Aceptar" | Actor |
| 11 | Action | Cerrar mensaje y mostrar menú de distribuidores | Sistema |
| 12 | StateNode | Final de actividad (Final) | Sistema |
| 13 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 14 | ActionPin | Distribuidor | Sistema |
| 15 | ActionPin | Distribuidor | Sistema |
| 16 | ActionPin | Distribuidor | Sistema |
| 17 | ActionPin | Usuario | Sistema |
| 18 | Event | Error al conectar a la base de datos | Sistema |
| 19 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 20 | Object «datastore» | Distribuidor | Sistema |
| 21 | Object «datastore» | Usuario | Sistema |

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
| 7 | 8 | ControlFlow |  |
| 8 | 9 | ControlFlow |  |
| 9 | 10 | ControlFlow |  |
| 10 | 11 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 13 | 9 | ControlFlow |  |
| 16 | 20 | ObjectFlow |  |
| 17 | 21 | ObjectFlow |  |
| 18 | 13 | InterruptFlow |  |
| 20 | 14 | ObjectFlow |  |
| 20 | 15 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n2104(["1. Inicio (Inicio)"])
    n2105["2. Seleccionar la opcion #quot;Eliminar Perfil Distribuidor#quot;"]
    n2107["3. Mostrar lista de distribuidores con opción Seleccionar"]
    n2109["4. Seleccionar distribuidor"]
    n2111["5. Mostrar información del distribuidor con opciones: Eliminar perfil y Cancelar"]
    n2113["6. Seleccionar #quot;Eliminar perfil#quot;"]
    n2114["7. Eliminar perfil"]
    n2119["8. Mostrar mensaje de eliminación exitosa con opción Aceptar"]
    n2406(["9. Merge"])
    n2407["10. Seleccionar #quot;Aceptar#quot;"]
    n2408["11. Cerrar mensaje y mostrar menú de distribuidores"]
    n2106(["12. Final de actividad (Final)"])
    n2118["13. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2108["14. Distribuidor"]
    n2112["15. Distribuidor"]
    n2115["16. Distribuidor"]
    n2116["17. Usuario"]
    n2117["18. Error al conectar a la base de datos"]
    n2102["19. Region Interrumpible"]
    n2110["20. Distribuidor"]
    n2120["21. Usuario"]
    n2104 --> n2105
    n2105 --> n2107
    n2107 --> n2109
    n2109 --> n2111
    n2110 -.-> n2108
    n2110 -.-> n2112
    n2111 --> n2113
    n2113 --> n2114
    n2114 --> n2119
    n2115 -.-> n2110
    n2116 -.-> n2120
    n2117 -.-> n2118
    n2119 --> n2406
    n2118 --> n2406
    n2406 --> n2407
    n2407 --> n2408
    n2408 --> n2106
```
