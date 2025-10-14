package reservas.flota;

import reservas.flota.motor.Motor;

public class SUV extends Vehiculo {
    private String tipoDeTraccion;

    public SUV (String patente, String marca, String modelo, String tipoDeTraccion, Motor motor){
        super(patente, marca, modelo, motor);
        this.tipoDeTraccion = tipoDeTraccion;
    }

    public String getTipoDeTraccion(){
        return tipoDeTraccion;
    }

    public void setTipoDeTraccion(String tipoDeTraccion){
        this.tipoDeTraccion = tipoDeTraccion;
    }
}
