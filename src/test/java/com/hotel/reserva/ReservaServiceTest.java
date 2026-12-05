package com.hotel.reserva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReservaServiceTest {

    @Test
    public void validarHabitacionNumeroInvalido() {
        ReservaService service = new ReservaService();
        String resultado = service.validarHabitacion("400");
        assertEquals("Ingrese una habitación valida", resultado);
    }
}