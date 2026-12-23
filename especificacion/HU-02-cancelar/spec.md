# HU-02 · Cancelar una reserva

Como estudiante quiero cancelar una reserva vigente para liberar el laboratorio cuando ya no lo necesite.

## Criterios de aceptación

* **CA-06 · Cancelación a tiempo.** Dado que un estudiante tiene una reserva activa, cuando la cancela con anticipación, entonces la reserva se elimina. [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?] [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
* **CA-07 · Cancelación tardía.** Dado que un estudiante tiene una reserva activa, cuando intenta cancelarla fuera del tiempo mínimo permitido, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».
* **CA-08 · Reserva de otra persona.** Dado una reserva registrada a nombre de un estudiante, cuando otro estudiante distinto intenta cancelarla, entonces el sistema rechaza la cancelación. [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]
* **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe en el sistema, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».

## Fuera de alcance

* Modificar el horario o laboratorio de una reserva existente (debe cancelarse y crearse una nueva).
