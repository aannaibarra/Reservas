package reservas.reserva;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

import reservas.cliente.Cliente;
import reservas.flota.Vehiculo;
public class Reserva {
    private Vehiculo vehiculo;
    private Cliente cliente;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private EstadoReserva estado;
    private BigDecimal costoTotal; // Usando BigDecimal
    public Reserva(Vehiculo vehiculo, Cliente cliente, LocalDate fechaInicio, LocalDate fechaFin) {
        this.vehiculo = vehiculo;
        this.cliente = cliente;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = EstadoReserva.PENDIENTE; // Las reservas siempre empiezan como PENDIENTE
        this.costoTotal = BigDecimal.ZERO;    // El costo se inicializa en 0
    }
    public Vehiculo getVehiculo() {
        return vehiculo;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public LocalDate getFechaInicio() {
        return fechaInicio;
    }
    public LocalDate getFechaFin() {
        return fechaFin;
    }
    public EstadoReserva getEstado() {
        return estado;
    }
    public BigDecimal getCostoTotal() {
        return costoTotal;
    }
    public void setEstado(EstadoReserva estado) {
        this.estado = estado;
    }
    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; 
        if (obj == null || getClass() != obj.getClass()) return false;
        Reserva reserva = (Reserva) obj;
        return Objects.equals(vehiculo, reserva.vehiculo) && 
               Objects.equals(cliente, reserva.cliente) &&
               Objects.equals(fechaInicio, reserva.fechaInicio);
    }
    @Override
    public int hashCode() {
        return Objects.hash(vehiculo, cliente, fechaInicio);
    }
}
