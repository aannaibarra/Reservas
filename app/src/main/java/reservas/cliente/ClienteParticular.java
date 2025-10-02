package reservas.cliente;

// Cliente particular con DNI
public class ClienteParticular extends Cliente {
    public ClienteParticular(String dni, String nombre, String apellido, String email, String telefono) {
        super(dni, "DNI", nombre, apellido, email, telefono);
    }
}