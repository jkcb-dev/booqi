# Mesa de trabajo

Los agentes de Booqi no se coordinan por chat. Se coordinan por archivos de este
directorio. El arquitecto acepta el pedido, lo traduce al dominio y reparte un
ticket por tarea. Cada rol arranca y cierra su parte moviendo el estado del
ticket y dejando una notificación.

## Quién hace qué

Son subagentes de Cursor en [`.cursor/agents/`](../.cursor/agents). Se invocan
por nombre (`/booqi-architect`, `/booqi-domain-data`, …). El modelo es
`inherit`: usan el mismo modelo que quien los delega.

| Rol | Subagente | Responsabilidad |
|---|---|---|
| Arquitecto | [`booqi-architect`](../.cursor/agents/booqi-architect.md) | Analiza el dominio, escribe el backlog, delega, y además implementa el esqueleto: módulos Gradle, Koin, `Navigator`/`Destination`, convenciones. Carta: [`architect/CHARTER.md`](architect/CHARTER.md). |
| Domain & Data | [`booqi-domain-data`](../.cursor/agents/booqi-domain-data.md) | Entidades, casos de uso, repositorios, datasources, DTOs. Sin UI. |
| Compose UI | [`booqi-compose-ui`](../.cursor/agents/booqi-compose-ui.md) | Design system y la tríada MVI de cada pantalla. Habla con el dominio solo por casos de uso. |
| Platform Integration | [`booqi-platform-integration`](../.cursor/agents/booqi-platform-integration.md) | `androidApp` / `iosApp`, `expect`/`actual`, SDKs de plataforma. Corre al final del slice y lo demuestra con un build real. |
| Calidad de código | [`booqi-code-quality`](../.cursor/agents/booqi-code-quality.md) | Revisa el diff contra las reglas de KMP, Compose, MVI y DDD de este repo. No implementa el ticket. |
| Git flow | [`booqi-git-flow`](../.cursor/agents/booqi-git-flow.md) | El único rol que hace commit, push y abre el PR. Un commit por ticket, mensaje concreto. |

El protocolo de estados está en [`PROTOCOL.md`](PROTOCOL.md). Lo que esta mesa
todavía no cubre está en [`GAPS.md`](GAPS.md).

## Cómo entra un pedido

1. El pedido llega al arquitecto. Lo acepta. No pide confirmación del plan si
   `docs/DOMAIN.md` y el flow doc del contexto ya responden.
2. El arquitecto escribe un archivo por tarea en [`backlog/tickets/`](backlog/tickets/)
   y una fila en [`backlog/INDEX.md`](backlog/INDEX.md). Estado inicial: `to-do`.
3. Delega el primer ticket que no depende de otro. El rol dueño lo pasa a
   `in-progress` cuando empieza.
4. Al terminar su parte, el dueño lo pasa a `in-review`. Calidad lo revisa.
5. Si la revisión pasa, el ticket queda `ready-for-test`. El verificador del
   ticket corre `scripts/verify.sh` y pega el `RESULT`.
6. Con `RESULT: OK`, git-flow hace el único commit, pushea y abre el PR. Luego
   marca `done`.
7. Nadie mergea a `main`. Eso sí se deja a una persona.

`BACKLOG.md` en la raíz es histórico. Los tickets nuevos de la mesa no se
escriben ahí.
