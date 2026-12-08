# Protocolo de tickets

Un ticket es una tarea que un solo rol puede terminar. Si el pedido cruza
dominio, UI y plataforma, son tres tickets con `depende de`, no uno solo.

## Estados

El estado vive en el ticket, en la línea `Estado`. Solo estos valores:

| Estado | Quién lo pone | Cuándo |
|---|---|---|
| `to-do` | Arquitecto | Al crear el ticket, o al reabrirlo después de un `blocked` que ya resolvió. |
| `in-progress` | Rol dueño | Al empezar. También cuando calidad, seguridad o QA devuelven el ticket con cambios. |
| `in-review` | Rol dueño | Su parte está lista y, si el ticket exige `scripts/verify.sh`, la línea `RESULT:` ya está pegada. No hay commit. |
| `ready-for-test` | Calidad, o seguridad si el ticket la exige | Las compuertas de revisión que el ticket lista ya pasaron. |
| `done` | Leo, o Lía si `ci` es no | El PR está abierto. Con `ci` en sí, los checks están en verde. Con `ci` en no, Lía anota "sin checks" y cierra. |
| `blocked` | Cualquier rol | No puede seguir. La notificación dice qué pasa y por qué. Solo el arquitecto lo saca de `blocked`. |

No se inventan estados. Git, QA y una compuerta que aprueba sin ser la última
no cambian el estado: dejan notificación con `De` y `A` iguales, y el
siguiente paso nombra al próximo rol.

## Compuertas

El arquitecto las escribe en el ticket. Cada una la ejecuta un solo rol.

| Compuerta | Quién | Cuándo es sí |
|---|---|---|
| `calidad` | Vera (`/vera`) | Hay diff de código. |
| `seguridad` | Nora (`/nora`) | Auth, sesión, borrado de cuenta, Supabase, RLS, secretos, o SDK de Google, Facebook o Apple. |
| `qa` | Rita (`/rita`) | El ticket trae un escenario Gherkin, una pantalla, o un doc de diseño para comparar. Si no hay ninguno, `qa` es no y Rita no recibe Encargo. |
| `git` | Lía (`/lia`) | Hay algo que publicar. |
| `ci` | Leo (`/leo`) | El repo tiene `.github/workflows/`. Hoy no tiene, así que `ci` es no. |

Un ticket con **Rol:** Iris existe cuando la pantalla todavía no está en
`docs/design/SCREENS.md` o el pedido trae un cambio visual. Lina
depende de ese ticket. Iris no escribe Kotlin.

Orden, cuando la compuerta es sí: dueño → Vera → Nora → Rita → Lía → Leo.
Una compuerta en `no` no se lanza.

## Transiciones válidas

```
to-do → in-progress → in-review → ready-for-test → done
            ▲              │               │
            └──────────────┘               └── in-progress | blocked
```

Calidad, con seguridad pendiente, deja el ticket en `in-review`. Rita acepta
y el ticket sigue en `ready-for-test`. Si `ci` es no, quien publica lo pasa
a `done` y escribe `no checks` en `## CI`. En el camino feliz esa persona
es Clara, con la lista de Lía, sin lanzar a `/lia`. Si `ci` es sí, el PR
queda en `ready-for-test` y Leo lo pasa a `done`, o a `blocked` si un check
falla.

## Un archivo por ticket

Plantilla: [`backlog/_TEMPLATE.md`](backlog/_TEMPLATE.md).

- Ruta: `workspace/backlog/tickets/T-001-slug.md`
- El id lo asigna el arquitecto: `T-` y tres dígitos, el siguiente libre en
  [`backlog/INDEX.md`](backlog/INDEX.md).
- El arquitecto crea el archivo y la fila del índice.
- Mientras el ticket no está `to-do` ni `blocked`, lo edita quien tiene la
  compuerta en la mano (dueño, diseño, calidad, seguridad, QA, git-flow o
  CI). El arquitecto no reescribe un ticket `in-progress`.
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

- Ningún rol de implementación, ni diseño, ni calidad, ni seguridad, ni QA,
  ni CI, hace `git commit`, `git push` ni abre un PR. Eso es solo Lía (`/lia`),
  y solo con el ticket en `ready-for-test`, QA aceptado en `## QA`, y la
  línea `RESULT: OK` cuando el ticket la exige.
- No se le pregunta a la persona por el plan, el reparto, el nombre de la rama
  ni el mensaje del commit. La carta del arquitecto dice cuándo sí se escala.
- No se trabajan dos tickets en el mismo checkout. Un worktree por ticket
  (`docs/DEVELOPMENT.md`, trabajo en paralelo).
