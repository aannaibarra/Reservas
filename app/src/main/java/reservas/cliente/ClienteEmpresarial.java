package reservas.cliente;

// Cliente empresarial con CUIT
public class ClienteEmpresarial extends Cliente {
    public ClienteEmpresarial(String cuit, String nombre, String apellido, String email, String telefono) {
        super(cuit, "CUIT", nombre, apellido, email, telefono);
    }
}