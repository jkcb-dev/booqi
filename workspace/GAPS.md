# Lo que falta para que la mesa rinda

## Hecho

1. `cursor/agent-workspace-mesa-ad95` está en `main`. Llegó por squash en
   el PR #76, commit `cdcc932`. Un worktree desde `origin/main` ya ve
   `.cursor/agents/` y `workspace/`.
2. La copia viva del ticket es `../Booqi-wt/<id>/`. Clara lee y actualiza
   el índice ahí. Está en `workspace/PROTOCOL.md`, sección "Dónde está el
   ticket vivo".
3. Este repo no tiene `.github/workflows/`, así que `ci` es no. Leo entra
   solo cuando un ticket diga `ci: sí`. T-011, T-014 y T-015 ya dicen `ci: no`.

4. Clara encadena las compuertas en el mismo turno. `qa` es no si el ticket
   no trae escenario, pantalla o doc de diseño. T-014 quedó en `qa: no`.
   El Encargo trae como máximo cuatro archivos y la decisión ya tomada.
   En el camino feliz Clara ejecuta la lista de Lía. Lo que escriben los
   agentes va en inglés. El día está en `workspace/log/<ddmmyyyy>/log.md`.

## Siguiente

T-014 (esquema SQLDelight) está en `to-do` con Encargo para Nara. T-011 y
T-015 no se abren hasta que T-014 esté `done`. T-011 sigue con `qa: sí`
porque apunta a un grupo del flow del cliente.

Cuando se pida GitHub Actions, ese pedido es un ticket propio. Agrega el
workflow, y a partir de ahí `ci` vuelve a sí y solo Leo pone `done`.
