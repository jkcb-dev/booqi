> **Retirada.** El estado vive en GitHub Issues y los roles en `AGENTS.md`. Se conserva como historial.

# Mesa de trabajo

Los agentes de Booqi no se coordinan por chat. Se coordinan por archivos de este
directorio. El arquitecto acepta el pedido, lo traduce al dominio y reparte un
ticket por tarea. Cada rol arranca y cierra su parte moviendo el estado del
ticket y dejando una notificación.

## Quién hace qué

Son subagentes de Cursor en [`.cursor/agents/`](../.cursor/agents). Se invocan
por el nombre que eligieron: `/clara`, `/nara`, `/lina`, `/noa`, `/iris`,
`/vera`, `/nora`, `/rita`, `/lia` y `/leo`. Lía se escribe sin tilde en el
comando. El modelo es `inherit`: usan el mismo modelo que quien los delega.

| Nombre | Rol | Responsabilidad |
|---|---|---|
| Clara ([`clara`](../.cursor/agents/clara.md)) | Arquitecta | Analiza el dominio, escribe el backlog, delega, y además implementa el esqueleto: módulos Gradle, Koin, `Navigator`/`Destination`, convenciones. Carta: [`architect/CHARTER.md`](architect/CHARTER.md). |
| Nara ([`nara`](../.cursor/agents/nara.md)) | Domain & Data | Entidades, casos de uso, repositorios, datasources, DTOs. Sin UI. |
| Lina ([`lina`](../.cursor/agents/lina.md)) | Compose UI | Design system y la tríada MVI de cada pantalla. Habla con el dominio solo por casos de uso. |
| Noa ([`noa`](../.cursor/agents/noa.md)) | Platform Integration | `androidApp` / `iosApp`, `expect`/`actual`, SDKs de plataforma. Corre al final del slice y lo demuestra con un build real. |
| Iris ([`iris`](../.cursor/agents/iris.md)) | Diseño | Actualiza `docs/design` desde una referencia que ya existe. No escribe Compose ni inventa pantallas. |
| Vera ([`vera`](../.cursor/agents/vera.md)) | Calidad de código | Revisa el diff contra las reglas de KMP, Compose, MVI y DDD de este repo. No implementa el ticket. |
| Nora ([`nora`](../.cursor/agents/nora.md)) | Seguridad | Revisa auth, RLS, secretos, Supabase y los SDK de identidad. No opina de estilo. |
| Rita ([`rita`](../.cursor/agents/rita.md)) | QA | Recorre los escenarios Gherkin del ticket. No se conforma con que compile. |
| Lía ([`lia`](../.cursor/agents/lia.md)) | Git flow | El único rol que hace commit, push y abre el PR. Un commit por ticket, mensaje concreto. |
| Leo ([`leo`](../.cursor/agents/leo.md)) | CI | Entra solo si el ticket dice `ci: sí`. En verde marca `done`. En rojo, `blocked`. No arregla el código. |

El protocolo de estados está en [`PROTOCOL.md`](PROTOCOL.md). Lo que esta mesa
todavía no cubre está en [`GAPS.md`](GAPS.md). El día, quién empezó y quién
terminó, está en [`log/`](log/README.md): una carpeta `ddmmyyyy` y una tabla.

## Cómo entra un pedido

1. El pedido llega al arquitecto. Lo acepta. No pide confirmación del plan si
   `docs/DOMAIN.md` y el flow doc del contexto ya responden.
2. El arquitecto escribe un archivo por tarea en [`backlog/tickets/`](backlog/tickets/)
   y una fila en [`backlog/INDEX.md`](backlog/INDEX.md). Estado inicial: `to-do`.
3. Delega el primer ticket que no depende de otro. El rol dueño lo pasa a
   `in-progress` cuando empieza.
4. Al terminar su parte, el dueño lo pasa a `in-review` con el `RESULT:` si
   el ticket exige build.
5. El arquitecto lanza solo las compuertas en `sí`, en orden: calidad,
   seguridad, QA. QA acepta y el ticket sigue en `ready-for-test`.
6. Clara no suelta el turno entre compuertas. En el camino feliz ella misma
   hace el commit, el push y el PR, y marca `done` con `no checks`. Lía entra
   si hay más de un commit, un `--force-with-lease`, o un conflicto.
7. Con `ci` en sí, Leo lee los checks. En verde marca `done`. Si uno falla,
   `blocked`, con el check y la causa.
8. Nadie mergea a `main`. Eso sí se deja a una persona.

`BACKLOG.md` en la raíz es histórico. Los tickets nuevos de la mesa no se
escriben ahí.
