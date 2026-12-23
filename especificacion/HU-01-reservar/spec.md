# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva vigente **para** liberar el laboratorio cuando ya no lo necesite.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado que un estudiante tiene una reserva activa, cuando la cancela con al menos 1 hora de anticipación antes del inicio (exactamente 1 hora antes sí se puede), entonces la reserva se elimina, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado que un estudiante tiene una reserva activa, cuando intenta cancelarla con menos de 1 hora de anticipación antes del inicio, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado una reserva registrada a nombre de un estudiante, cuando otro estudiante distinto intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe en el sistema, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Modificar el horario o laboratorio de una reserva existente (debe cancelarse y crearse una nueva).
