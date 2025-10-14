package reservas.flota.mantenimiento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import reservas.flota.Vehiculo;

public class Mantenimiento {

    private List<Service> servicios;

    public Mantenimiento() {
        this.servicios = new ArrayList<>();
    }

    // para agregar un nuevo service a la lista
    public void agregarService(Service service) {
        this.servicios.add(service);
    }

    // para devolver la lista de servicios 
    public List<Service> getServicios() {
        return Collections.unmodifiableList(servicios);
    }

    //para buscar servicios
    public List<Service> getServiciosPorVehiculo(Vehiculo vehiculo) {
        List<Service> resultado = new ArrayList<>();
        for (Service s : servicios) {
            if (s.getVehiculo().equals(vehiculo)) {
                resultado.add(s);
            }
        }
        return resultado;
    }

    public int cantidadDeServicios() {
        return servicios.size();
    }
}

