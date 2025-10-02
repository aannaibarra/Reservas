package reservas.cliente;

public abstract class Cliente {
    private String dni;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;

    public Cliente(String dni, String nombre, String apellido, String email, String telefono){ //constructor con parámetros siempre
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono =telefono;
    }
    //los métodos get y set no tendrán test
    public String getDni(){
        return dni;
    }
    public void setDni(String dni){
        this.dni = dni;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getApellido(){
        return apellido;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getTelefono(){
        return telefono;
    }
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    public boolean equals(Cliente cliente){
        return this.dni.equals(cliente.getDni()); //reemplaza los if. Compara si apuntan a las mismas direcciones de memoria.
    } //se codifica para todas las clases que creemos
    //para este se realizará el test
}
