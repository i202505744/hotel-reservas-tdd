package com.hotel.reserva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;

public class ReservaServiceTest {

    @Test
    public void validarHabitacionNumeroInvalido() {
        ReservaService service = new ReservaService();
        String resultado = service.validarHabitacion("400");
        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    public void validarNombreClienteInvalido() {
        ReservaService service = new ReservaService();
        String resultado = service.validarNombreCliente("Ana");
        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );
    }

    @Test
    public void validarFechaReservaInvalida() {
        ReservaService service = new ReservaService();
        LocalDate fecha = LocalDate.now().minusDays(1);
        String resultado = service.validarFechaReserva(fecha);
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    public void validarDatosRequeridos() {
        ReservaService service = new ReservaService();
        String resultado = service.validarDatosRequeridos(
                "",
                "Juan",
                LocalDate.now().plusDays(1)
        );
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    public void registrarReservaExitosa() {
        ReservaService service = new ReservaService();
        String resultado = service.registrarReserva(
                "205",
                "Juan Perez",
                LocalDate.now().plusDays(1)
        );
        assertEquals("El registro ha sido exitoso", resultado);
    }
}