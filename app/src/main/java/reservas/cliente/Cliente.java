package reservas.cliente;

public abstract class Cliente {
    private String email;
    private String telefono;

    public Cliente(String email, String telefono) {
        this.email = email;
        this.telefono = telefono;
    }
    
    public abstract String getIdentificador();

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}