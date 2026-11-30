<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DIST-007 Clasificar Distribuidor

- **ID estable:** `DA-DIST-007` · **ea_guid:** `{87C6DD60-3C76-5349-9CAD-C301A4B07EAA}`
- **Paquete:** Model / Diagrama de actividades / Distribuidores y Comisiones / DIST-007 Clasificar Distribuidor
- **Caso de uso:** CU-DIST-007 Clasificar Distribuidor

## Carriles

- **Sistema:** nodos 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicial) | Sistema |
| 2 | Action | Buscar Datos de Ventas | Sistema |
| 3 | Action | Obtener datos del distribuidor | Sistema |
| 4 | Action | Filtrar Ventas Activas Asociadas al Distribuidor | Sistema |
| 5 | Action | Evaluar categoría correspondiente al total de ventas activas | Sistema |
| 6 | Decision | ¿Cantidad de ventas activas es menor o igual a 100? | Sistema |
| 7 | Action | Asignar categoría Básico | Sistema |
| 8 | Action | Asignar categoría Premium | Sistema |
| 9 | MergeNode | Merge | Sistema |
| 10 | Action | Actualizar categoría del distribuidor y retornarla | Sistema |
| 11 | StateNode | Final de actividad (Final) | Sistema |
| 12 | Action | Retornar error de conexión a la base de datos | Sistema |
| 13 | ActionPin | Venta | Sistema |
| 14 | ActionPin | Distribuidor | Sistema |
| 15 | ActionPin | Distribuidor | Sistema |
| 16 | ActionPin | distribuidor | Sistema |
| 17 | ActionPin | categoria | Sistema |
| 18 | ActivityParameter | distribuidor | Sistema |
| 19 | ActivityParameter | categoria | Sistema |
| 20 | Event | Error al conectar a la base de datos | Sistema |
| 21 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 22 | Object «datastore» | Venta | Sistema |
| 23 | Object «datastore» | Distribuidor | Sistema |

## Decisiones

- **6. ¿Cantidad de ventas activas es menor o igual a 100?**
  - [Sí] → 7. Asignar categoría Básico
  - [No] → 8. Asignar categoría Premium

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
| 6 | 7 | ControlFlow | Sí |
| 6 | 8 | ControlFlow | No |
| 7 | 9 | ControlFlow |  |
| 8 | 9 | ControlFlow |  |
| 9 | 10 | ControlFlow |  |
| 10 | 11 | ControlFlow |  |
| 12 | 11 | ControlFlow |  |
| 15 | 23 | ObjectFlow |  |
| 17 | 19 | ObjectFlow |  |
| 18 | 16 | ObjectFlow |  |
| 20 | 12 | InterruptFlow |  |
| 22 | 13 | ObjectFlow |  |
| 23 | 14 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n2169(["1. Inicio (Inicial)"])
    n2171["2. Buscar Datos de Ventas"]
    n2174["3. Obtener datos del distribuidor"]
    n2170["4. Filtrar Ventas Activas Asociadas al Distribuidor"]
    n2180["5. Evaluar categoría correspondiente al total de ventas activas"]
    n2181{{"6. ¿Cantidad de ventas activas es menor o igual a 100?"}}
    n2182["7. Asignar categoría Básico"]
    n2183["8. Asignar categoría Premium"]
    n2184(["9. Merge"])
    n2185["10. Actualizar categoría del distribuidor y retornarla"]
    n2179(["11. Final de actividad (Final)"])
    n2178["12. Retornar error de conexión a la base de datos"]
    n2172["13. Venta"]
    n2175["14. Distribuidor"]
    n2186["15. Distribuidor"]
    n2417["16. distribuidor"]
    n2418["17. categoria"]
    n2416["18. distribuidor"]
    n2419["19. categoria"]
    n2177["20. Error al conectar a la base de datos"]
    n2168["21. Region Interrumpible"]
    n2173["22. Venta"]
    n2176["23. Distribuidor"]
    n2169 --> n2171
    n2170 --> n2180
    n2171 --> n2174
    n2173 -.-> n2172
    n2174 --> n2170
    n2176 -.-> n2175
    n2177 -.-> n2178
    n2178 --> n2179
    n2180 --> n2181
    n2181 -->|"Sí"| n2182
    n2181 -->|"No"| n2183
    n2182 --> n2184
    n2183 --> n2184
    n2184 --> n2185
    n2185 --> n2179
    n2186 -.-> n2176
    n2416 -.-> n2417
    n2418 -.-> n2419
```
