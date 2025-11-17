package reservas.reserva;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import reservas.cliente.Cliente;
import reservas.flota.EstadoVehiculo;
import reservas.flota.Vehiculo;
import reservas.flota.mantenimiento.Mantenimiento;
import reservas.reserva.costo.ServicioExtra;
import reservas.reserva.costo.promociones.Promocion;


public class Reserva {
    private Vehiculo vehiculo;
    private Cliente cliente;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private EstadoReserva estado;
    
    private BigDecimal costoBase; 
    private BigDecimal costoTotal; 
    
    private List<ServicioExtra> extras;
    private List<Promocion> promociones;

    public Reserva(Vehiculo vehiculo, Cliente cliente, LocalDate fechaInicio, LocalDate fechaFin) {
        this.vehiculo = vehiculo;
        this.cliente = cliente;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = EstadoReserva.PENDIENTE; 
  
        this.costoBase = BigDecimal.ZERO; 
        this.costoTotal = BigDecimal.ZERO;    
        this.extras = new ArrayList<>();
        this.promociones = new ArrayList<>();
    }

    public Vehiculo getVehiculo() { return vehiculo; }
    public Cliente getCliente() { return cliente; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public EstadoReserva getEstado() { return estado; }
    public BigDecimal getCostoTotal() { return costoTotal; }
    public BigDecimal getCostoBase() { return costoBase; } 
    public List<ServicioExtra> getExtras() { return new ArrayList<>(extras); } 
    public List<Promocion> getPromociones() { return new ArrayList<>(promociones); } 
    
    public void confirmar() {
        vehiculo.rentar();
        this.estado = EstadoReserva.CONFIRMADA;
    }

    public void cancelar() {
        if (this.estado == EstadoReserva.CONFIRMADA) {
            vehiculo.disponibilizar();
        }
        this.estado = EstadoReserva.CANCELADA;
    }

    public void finalizar() {
        vehiculo.disponibilizar();  
        this.estado = EstadoReserva.FINALIZADA;
    }


    public void setCostoBase(BigDecimal costoBase) {
        this.costoBase = costoBase;
        this.costoTotal();
    }
    
    public void agregarServicioExtra(ServicioExtra extra) {
        this.extras.add(extra);
        this.costoTotal();
    }

    public void aplicarPromocion(Promocion promocion) {
        this.promociones.add(promocion);
        this.costoTotal();
    }
    
    private void costoTotal() {
        BigDecimal total = this.costoBase; 

        for (ServicioExtra extra : this.extras) {
           
            total = total.add(extra.calcularCosto(this)); 
        }

        for (Promocion promo : this.promociones) {
            total = total.subtract(promo.calcularDescuento(this)); 
        }

        if (total.compareTo(BigDecimal.ZERO) < 0) {
            total = BigDecimal.ZERO;
        }

        this.costoTotal = total;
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

    public Mantenimiento finalizarYGenerarMantenimiento() {
        finalizar();
        vehiculo.setEstado(EstadoVehiculo.MANTENIMIENTO);
        return new Mantenimiento(vehiculo, LocalDate.now());
    }

}