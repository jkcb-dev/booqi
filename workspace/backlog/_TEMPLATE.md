# T-000 — Título corto

- **Estado:** to-do
- **Rol:** domain-data
- **Contexto:** customer
- **Depende de:** ninguno
- **Bloquea:** ninguno
- **Doc:** docs/domain/customer-flow.md § Grupo N
- **Verificación:** `scripts/verify.sh domain data`
- **Compuertas:** calidad: sí · seguridad: no · qa: sí · git: sí · ci: no

## Descripción

Qué hay que construir, en el lenguaje del dominio, y por qué este rol es el
dueño. Una tarea, un resultado. Señalar la sección del doc que manda si el
código y el doc se contradicen.

## Fuera de alcance

Lo que pertenece a otro ticket (la pantalla, el wiring, el SDK).

## Decisiones

Las que el arquitecto ya tomó a partir del doc, para que el rol no pregunte.

## Encargo

The current turn, in English. Whoever finishes replaces it with the next gate marked yes.

- **For:** Nara (`/nara`)
- **Worktree:** ../Booqi-wt/T-000
- **Read:** at most four files. Nothing else.
- **Already decided:** the tables, columns, or files to touch, copied here.
- **Do:**
- **Do not:**
- **Done when:**

## Bitácora

| Cuándo | De | A | Rol | Motivo |
|---|---|---|---|---|
| 2026-12-03 | — | to-do | architect | Ticket creado. |

## Revisión

Calidad escribe aquí el resultado. No se borra lo anterior.

## Seguridad

Solo si la compuerta es sí. Si no aplica, el arquitecto deja la línea en `no`.

## Verificación

Salida real de `scripts/verify.sh` (la línea `RESULT:`), pegada por el dueño
antes de `in-review`. En un ticket sin código, `n/a`.

## QA

Un renglón por escenario: pasa o falla, y con qué evidencia. "Aceptado" solo
si todos pasan.

## Git

Git-flow completa esto al publicar. El estado sigue en `ready-for-test`.

- Rama:
- Commit:
- PR:

## CI

CI escribe el veredicto de los checks. `done` sale de aquí.
