package reservas.cliente;

public abstract class Cliente {
    private String id;       // Puede ser DNI o CUIL
    private String tipoId;   // "DNI" o "CUIL"
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;

    // Constructor con parámetros
    public Cliente(String id, String tipoId, String nombre, String apellido, String email, String telefono) {
        this.id = id;
        this.tipoId = tipoId;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTipoId() {
        return tipoId;
    }

    public void setTipoId(String tipoId) {
        this.tipoId = tipoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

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

    // Comparación por ID y tipo
    public boolean equals(Cliente cliente) {
        if (cliente == null) return false;
        return this.id != null && this.tipoId != null &&
               this.id.equals(cliente.getId()) &&
               this.tipoId.equalsIgnoreCase(cliente.getTipoId());
    }
}