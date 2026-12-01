<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DIST-006 Calcular Comision de Distribuidor

- **ID estable:** `DA-DIST-006` · **ea_guid:** `{AB647857-93BB-7ED0-936B-0EF970367E3C}`
- **Paquete:** Model / Diagrama de actividades / Distribuidores y Comisiones / DIST-006 Calcular Comision de Distribuidor
- **Caso de uso:** CU-DIST-006 Calcular Comision de Distribuidor

## Carriles

- **Sistema:** nodos 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicial) | Sistema |
| 2 | Action | Buscar Datos de Ventas | Sistema |
| 3 | Action | Obtener datos del distribuidor | Sistema |
| 4 | Action | Filtrar Ventas Activas Asociadas al Distribuidor | Sistema |
| 5 | Action | Sumar Ventas Activas Asociadas al Distribuidor | Sistema |
| 6 | Action | Multiplicar ventas por el porcentaje asignado a la categoria del Distribuidor | Sistema |
| 7 | StateNode | Final de actividad (ActivityFinal) | Sistema |
| 8 | Action | Retornar error de conexión a la base de datos | Sistema |
| 9 | ActionPin | Venta | Sistema |
| 10 | ActionPin | Distribuidor | Sistema |
| 11 | ActionPin | Distribuidor | Sistema |
| 12 | ActionPin | ComisionDistribuidor | Sistema |
| 13 | ActionPin | distribuidor | Sistema |
| 14 | ActivityParameter | ComisionDistribuidor | Sistema |
| 15 | ActivityParameter | distribuidor | Sistema |
| 16 | Event | Error al conectar a la base de datos | Sistema |
| 17 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 18 | Object «datastore» | Venta | Sistema |
| 19 | Object «datastore» | Distribuidor | Sistema |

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
| 8 | 7 | ControlFlow |  |
| 12 | 14 | ObjectFlow |  |
| 15 | 13 | ObjectFlow |  |
| 16 | 8 | InterruptFlow |  |
| 18 | 9 | ObjectFlow |  |
| 19 | 10 | ObjectFlow |  |
| 19 | 11 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n2149(["1. Inicio (Inicial)"])
    n2153["2. Buscar Datos de Ventas"]
    n2156["3. Obtener datos del distribuidor"]
    n2151["4. Filtrar Ventas Activas Asociadas al Distribuidor"]
    n2150["5. Sumar Ventas Activas Asociadas al Distribuidor"]
    n2163["6. Multiplicar ventas por el porcentaje asignado a la categoria del Distribuidor"]
    n2162(["7. Final de actividad (ActivityFinal)"])
    n2160["8. Retornar error de conexión a la base de datos"]
    n2154["9. Venta"]
    n2157["10. Distribuidor"]
    n2164["11. Distribuidor"]
    n2166["12. ComisionDistribuidor"]
    n2415["13. distribuidor"]
    n2165["14. ComisionDistribuidor"]
    n2414["15. distribuidor"]
    n2159["16. Error al conectar a la base de datos"]
    n2161["17. Region Interrumpible"]
    n2155["18. Venta"]
    n2158["19. Distribuidor"]
    n2149 --> n2153
    n2150 --> n2163
    n2151 --> n2150
    n2153 --> n2156
    n2155 -.-> n2154
    n2156 --> n2151
    n2158 -.-> n2157
    n2158 -.-> n2164
    n2159 -.-> n2160
    n2160 --> n2162
    n2163 --> n2162
    n2414 -.-> n2415
    n2166 -.-> n2165
```
