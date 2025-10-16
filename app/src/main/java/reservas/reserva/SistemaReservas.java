package reservas.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import reservas.cliente.Cliente;
import reservas.flota.Vehiculo;
import reservas.reserva.excepciones.VehiculoNoDisponibleException;
import reservas.reserva.excepciones.FechasInvalidasException;

public class SistemaReservas {
    private List<Reserva> reservas;

    public SistemaReservas() {
        this.reservas = new ArrayList<>();
    }

    // 1. CREACIÓN DE RESERVAS 

    public Reserva crearReserva(Vehiculo vehiculo, Cliente cliente, LocalDate fechaInicio, LocalDate fechaFin, BigDecimal tarifaDiaria) throws VehiculoNoDisponibleException, FechasInvalidasException { 

        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            throw new FechasInvalidasException("Las fechas proporcionadas son inválidas...");
        }    
        if (!verificarDisponibilidad(vehiculo, fechaInicio, fechaFin)) {
            throw new VehiculoNoDisponibleException("El vehículo " + vehiculo.getPatente() + " no está disponible...");
        }

        Reserva nuevaReserva = new Reserva(vehiculo, cliente, fechaInicio, fechaFin);
        
        // Cálculo del costo base 
       BigDecimal costo = calcularCostoBase(tarifaDiaria, fechaInicio, fechaFin);
        nuevaReserva.setCostoTotal(costo);

        this.reservas.add(nuevaReserva);
        return nuevaReserva;
    }

    // 2. GESTIÓN DE ESTADOS

    public void confirmarReserva(Reserva reserva) {
        reserva.setEstado(EstadoReserva.CONFIRMADA);
    }
    

    public void cancelarReserva(Reserva reserva) {
        reserva.setEstado(EstadoReserva.CANCELADA);
    }

    public void finalizarReserva(Reserva reserva) {
        reserva.setEstado(EstadoReserva.FINALIZADA);
    }


    //  3. LÓGICA DE NEGOCIO Y CÁLCULOS 

    private boolean verificarDisponibilidad(Vehiculo vehiculo, LocalDate nuevaFechaInicio, LocalDate nuevaFechaFin) {
        for (Reserva existente : this.reservas) {
            // Solo nos importan las reservas del MISMO vehículo y que estén CONFIRMADAS.
            if (existente.getVehiculo().equals(vehiculo) && existente.getEstado() == EstadoReserva.CONFIRMADA) {
                // Se solapan si la fecha de inicio de la reserva existente es ANTES de la fecha de fin de la nueva,
                // Y la fecha de fin de la reserva existente es DESPUÉS de la fecha de inicio de la nueva.
                boolean seSolapan = existente.getFechaInicio().isBefore(nuevaFechaFin) &&
                                    existente.getFechaFin().isAfter(nuevaFechaInicio);

                if (seSolapan) {
                    return false; 
                }
            }
        }
        return true; 
    }


   private BigDecimal calcularCostoBase(BigDecimal tarifaDiaria, LocalDate fechaInicio, LocalDate fechaFin) {
        long numeroDeDias = ChronoUnit.DAYS.between(fechaInicio, fechaFin);

        if (numeroDeDias == 0) {
            numeroDeDias = 1;
        }

        BigDecimal diasComoBigDecimal = new BigDecimal(numeroDeDias);
        
        return tarifaDiaria.multiply(diasComoBigDecimal);
    }

    //  4. CONSULTAS 
    
    public List<Reserva> getTodasLasReservas() {
        return new ArrayList<>(this.reservas);
    }
}