# Agent brief template

The role prompt already lives in `.cursor/agents/booqi-<role>.md`. Cursor loads
it when the architect invokes that subagent. The brief is only this ticket.

```
Ticket: workspace/backlog/tickets/T-NNN-<slug>.md
Worktree: work ONLY in /Users/joco03/projekt-ia-p/Booqi-wt/T-NNN (branch feature/T-NNN-<slug>,
from origin/main, local.properties copied); start every command with `cd <that path> &&`.
Don't touch other worktrees. Don't launch another subagent; return to booqi-architect.
Read: workspace/PROTOCOL.md, docs/DEVELOPMENT.md, the ticket, <the doc § it implements>.
Orient with graphify (query/explain), find users of a type with grep (docs/DEVELOPMENT.md § Reading the code), then read only what you need.
Decisions already made (follow them): <bullets — copied from the ticket, not re-asked>.
Out of scope / don't touch: <files other parallel tickets own>.
Done: write your section of the ticket and the notification, then stop.
Implementer → in-review. code-quality → ready-for-test, or stay in-review when
security is required. security → ready-for-test. qa → stay in ready-for-test
and say aceptado. git-flow → PR open, still ready-for-test. ci → done, or
blocked when a check fails. Do not commit unless you are booqi-git-flow.
`scripts/verify.sh <modules>` prints RESULT: OK before in-review when the ticket
requires it. Report < 200 words (what you did, the new state, deviations).
```
