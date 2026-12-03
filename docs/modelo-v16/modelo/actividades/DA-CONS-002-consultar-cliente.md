<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CONS-002 Consultar Cliente

- **ID estable:** `DA-CONS-002` · **ea_guid:** `{AAC57237-F64A-75B8-9553-A3C5E0421CD4}`
- **Paquete:** Model / Diagrama de actividades / Consultas / CONS-002 Consultar Cliente
- **Caso de uso:** CU-CONS-002 Consultar Cliente

## Carriles

- **Actor:** nodos 1, 2, 4, 9, 13, 15, 19, 20, 27
- **Sistema:** nodos 3, 5, 6, 7, 8, 10, 11, 12, 14, 16, 17, 18, 21, 22, 23, 24, 25, 26, 28, 29, 30, 31, 32

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Consultar Clientes" | Actor |
| 3 | Action | Mostrar formulario de filtros con opciones: Buscar y Limpiar | Sistema |
| 4 | Action | Ingresar criterios de búsqueda y seleccionar "Buscar" | Actor |
| 5 | Action | Capturar datos | Sistema |
| 6 | Action | Ejecutar consulta de Clientes | Sistema |
| 7 | Action | Recuperar lista de resultados | Sistema |
| 8 | Action | Mostrar lista de clientes con opción Seleccionar | Sistema |
| 9 | Action | Seleccionar Cliente de la lista | Actor |
| 10 | Action | Mostrar opciones: Mas Detalles, Salir | Sistema |
| 11 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 12 | Action | Mostrar mensaje de búsqueda sin resultados con opción Finalizar | Sistema |
| 13 | Action | Seleccionar "Finalizar" | Actor |
| 14 | Action | Mostrar Datos Basicos del Cliente | Sistema |
| 15 | Action | Seleccionar Opciones | Actor |
| 16 | Action | Cerrar consulta y mostrar menú de consultas | Sistema |
| 17 | Action | Consultar datos detallados del cliente | Sistema |
| 18 | Action | Mostrar vista detallada del cliente con opción Cerrar | Sistema |
| 19 | Action | Seleccionar "Cerrar" | Actor |
| 20 | Action | Seleccionar "Aceptar" | Actor |
| 21 | Action | Cerrar mensaje y mostrar menú de consultas | Sistema |
| 22 | ActionPin | Cliente | Sistema |
| 23 | ActionPin | Cliente | Sistema |
| 24 | ActionPin | listaResultados | Sistema |
| 25 | ActionPin | listaResultados | Sistema |
| 26 | Decision | ¿Hay algun elemento en la lista? | Sistema |
| 27 | Decision | ¿Opcion Seleccionada? | Actor |
| 28 | Event | Error al conectar a la base de datos | Sistema |
| 29 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 30 | MergeNode | Merge | Sistema |
| 31 | Object «datastore» | Cliente | Sistema |
| 32 | StateNode | Final de actividad (Final) | Sistema |

## Decisiones

- **26. ¿Hay algun elemento en la lista?**
  - [No] → 12. Mostrar mensaje de búsqueda sin resultados con opción Finalizar
  - [Si] → 8. Mostrar lista de clientes con opción Seleccionar
- **27. ¿Opcion Seleccionada?**
  - [Salir] → 30. Merge
  - [Mas Detalles] → 17. Consultar datos detallados del cliente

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
| 7 | 26 | ControlFlow |  |
| 8 | 9 | ControlFlow |  |
| 9 | 14 | ControlFlow |  |
| 10 | 15 | ControlFlow |  |
| 11 | 20 | ControlFlow |  |
| 12 | 13 | ControlFlow |  |
| 13 | 32 | ControlFlow |  |
| 14 | 10 | ControlFlow |  |
| 15 | 27 | ControlFlow |  |
| 16 | 32 | ControlFlow |  |
| 17 | 18 | ControlFlow |  |
| 18 | 19 | ControlFlow |  |
| 19 | 30 | ControlFlow |  |
| 20 | 21 | ControlFlow |  |
| 21 | 32 | ControlFlow |  |
| 24 | 25 | ObjectFlow |  |
| 26 | 12 | ControlFlow | No |
| 26 | 8 | ControlFlow | Si |
| 27 | 30 | ControlFlow | Salir |
| 27 | 17 | ControlFlow | Mas Detalles |
| 28 | 11 | InterruptFlow |  |
| 30 | 16 | ControlFlow |  |
| 31 | 22 | ObjectFlow |  |
| 31 | 23 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1999(["1. Inicio (Inicio)"])
    n2000["2. Seleccionar la opcion #quot;Consultar Clientes#quot;"]
    n2002["3. Mostrar formulario de filtros con opciones: Buscar y Limpiar"]
    n2003["4. Ingresar criterios de búsqueda y seleccionar #quot;Buscar#quot;"]
    n2014["5. Capturar datos"]
    n2004["6. Ejecutar consulta de Clientes"]
    n2006["7. Recuperar lista de resultados"]
    n2007["8. Mostrar lista de clientes con opción Seleccionar"]
    n2010["9. Seleccionar Cliente de la lista"]
    n2011["10. Mostrar opciones: Mas Detalles, Salir"]
    n2013["11. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2016["12. Mostrar mensaje de búsqueda sin resultados con opción Finalizar"]
    n2017["13. Seleccionar #quot;Finalizar#quot;"]
    n2019["14. Mostrar Datos Basicos del Cliente"]
    n2020["15. Seleccionar Opciones"]
    n2022["16. Cerrar consulta y mostrar menú de consultas"]
    n2023["17. Consultar datos detallados del cliente"]
    n2382["18. Mostrar vista detallada del cliente con opción Cerrar"]
    n2383["19. Seleccionar #quot;Cerrar#quot;"]
    n2384["20. Seleccionar #quot;Aceptar#quot;"]
    n2385["21. Cerrar mensaje y mostrar menú de consultas"]
    n2005["22. Cliente"]
    n2027["23. Cliente"]
    n2380["24. listaResultados"]
    n2381["25. listaResultados"]
    n2015{{"26. ¿Hay algun elemento en la lista?"}}
    n2021{{"27. ¿Opcion Seleccionada?"}}
    n2012["28. Error al conectar a la base de datos"]
    n1997["29. Region Interrumpible"]
    n2470(["30. Merge"])
    n2008["31. Cliente"]
    n2001(["32. Final de actividad (Final)"])
    n1999 --> n2000
    n2000 --> n2002
    n2002 --> n2003
    n2003 --> n2014
    n2006 --> n2015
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
    n2380 -.-> n2381
    n2023 --> n2382
    n2382 --> n2383
    n2383 --> n2470
    n2013 --> n2384
    n2384 --> n2385
    n2385 --> n2001
    n2470 --> n2022
    n2017 --> n2001
```
