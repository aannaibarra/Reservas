package reservas.cliente.excepciones;

public class ClienteExistenteException extends Exception {
    public ClienteExistenteException(String mensaje){
        super(mensaje);
    }
}
