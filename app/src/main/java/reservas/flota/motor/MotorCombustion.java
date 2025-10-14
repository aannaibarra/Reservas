package reservas.flota.motor;

public class MotorCombustion implements Motor {
    @Override
    public String getTipo(){
        return "Combustion";
    }

    @Override
    public void arrancar(){
    }
}
