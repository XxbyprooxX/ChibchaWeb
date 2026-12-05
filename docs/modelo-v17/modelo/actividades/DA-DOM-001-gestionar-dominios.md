<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DOM-001 Gestionar Dominios

- **ID estable:** `DA-DOM-001` · **ea_guid:** `{067709B2-B534-48d2-9AAE-06CFF3082823}`
- **Paquete:** Model / Diagrama de actividades / Dominios / DOM-001 Gestionar Dominios
- **Caso de uso:** CU-DOM-001 Gestionar Dominios

## Carriles

- **Actor:** nodos 1, 2
- **Sistema:** nodos 3, 4

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Selecciona la opcion "Gestionar Dominio" | Actor |
| 3 | Action | Mostrar opciones: Solicitar Registro de Dominio, y Enviar Datos a Registrador de Dominio | Sistema |
| 4 | StateNode | Final de actividad (FInal) | Sistema |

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
    n1168(["1. Inicio (Inicio)"])
    n1170["2. Selecciona la opcion #quot;Gestionar Dominio#quot;"]
    n1171["3. Mostrar opciones: Solicitar Registro de Dominio, y Enviar Datos a Registrador de Dominio"]
    n1169(["4. Final de actividad (FInal)"])
    n1168 --> n1170
    n1170 --> n1171
    n1171 --> n1169
```
