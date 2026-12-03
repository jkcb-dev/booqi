# Agent brief template

The role prompt already lives in `.cursor/agents/<nombre>.md`. Cursor loads
it when Clara invokes that subagent by name (`/nara`, `/lina`, …). The brief is only this ticket.

```
Ticket: workspace/backlog/tickets/T-NNN-<slug>.md
Worktree: `../Booqi-wt/T-NNN`, branch `feature/T-NNN-<slug>`, from origin/main.
The owner creates it. Vera, Nora, Rita, and Lía use that same path, one at a time.
Leo has none. Start every command with `cd <that path> &&`. Copy `local.properties`
from the main clone. Don't touch other worktrees. Don't launch another subagent;
return to Clara (`/clara`).
Read: workspace/PROTOCOL.md, docs/DEVELOPMENT.md, the ticket, <the doc § it implements>.
Orient with graphify (query/explain), find users of a type with grep (docs/DEVELOPMENT.md § Reading the code), then read only what you need.
Decisions already made (follow them): <bullets — copied from the ticket, not re-asked>.
Out of scope / don't touch: <files other parallel tickets own>.
Done: write your section of the ticket and the notification, then stop.
Implementer → in-review. Vera → ready-for-test, or stay in-review when
Nora is required. Nora → ready-for-test. Rita → stay in ready-for-test
and say aceptado. Lía → PR open, still ready-for-test. Leo → done, or
blocked when a check fails. Do not commit unless you are Lía (`/lia`).
`scripts/verify.sh <modules>` prints RESULT: OK before in-review when the ticket
requires it. Report < 200 words (what you did, the new state, deviations).
```
