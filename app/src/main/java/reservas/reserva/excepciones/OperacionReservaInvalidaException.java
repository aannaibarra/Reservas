package reservas.reserva.excepciones;

public class OperacionReservaInvalidaException extends Exception {
    public OperacionReservaInvalidaException(String mensaje) {
        super(mensaje);
    }
}