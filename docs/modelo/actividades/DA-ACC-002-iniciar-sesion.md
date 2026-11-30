<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-ACC-002 Iniciar Sesion

- **ID estable:** `DA-ACC-002` · **ea_guid:** `{AFD3ED27-1CFF-1CC4-A698-78F29F335E72}`
- **Paquete:** Model / Diagrama de actividades / Acceso y Seguridad / ACC-002 Iniciar Sesion
- **Caso de uso:** CU-ACC-002 Iniciar Sesion

## Carriles

- **Actor:** nodos 1, 2, 4, 5, 6, 12, 16
- **Sistema:** nodos 3, 7, 8, 9, 10, 11, 13, 14, 15, 17, 18, 19, 20

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Iniciar Sesion" | Actor |
| 3 | Action | Mostrar pantalla de inicio de sesión con opciones: Ingresar y Cancelar | Sistema |
| 4 | MergeNode | Merge | Actor |
| 5 | Action | Ingresar Credenciales | Actor |
| 6 | Action | Confirmar Envio Credenciales | Actor |
| 7 | Action | Capturar Credenciales Enviadas | Sistema |
| 8 | Action | Validar Credenciales | Sistema |
| 9 | Decision | ¿Credenciales Validas? | Sistema |
| 10 | Action | Mostrar mensaje de error de credenciales con opción Aceptar | Sistema |
| 11 | Action | Cargar perfil y rol del usuario autenticado desde el almacén Usuario | Sistema |
| 12 | Action | Seleccionar "Aceptar" | Actor |
| 13 | Action | Mostrar ventana principal con los módulos habilitados según el rol | Sistema |
| 14 | StateNode | Final de actividad (FInal) | Sistema |
| 15 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 16 | Action | Seleccionar "Aceptar" | Actor |
| 17 | Action | Cerrar mensaje y mostrar pantalla de inicio | Sistema |
| 18 | Event | Error al conectar a la base de datos | Sistema |
| 19 | InterruptibleActivityRegion | Ingreso a la base de datos | Sistema |
| 20 | Object «datastore» | Usuario | Sistema |

## Decisiones

- **9. ¿Credenciales Validas?**
  - [No] → 10. Mostrar mensaje de error de credenciales con opción Aceptar
  - [Sí] → 11. Cargar perfil y rol del usuario autenticado desde el almacén Usuario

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
| 9 | 10 | ControlFlow | No |
| 9 | 11 | ControlFlow | Sí |
| 10 | 12 | ControlFlow |  |
| 11 | 13 | ControlFlow |  |
| 12 | 4 | ControlFlow |  |
| 13 | 14 | ControlFlow |  |
| 15 | 16 | ControlFlow |  |
| 16 | 17 | ControlFlow |  |
| 17 | 14 | ControlFlow |  |
| 18 | 15 | InterruptFlow |  |
| 20 | 8 | ObjectFlow |  |
| 20 | 11 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1842(["1. Inicio (Inicio)"])
    n1844["2. Seleccionar #quot;Iniciar Sesion#quot;"]
    n1847["3. Mostrar pantalla de inicio de sesión con opciones: Ingresar y Cancelar"]
    n2466(["4. Merge"])
    n1846["5. Ingresar Credenciales"]
    n1848["6. Confirmar Envio Credenciales"]
    n1849["7. Capturar Credenciales Enviadas"]
    n1850["8. Validar Credenciales"]
    n1852{{"9. ¿Credenciales Validas?"}}
    n1853["10. Mostrar mensaje de error de credenciales con opción Aceptar"]
    n1854["11. Cargar perfil y rol del usuario autenticado desde el almacén Usuario"]
    n2316["12. Seleccionar #quot;Aceptar#quot;"]
    n1859["13. Mostrar ventana principal con los módulos habilitados según el rol"]
    n1843(["14. Final de actividad (FInal)"])
    n1858["15. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2317["16. Seleccionar #quot;Aceptar#quot;"]
    n2318["17. Cerrar mensaje y mostrar pantalla de inicio"]
    n1857["18. Error al conectar a la base de datos"]
    n1856["19. Ingreso a la base de datos"]
    n1851["20. Usuario"]
    n1842 --> n1844
    n1844 --> n1847
    n1846 --> n1848
    n1847 --> n2466
    n1848 --> n1849
    n1849 --> n1850
    n1850 --> n1852
    n1851 -.-> n1850
    n1852 -->|"No"| n1853
    n1852 -->|"Sí"| n1854
    n1857 -.-> n1858
    n1859 --> n1843
    n1851 -.-> n1854
    n1854 --> n1859
    n1853 --> n2316
    n2316 --> n2466
    n1858 --> n2317
    n2317 --> n2318
    n2318 --> n1843
    n2466 --> n1846
```
