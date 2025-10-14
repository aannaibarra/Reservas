package reservas.flota.mantenimiento;

import reservas.flota.Vehiculo;

public class Service {
    private Vehiculo vehiculo; 
    private String fecha;
    private String descripcion;

    public Service(Vehiculo vehiculo, String fecha, String descripcion){
        this.vehiculo = vehiculo;
        this.fecha = fecha;
        this.descripcion = descripcion;
    }

    public Vehiculo getVehiculo(){
        return vehiculo;
    }

    public String getFecha(){
        return fecha;
    }

    public String getDescripcion(){
        return descripcion;
    }

    //pensamos en un Service sin posibles modificaciones, como un registro inmutable, por eso no tiene setters
}
