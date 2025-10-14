package reservas.flota;

import reservas.flota.motor.Motor;

public class Camioneta extends Vehiculo{
    private double capacidadDeCargaKg;

     public Camioneta(String patente, String marca, String modelo, double capacidadDeCargaKg, Motor motor){
        super(patente, marca, modelo, motor);
        this.capacidadDeCargaKg = capacidadDeCargaKg;
    }

    public double getCapacidadDeCargaKg(){
        return capacidadDeCargaKg;
    }

    public void setCapacidadDeCargaKg(double capacidadDeCargaKg){
        this.capacidadDeCargaKg = capacidadDeCargaKg;
    }
}
