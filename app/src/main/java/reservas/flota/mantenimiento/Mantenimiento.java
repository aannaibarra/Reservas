package reservas.flota.mantenimiento;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import reservas.flota.Vehiculo;

public class Mantenimiento {

    private Vehiculo vehiculo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin; 
    private List<Service> servicios;

    public Mantenimiento(Vehiculo vehiculo, LocalDate fechaInicio) {
        this.vehiculo = vehiculo;
        this.fechaInicio = fechaInicio;
        this.fechaFin = null;
        this.servicios = new ArrayList<>();
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public boolean estaAbierto() {
        return this.fechaFin == null;
    }

    public void cerrar(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public void agregarService(Service service) {
        servicios.add(service);
    }

    public List<Service> getServicios() {
        return Collections.unmodifiableList(servicios);
    }
}
