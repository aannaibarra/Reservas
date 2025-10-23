package reservas.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import reservas.cliente.Cliente;
import reservas.flota.Vehiculo;
import reservas.reserva.costo.Tarifa;
import reservas.reserva.excepciones.FechasInvalidasException;
import reservas.reserva.excepciones.VehiculoNoDisponibleException;

public class SistemaReservas {
    private List<Reserva> reservas;

    public SistemaReservas() {
        this.reservas = new ArrayList<>();
    }

    public Reserva crearReserva(Vehiculo vehiculo, Cliente cliente, LocalDate fechaInicio, LocalDate fechaFin, Tarifa tarifaAplicable) throws VehiculoNoDisponibleException, FechasInvalidasException { 

        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            throw new FechasInvalidasException("Las fechas proporcionadas son inválidas...");
        }    
        if (!isDisponible(vehiculo, fechaInicio, fechaFin)) {
            throw new VehiculoNoDisponibleException("El vehículo " + vehiculo.getPatente() + " no está disponible...");
        }

        Reserva nuevaReserva = new Reserva(vehiculo, cliente, fechaInicio, fechaFin);
        
        BigDecimal costoBase = tarifaAplicable.calcularCostoBase(nuevaReserva); 
        
        nuevaReserva.setCostoBase(costoBase);

        this.reservas.add(nuevaReserva);
        return nuevaReserva;
    }

    public void confirmarReserva(Reserva reserva) {
        reserva.confirmar(); 
    }
    public void cancelarReserva(Reserva reserva) {
        reserva.cancelar();
    }
    public void finalizarReserva(Reserva reserva) {
        reserva.finalizar();
    }

    private boolean isDisponible(Vehiculo vehiculo, LocalDate nuevaFechaInicio, LocalDate nuevaFechaFin) {
        for (Reserva existente : this.reservas) {
            if (existente.getVehiculo().equals(vehiculo) && existente.getEstado() == EstadoReserva.CONFIRMADA) {
                boolean seSolapan = existente.getFechaInicio().isBefore(nuevaFechaFin) &&
                                    existente.getFechaFin().isAfter(nuevaFechaInicio);

                if (seSolapan) {
                    return false; 
                }
            }
        }
        return true; 
    }

    // CONSULTAS 
    public List<Reserva> getTodasLasReservas() {
        return new ArrayList<>(this.reservas);
    }
}