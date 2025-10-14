package reservas.flota;

import reservas.flota.motor.Motor;

public class Bicicleta extends Vehiculo {
    private String numeroDeRodado;
    public Bicicleta(String patente, String marca, String modelo, String numeroDeRodado, Motor motor){
        super(patente, marca, modelo, motor);
        this.numeroDeRodado = numeroDeRodado;
    }

    public String getNumeroDeRodado(){
        return numeroDeRodado;
    }

    public void setNumeroDeRodado(String numeroDeRodado){
        this.numeroDeRodado = numeroDeRodado;
    }
}
