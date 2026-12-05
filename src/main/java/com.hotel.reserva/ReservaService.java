package com.hotel.reserva;

import java.time.LocalDate;

public class ReservaService {

    public String validarHabitacion(String numeroHabitacion) {
        if (!numeroHabitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return "Habitación válida";
    }

    public String validarNombreCliente(String nombreCliente) {
        String nombre = nombreCliente.replaceAll("[^\\p{L}]", "");
        if (nombre.length() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        return "Nombre válido";
    }

    public String validarFechaReserva(LocalDate fechaReserva) {
        return null;
    }

}