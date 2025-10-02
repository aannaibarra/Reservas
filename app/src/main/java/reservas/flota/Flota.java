package reservas.flota;

import java.util.ArrayList;

public class Flota {
    private ArrayList<Vehiculo> vehiculos;

    public Flota() {
        this.vehiculos = new ArrayList<>();
    }

    public boolean agregarVehiculo(Vehiculo vehiculo) {
        if (buscarVehiculo(vehiculo.getPatente()) != null) {
            return false; // patente duplicada
        }
        this.vehiculos.add(vehiculo);
        return true;
    }

    public Vehiculo buscarVehiculo(String patente) {
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getPatente().equals(patente)) {
                return vehiculo;
            }
        }
        return null; // si no existe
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
