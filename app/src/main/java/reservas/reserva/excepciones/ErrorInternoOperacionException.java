package reservas.reserva.excepciones;

public class ErrorInternoOperacionException extends Exception {
    public ErrorInternoOperacionException(String mensaje) {
        super(mensaje);
    }

    public ErrorInternoOperacionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
