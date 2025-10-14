package reservas.flota;

import reservas.flota.motor.Motor;

public class Auto extends Vehiculo {
    private int cantidadDePuertas;
    
    public Auto(String patente, String marca, String modelo, int cantidadDePuertas, Motor motor) {
        super(patente, marca, modelo, motor);
        this.cantidadDePuertas = cantidadDePuertas;
    }
    
    public int getCantidadDePuertas(){
        return cantidadDePuertas;
    }

    public void setCantidadDePuertas(int cantidadDePuertas){
        this.cantidadDePuertas = cantidadDePuertas;
    }
}
