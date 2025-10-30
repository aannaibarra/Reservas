package reservas.reserva.excepciones;

public class InconsistenciaSistemaException extends Exception {
    public InconsistenciaSistemaException(String mensaje) {
        super(mensaje);
    }

    public InconsistenciaSistemaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
