# Protocolo de tickets

Un ticket es una tarea que un solo rol puede terminar. Si el pedido cruza
dominio, UI y plataforma, son tres tickets con `depende de`, no uno solo.

## Estados

El estado vive en el ticket, en la línea `Estado`. Solo estos valores:

| Estado | Quién lo pone | Cuándo |
|---|---|---|
| `to-do` | Arquitecto | Al crear el ticket, o al reabrirlo después de un `blocked` que ya resolvió. |
| `in-progress` | Rol dueño | En el momento en que empieza a trabajar. También cuando calidad devuelve el ticket con cambios. |
| `in-review` | Rol dueño | La implementación de su parte está lista y su verificación propia ya corrió. No hace commit. |
| `ready-for-test` | Calidad | La revisión aprobó el diff. |
| `done` | Git flow | Hay un `RESULT: OK` en el ticket, el commit único está pusheado y el PR está abierto. |
| `blocked` | Cualquier rol | No puede seguir. La notificación dice qué pasa y por qué. Solo el arquitecto lo saca de `blocked`. |

No se inventan estados intermedios. El trabajo de git (commit, push, PR) no es
un estado: queda en la bitácora y en la notificación.

## Transiciones válidas

```
to-do ──────────────► in-progress ──► in-review ──► ready-for-test ──► done
                         ▲                │
                         └────────────────┘  (calidad pide cambios)
cualquier estado ──────► blocked ──► to-do | in-progress   (solo el arquitecto)
ready-for-test ────────► in-progress | blocked             (la verificación falló)
```

## Un archivo por ticket

Plantilla: [`backlog/_TEMPLATE.md`](backlog/_TEMPLATE.md).

- Ruta: `workspace/backlog/tickets/T-001-slug.md`
- El id lo asigna el arquitecto: `T-` y tres dígitos, el siguiente libre en
  [`backlog/INDEX.md`](backlog/INDEX.md).
- El arquitecto crea el archivo y la fila del índice.
- Mientras el ticket no está `to-do` ni `blocked`, lo edita quien tiene el
  estado en la mano (dueño, calidad o git-flow). El arquitecto no reescribe un
  ticket `in-progress`.
- El índice lo reescribe solo el arquitecto, cuando crea un ticket o cuando lee
  las notificaciones y reconcilia la tabla. El índice no es la fuente de
  verdad: lo es el archivo del ticket.

## Notificar al arquitecto

Cada cambio de estado crea un archivo nuevo. No se edita una notificación
ajena.

`workspace/notifications/T-001-in-progress-20261203-2130.md`

```markdown
# T-001 → in-progress

- Ticket: T-001
- De: to-do
- A: in-progress
- Rol: domain-data
- Qué pasó: empecé SolicitarReserva según docs/domain/customer-flow.md § Grupo 2.
- Por qué: el ticket no tiene dependencias abiertas.
- Siguiente paso para el arquitecto: ninguno.
```

`Siguiente paso` es `ninguno` casi siempre. Se escribe una acción solo si el
arquitecto tiene que decidir algo (dependencia cruzada, contradicción con el
dominio, ticket `blocked`).

## Qué no se hace en este protocolo

- Ningún rol de implementación hace `git commit`, `git push` ni abre un PR.
  Eso es solo git-flow, y solo cuando el ticket está `ready-for-test` con
  `RESULT: OK`.
- No se le pregunta a la persona por el plan, el reparto, el nombre de la rama
  ni el mensaje del commit. La carta del arquitecto dice cuándo sí se escala.
- No se trabajan dos tickets en el mismo checkout. Un worktree por ticket
  (`docs/DEVELOPMENT.md`, trabajo en paralelo).
- No se mergea el PR. Llega a `done` con el PR abierto.
