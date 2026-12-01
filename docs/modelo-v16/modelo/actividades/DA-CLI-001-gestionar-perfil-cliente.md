<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CLI-001 Gestionar Perfil Cliente

- **ID estable:** `DA-CLI-001` · **ea_guid:** `{8483D06B-2C42-C5E6-B19C-9378403A0E20}`
- **Paquete:** Model / Diagrama de actividades / Clientes / CLI-001 Gestionar Perfil Cliente
- **Caso de uso:** CU-CLI-001 Gestionar Perfil Cliente

## Carriles

- **Actor:** nodos 1, 2
- **Sistema:** nodos 3, 4

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Gestion del Cliente" | Actor |
| 3 | Action | Mostrar opciones para gestionar el cliente: Modificar Perfil, Eliminar Perfil y Ordenar Eliminación de Perfil | Sistema |
| 4 | StateNode | Final de actividad (Fin) | Sistema |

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

## Diagrama

```mermaid
flowchart TD
    n1929(["1. Inicio (Inicio)"])
    n1931["2. Seleccionar la opcion #quot;Gestion del Cliente#quot;"]
    n1932["3. Mostrar opciones para gestionar el cliente: Modificar Perfil, Eliminar Perfil y Ordenar Eliminación de Perfil"]
    n1930(["4. Final de actividad (Fin)"])
    n1929 --> n1931
    n1931 --> n1932
    n1932 --> n1930
```
