package reservas.cliente;

import java.util.Objects;

// Cliente particular con DNI
public class ClienteParticular extends Cliente {
    private String dni;
    private String nombre;
    private String apellido;

    public ClienteParticular(String dni, String nombre, String apellido, String email, String telefono){
        super(email, telefono);
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    @Override
    public String getIdentificador(){
        return this.dni;
    }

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

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ClienteParticular that = (ClienteParticular) obj;
        return Objects.equals(dni, that.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }
    
}