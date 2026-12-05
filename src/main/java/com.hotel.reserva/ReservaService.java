package com.hotel.reserva;

public class ReservaService {

    public String validarHabitacion(String numeroHabitacion) {
        if (!numeroHabitacion.matches("[123][0-9]{2}")) {
            return "Ingrese una habitación valida";
        }

        return "Habitación válida";
    }

    public String validarNombreCliente(String nombreCliente) {
        return null;
    }
}