# Lo que falta para que la mesa rinda

## Hecho

1. `cursor/agent-workspace-mesa-ad95` está en `main`. Llegó por squash en
   el PR #76, commit `cdcc932`. Un worktree desde `origin/main` ya ve
   `.cursor/agents/` y `workspace/`.
2. La copia viva del ticket es `../Booqi-wt/<id>/`. Clara lee y actualiza
   el índice ahí. Está en `workspace/PROTOCOL.md`, sección "Dónde está el
   ticket vivo".
3. Este repo no tiene `.github/workflows/`, así que `ci` es no. Lía publica
   y marca `done` con "sin checks". Leo entra solo cuando un ticket diga
   `ci: sí`. T-011, T-014 y T-015 ya dicen `ci: no`.

## Siguiente

T-014 (esquema SQLDelight) está en `to-do` con Encargo para Nara. T-011 y
T-015 no se abren hasta que T-014 esté `done`.

Cuando se pida GitHub Actions, ese pedido es un ticket propio. Agrega el
workflow, y a partir de ahí `ci` vuelve a sí y solo Leo pone `done`.
