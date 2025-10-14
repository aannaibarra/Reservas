package reservas.flota;
import java.util.ArrayList;

import reservas.flota.excepciones.VehiculoExistenteException;
import reservas.flota.excepciones.VehiculoInexistenteException;

public class Flota {
    private ArrayList<Vehiculo> vehiculos;

    public Flota() {
        this.vehiculos = new ArrayList<>();
    }

    public void agregarVehiculo(Vehiculo vehiculo) throws VehiculoExistenteException {
        if (this.vehiculos.contains(vehiculo)) {
            throw new VehiculoExistenteException("Ya existe un vehículo con la patente: " + vehiculo.getPatente());
        }
        this.vehiculos.add(vehiculo);
    }

    public Vehiculo buscarVehiculo(String patente) throws VehiculoInexistenteException {
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getPatente().equals(patente)) {
                return vehiculo;
            }
        }
        throw new VehiculoInexistenteException("No se encontró ningún vehículo con dicha patente");
    }

    public int cantidadDeVehiculos() {
        return this.vehiculos.size();
    }

    public ArrayList<Vehiculo> getVehiculosDisponibles() {
        ArrayList<Vehiculo> disponibles = new ArrayList<>();
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.isDisponible()) {
                disponibles.add(vehiculo);
            }
        }
        return disponibles;
    }
}
