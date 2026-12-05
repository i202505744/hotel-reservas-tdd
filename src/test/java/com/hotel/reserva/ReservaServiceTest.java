package com.hotel.reserva;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;


@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @InjectMocks
    private ReservaService service;

    @Test
    public void validarHabitacionNumeroInvalido() {
        String resultado = service.validarHabitacion("400");
        assertEquals("Ingrese una habitación valida", resultado);
    }

    @Test
    public void validarNombreClienteInvalido() {
        String resultado = service.validarNombreCliente("Ana");
        assertEquals(
                "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                resultado
        );
    }

    @Test
    public void validarFechaReservaInvalida() {
        LocalDate fecha = LocalDate.now().minusDays(1);
        String resultado = service.validarFechaReserva(fecha);
        assertEquals("Debe ingresar una fecha valida", resultado);
    }

    @Test
    public void validarDatosRequeridos() {
        String resultado = service.validarDatosRequeridos(
                "",
                "Juan",
                LocalDate.now().plusDays(1)
        );
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }

    @Test
    public void registrarReservaExitosa() {
        String resultado = service.registrarReserva(
                "205",
                "Juan Perez",
                LocalDate.now().plusDays(1)
        );
        assertEquals("El registro ha sido exitoso", resultado);
        verify(reservaRepository).guardar("205", "Juan Perez", LocalDate.now().plusDays(1));
    }
}