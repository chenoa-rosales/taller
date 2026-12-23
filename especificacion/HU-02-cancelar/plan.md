# Plan técnico · HU-02

## Decisiones

* Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`
* Cómo se obtiene la hora actual (ver principio 6 de la constitución): Se recibe como parámetro (`LocalDateTime ahora`) en el método `cancelar`, nunca usando `LocalDateTime.now()`.
* Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09):
  * `CA-09` (reserva inexistente): `IllegalArgumentException`
  * `CA-07` (cancelación tardía) y `CA-08` (reserva de otra persona): `IllegalStateException`
* Constante `HORAS_ANTICIPACION_CANCELACION = 1` para evitar números mágicos en el código.

## Pruebas

* Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`, con al menos una prueba por criterio (`CA-06` a `CA-09`).
