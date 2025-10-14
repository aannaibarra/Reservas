package reservas.flota.motor;

import reservas.flota.VehiculoElectrico;

public class MotorElectrico implements Motor, VehiculoElectrico{
    private int autonomiaKm;

    public MotorElectrico(int autonomiaKm){
        this.autonomiaKm = autonomiaKm;
    }

    @Override
    public String getTipo(){
        return "Eléctrico";
    }

    @Override
    public void arrancar(){
    }

    @Override
    public int getAutonomia(){
        return this.autonomiaKm;
    }

    @Override 
    public void cargarBateria(){
    }
}
