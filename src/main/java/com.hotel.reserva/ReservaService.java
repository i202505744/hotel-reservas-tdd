package com.hotel.reserva;

import java.time.LocalDate;

public class ReservaService {

    private ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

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
        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        return "Fecha válida";
    }

    public String validarDatosRequeridos( String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.trim().isEmpty()
                || nombreCliente == null || nombreCliente.trim().isEmpty()
                || fechaReserva == null) {

            return "Debe ingresar los datos requeridos";
        }

        return "Datos completos";
    }

    public String registrarReserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        String campos = validarDatosRequeridos( numeroHabitacion, nombreCliente, fechaReserva);

        if (!campos.equals("Datos completos")) {
            return campos;
        }
        String habitacion = validarHabitacion(numeroHabitacion);

        if (!habitacion.equals("Habitación válida")) {
            return habitacion;
        }
        String nombre = validarNombreCliente(nombreCliente);

        if (!nombre.equals("Nombre válido")) {
            return nombre;
        }
        String fecha = validarFechaReserva(fechaReserva);

        if (!fecha.equals("Fecha válida")) {
            return fecha;
        }

        reservaRepository.guardar(numeroHabitacion, nombreCliente, fechaReserva);

        return "El registro ha sido exitoso";
    }
}