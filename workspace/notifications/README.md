# Notificaciones al arquitecto

Un archivo por cambio de estado. El nombre es el contrato:

`T-001-in-progress-20261203-2130.md`

`T-001` es el ticket, después el estado de llegada, después la fecha y hora
local `YYYYMMDD-HHMM`. Si dos roles escriben en el mismo minuto, el segundo
agrega `-2` antes de `.md`.

El cuerpo está en [`../PROTOCOL.md`](../PROTOCOL.md). El arquitecto lee esta
carpeta, actualiza el índice y archiva la notificación moviéndola a
`archive/` cuando ya reconcilió el tablero. No se borra.
