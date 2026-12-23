package reservas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;

import org.junit.Test;

/** Pruebas de la HU-02 · Cancelar una reserva. */
public class CancelarTest {

    private final ServicioReservas servicio = new ServicioReservas();
    private final LocalDateTime jueves9am = LocalDateTime.of(2026, 12, 10, 9, 0);

    @Test
    public void cancelarConAnticipacionLiberaElLaboratorio() {
        // Verifica: CA-06
        // Dado que Ana tiene una reserva el jueves a las 09:00
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 2);
        // Cuando la cancela el jueves a las 08:00 (exactamente 1 hora antes)
        servicio.cancelar(r.getId(), "ana", jueves9am.minusHours(1));
        // Entonces la reserva desaparece, el laboratorio queda libre y ya no cuenta para su límite
        assertNull(servicio.buscar(r.getId()));
        assertTrue(servicio.estaLibre("LAB-1", jueves9am, jueves9am.plusHours(2)));
        assertTrue(servicio.reservasDe("ana").isEmpty());
    }

    @Test
    public void cancelarTardeSeRechaza() {
        // Verifica: CA-07
        // Dado que Ana tiene una reserva el jueves a las 09:00
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 2);
        // Cuando intenta cancelarla 59 minutos antes (menos de 1 hora de anticipación)
        IllegalStateException ex = assertThrows(
            IllegalStateException.class,
            () -> servicio.cancelar(r.getId(), "ana", jueves9am.minusMinutes(59))
        );
        // Entonces el sistema rechaza la cancelación con el mensaje exacto
        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación", ex.getMessage());
    }

    @Test
    public void cancelarReservaDeOtroSeRechaza() {
        // Verifica: CA-08
        // Dado que Ana tiene una reserva el jueves a las 09:00
        Reserva r = servicio.reservar("ana", "LAB-1", jueves9am, 2);
        // Cuando Luis intenta cancelarla con anticipación
        IllegalStateException ex = assertThrows(
            IllegalStateException.class,
            () -> servicio.cancelar(r.getId(), "luis", jueves9am.minusHours(2))
        );
        // Entonces el sistema rechaza la cancelación con el mensaje exacto
        assertEquals("Solo quien hizo la reserva puede cancelarla", ex.getMessage());
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        // Dado un identificador de reserva que no existe (999)
        // Cuando un estudiante intenta cancelarla
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> servicio.cancelar(999, "ana", jueves9am.minusHours(2))
        );
        // Entonces el sistema rechaza la cancelación con el mensaje exacto
        assertEquals("La reserva no existe", ex.getMessage());
    }
}
