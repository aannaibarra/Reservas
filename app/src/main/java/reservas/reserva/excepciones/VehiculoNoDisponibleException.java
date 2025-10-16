package reservas.reserva.excepciones;

public class VehiculoNoDisponibleException extends Exception {
    public VehiculoNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}