- No se mergea el PR. `done` es el PR abierto con la compuerta de CI cerrada.

## Worktrees

El checkout donde Clara escribe el tablero no se usa para código de producto.
Dos agentes en el mismo directorio se pisan la rama.

| Quién | Qué hace |
|---|---|
| Nara, Lina, Noa, Iris, y Clara cuando el ticket es suyo y toca código | Crea el worktree del ticket y trabaja solo ahí. |
| Vera, Nora, Rita, Lía | Entran a ese mismo worktree, de una en una. No crean otro: la revisión y el commit son el árbol que dejó el dueño. |
| Leo | Ninguno. Lee los checks del PR. |
| Clara, mientras orquesta | No cambia la rama del checkout principal. Lee y actualiza el ticket, el Encargo, la notificación y la fila del índice dentro del worktree de ese id. |

Ruta, al lado del clone: `../Booqi-wt/<id>`. Rama: `feature/<id>-<slug>`, desde
`origin/main`. El brief de Clara nombra esa ruta. Ahí se copia
`local.properties` del clone principal.

T-014 y T-015 no van a la vez. Los dos pueden necesitar
`gradle/libs.versions.toml`, y ese archivo es de Clara, así que T-015
depende de T-014 y no abre worktree hasta que ese ticket esté en `done`.
T-011 tampoco abre el suyo antes.

## Dónde está el ticket vivo

Mientras el ticket no está `done`, la copia que manda es la de
`../Booqi-wt/<id>/`. El checkout principal se queda en la rama en la que
estaba y no muestra los cambios de estado: el dueño y las compuertas
escriben ahí, en el worktree.

Clara lee el ticket, `## Encargo` y la notificación en
`../Booqi-wt/<id>/workspace/`. La fila de `backlog/INDEX.md` la actualiza
en ese mismo worktree, para que el commit de Lía la lleve. No espera a ver
el cambio en el árbol donde está parado el tablero.

## Encargo

El archivo del rol dice cómo trabaja esa persona. `## Encargo` del ticket dice
qué hace en este turno. Clara lo escribe antes de lanzar al dueño. Quien
termina lo reemplaza con el de la siguiente compuerta en `sí`, y avisa.
Clara lanza con una sola frase: la ruta del ticket. No repite el rol ni el
plan.

```markdown
## Encargo

- For: Nara (`/nara`)
- Worktree: ../Booqi-wt/T-014
- Read: at most four files. Nothing else.
- Already decided: the tables, columns, or files to touch, copied here.
- Do: the first SQLDelight schema T-011 will read.
- Do not: Supabase, UI, commit.
- Done when: the state is in-review, ## Verification has RESULT: OK,
  and this Encargo already names Vera.
```

El Encargo se escribe en inglés. `Read` son como máximo cuatro archivos.
`Already decided` trae la forma ya cerrada, para que el rol no la descubra.

Si `## Encargo` no te nombra, no empiezas: notificas `blocked` con el motivo
`encargo missing`. Una compuerta en `no` no recibe Encargo. Quien cierra el
ticket borra el Encargo y deja escrito `closed`.

## Idioma

Tickets, Encargo, notificaciones, el log del día, mensajes de commit y el
cuerpo del PR van en inglés. El código y los nombres de tipos siguen el
idioma que ya usa el módulo.

## Log del día

El backlog (`workspace/backlog/`) dice qué hay que hacer y guarda en cada
ticket quién cambió el estado. Para ver el día de un vistazo, sin abrir
ticket por ticket, cada rol escribe una fila en
`workspace/log/<ddmmyyyy>/log.md`. `<ddmmyyyy>` es la fecha del turno, por
ejemplo `08122026`. Si la carpeta no existe, la crea.

| Who | Ticket | Started | Finished | What |
|---|---|---|---|---|
| Nara | T-014 | 2026-12-08 21:40 | 2026-12-08 22:10 | First SQLDelight schema for booking history. |

Una fila por turno. `Started` al empezar, `Finished` al cerrar ese turno.
La fila no reemplaza la bitácora del ticket.

## Camino feliz

Clara no devuelve el turno entre compuertas. Al llegar la notificación,
lanza en ese mismo turno a quien nombre el Encargo, hasta `done` o
`blocked`. Vuelve a la persona solo si la carta pide escalar.

Si `ci` es no, `seguridad` es no, `qa` es no o ya está aceptado, y Vera
aprobó el worktree de un solo ticket, Clara ejecuta la lista de Lía ella
misma: un commit, push, PR, `done`, y `no checks` en `## CI`. No lanza a
`/lia`. Lanza a `/lia` si hay más de un commit, un `--force-with-lease`, o
un conflicto. Nadie mergea a `main`.
