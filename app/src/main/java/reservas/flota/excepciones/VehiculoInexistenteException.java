package reservas.flota.excepciones;

public class VehiculoInexistenteException extends Exception{
    public VehiculoInexistenteException(String mensaje){
        super(mensaje);
    }
}