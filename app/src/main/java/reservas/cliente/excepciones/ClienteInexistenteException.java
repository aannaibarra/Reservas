package reservas.cliente.excepciones;

public class ClienteInexistenteException extends Exception{
    public ClienteInexistenteException(String mensaje){
        super(mensaje);
    }
}
