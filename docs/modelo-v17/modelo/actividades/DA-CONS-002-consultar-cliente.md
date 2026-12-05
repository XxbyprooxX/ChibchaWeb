<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CONS-002 Consultar Cliente

- **ID estable:** `DA-CONS-002` · **ea_guid:** `{AAC57237-F64A-75B8-9553-A3C5E0421CD4}`
- **Paquete:** Model / Diagrama de actividades / Consultas / CONS-002 Consultar Cliente
- **Caso de uso:** CU-CONS-002 Consultar Cliente

## Carriles

- **Actor:** nodos 1, 2, 4, 8, 12, 14, 18, 19, 25
- **Sistema:** nodos 3, 5, 6, 7, 9, 10, 11, 13, 15, 16, 17, 20, 21, 22, 23, 24, 26, 27, 28, 29, 30

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Consultar Clientes" | Actor |
| 3 | Action | Mostrar formulario de filtros con opciones: Buscar y Limpiar | Sistema |
| 4 | Action | Ingresar criterios de búsqueda y seleccionar "Buscar" | Actor |
| 5 | Action | Capturar datos | Sistema |
| 6 | Action | Consultar clientes según los criterios | Sistema |
| 7 | Action | Mostrar lista de clientes con opción Seleccionar | Sistema |
| 8 | Action | Seleccionar Cliente de la lista | Actor |
| 9 | Action | Mostrar opciones: Mas Detalles, Salir | Sistema |
| 10 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 11 | Action | Mostrar mensaje de búsqueda sin resultados con opción Finalizar | Sistema |
| 12 | Action | Seleccionar "Finalizar" | Actor |
| 13 | Action | Mostrar Datos Basicos del Cliente | Sistema |
| 14 | Action | Seleccionar Opciones | Actor |
| 15 | Action | Cerrar consulta y mostrar menú de consultas | Sistema |
| 16 | Action | Consultar datos detallados del cliente | Sistema |
| 17 | Action | Mostrar vista detallada del cliente con opción Cerrar | Sistema |
| 18 | Action | Seleccionar "Cerrar" | Actor |
| 19 | Action | Seleccionar "Aceptar" | Actor |
| 20 | Action | Cerrar mensaje y mostrar menú de consultas | Sistema |
| 21 | ActionPin | Cliente | Sistema |
| 22 | ActionPin | Cliente | Sistema |
| 23 | ActionPin | listaResultados | Sistema |
| 24 | Decision | ¿Hay algun elemento en la lista? | Sistema |
| 25 | Decision | ¿Opcion Seleccionada? | Actor |
| 26 | Event | Error al conectar a la base de datos | Sistema |
| 27 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 28 | MergeNode | Merge | Sistema |
| 29 | Object «datastore» | Cliente | Sistema |
| 30 | StateNode | Final de actividad (Final) | Sistema |

## Decisiones

- **24. ¿Hay algun elemento en la lista?**
  - [No] → 11. Mostrar mensaje de búsqueda sin resultados con opción Finalizar
  - [Si] → 7. Mostrar lista de clientes con opción Seleccionar
- **25. ¿Opcion Seleccionada?**
  - [Salir] → 28. Merge
  - [Mas Detalles] → 16. Consultar datos detallados del cliente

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
| 7 | 8 | ControlFlow |  |
| 8 | 13 | ControlFlow |  |
| 9 | 14 | ControlFlow |  |
| 10 | 19 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 12 | 30 | ControlFlow |  |
| 13 | 9 | ControlFlow |  |
| 14 | 25 | ControlFlow |  |
| 15 | 30 | ControlFlow |  |
| 16 | 17 | ControlFlow |  |
| 17 | 18 | ControlFlow |  |
| 18 | 28 | ControlFlow |  |
| 19 | 20 | ControlFlow |  |
| 20 | 30 | ControlFlow |  |
| 23 | 24 | ObjectFlow |  |
| 24 | 11 | ControlFlow | No |
| 24 | 7 | ControlFlow | Si |
| 25 | 28 | ControlFlow | Salir |
| 25 | 16 | ControlFlow | Mas Detalles |
| 26 | 10 | InterruptFlow |  |
| 28 | 15 | ControlFlow |  |
| 29 | 21 | ObjectFlow |  |
| 29 | 22 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1999(["1. Inicio (Inicio)"])
    n2000["2. Seleccionar la opcion #quot;Consultar Clientes#quot;"]
    n2002["3. Mostrar formulario de filtros con opciones: Buscar y Limpiar"]
    n2003["4. Ingresar criterios de búsqueda y seleccionar #quot;Buscar#quot;"]
    n2014["5. Capturar datos"]
    n2004["6. Consultar clientes según los criterios"]
    n2007["7. Mostrar lista de clientes con opción Seleccionar"]
    n2010["8. Seleccionar Cliente de la lista"]
    n2011["9. Mostrar opciones: Mas Detalles, Salir"]
    n2013["10. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2016["11. Mostrar mensaje de búsqueda sin resultados con opción Finalizar"]
    n2017["12. Seleccionar #quot;Finalizar#quot;"]
    n2019["13. Mostrar Datos Basicos del Cliente"]
    n2020["14. Seleccionar Opciones"]
    n2022["15. Cerrar consulta y mostrar menú de consultas"]
    n2023["16. Consultar datos detallados del cliente"]
    n2382["17. Mostrar vista detallada del cliente con opción Cerrar"]
    n2383["18. Seleccionar #quot;Cerrar#quot;"]
    n2384["19. Seleccionar #quot;Aceptar#quot;"]
    n2385["20. Cerrar mensaje y mostrar menú de consultas"]
    n2005["21. Cliente"]
    n2027["22. Cliente"]
    n2380["23. listaResultados"]
    n2015{{"24. ¿Hay algun elemento en la lista?"}}
    n2021{{"25. ¿Opcion Seleccionada?"}}
    n2012["26. Error al conectar a la base de datos"]
    n1997["27. Region Interrumpible"]
    n2470(["28. Merge"])
    n2008["29. Cliente"]
    n2001(["30. Final de actividad (Final)"])
    n1999 --> n2000
    n2000 --> n2002
    n2002 --> n2003
    n2003 --> n2014
    n2007 --> n2010
    n2008 -.-> n2005
    n2008 -.-> n2027
    n2010 --> n2019
    n2011 --> n2020
    n2012 -.-> n2013
    n2014 --> n2004
    n2015 -->|"No"| n2016
    n2015 -->|"Si"| n2007
    n2016 --> n2017
    n2019 --> n2011
    n2020 --> n2021
    n2021 -->|"Salir"| n2470
    n2021 -->|"Mas Detalles"| n2023
    n2022 --> n2001
    n2023 --> n2382
    n2382 --> n2383
    n2383 --> n2470
    n2013 --> n2384
    n2384 --> n2385
    n2385 --> n2001
    n2470 --> n2022
    n2017 --> n2001
    n2380 -.-> n2015
```
