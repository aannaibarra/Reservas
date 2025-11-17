package reservas.flota;
import java.util.ArrayList;
import java.util.List;

import reservas.flota.excepciones.VehiculoExistenteException;
import reservas.flota.excepciones.VehiculoInexistenteException;
import reservas.flota.mantenimiento.Mantenimiento;

public class Flota {
    private List<Vehiculo> vehiculos;
    private List<Mantenimiento> mantenimientos;


    public Flota() {
        this.vehiculos = new ArrayList<>();
        this.mantenimientos = new ArrayList<>();
    }

    public void agregarVehiculo(Vehiculo vehiculo) throws VehiculoExistenteException {
        if (this.vehiculos.contains(vehiculo)) {
            throw new VehiculoExistenteException("Ya existe un vehículo con la patente: " + vehiculo.getPatente());
        }
        this.vehiculos.add(vehiculo);
    }

    private Vehiculo buscarVehiculo(String patente) throws VehiculoInexistenteException {
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getPatente().equals(patente)) {
                return vehiculo;
            }
        }
        throw new VehiculoInexistenteException("No se encontró ningún vehículo con dicha patente");
    }

    public void eliminarVehiculo(String patente) throws VehiculoInexistenteException {
        Vehiculo vehiculoAEliminar = this.buscarVehiculo(patente);
        this.vehiculos.remove(vehiculoAEliminar);
    }

    public void cambiarEstadoVehiculo(String patente, EstadoVehiculo nuevoEstado) throws VehiculoInexistenteException {
        if (nuevoEstado == null) {
             throw new IllegalArgumentException("El nuevo estado no puede ser nulo.");
        }
        Vehiculo vehiculo = buscarVehiculo(patente);
        vehiculo.setEstado(nuevoEstado);
    }

    public int cantidadDeVehiculos() {
        return this.vehiculos.size();
    }

    public List<Vehiculo> listarVehiculosPorEstado(EstadoVehiculo estado) {
        if (estado == null) {
             throw new IllegalArgumentException("El estado a buscar no puede ser nulo.");
        }
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getEstado() == estado) {
                resultado.add(vehiculo);
            }
        }
        return resultado;
    }

    public List<Vehiculo> getVehiculosDisponibles() {
       return listarVehiculosPorEstado(EstadoVehiculo.DISPONIBLE);
    }

    public List<Vehiculo> getTodosLosVehiculos() {
        return new ArrayList<>(this.vehiculos);
    }

    public void registrarMantenimiento(Mantenimiento m) {
        if (m == null) return;
        this.mantenimientos.add(m);
    }

    public List<Mantenimiento> historialPorVehiculo(String patente) {
        List<Mantenimiento> resultado = new ArrayList<>();
        for (Mantenimiento m : mantenimientos) {
            if (m.getVehiculo().getPatente().equals(patente)) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    public List<Mantenimiento> mantenimientosActivos() {
        List<Mantenimiento> activos = new ArrayList<>();
        for (Mantenimiento m : mantenimientos) {
            if (m.estaAbierto()) {
                activos.add(m);
            }
        }
        return activos;
    }

  
}
