package reservas.cliente;
import java.util.Objects;

// Cliente empresarial con CUIT
public class ClienteEmpresarial extends Cliente {
    private String cuit;
    private String razonSocial;

    public ClienteEmpresarial(String cuit, String razonSocial, String email, String telefono){
        super(email, telefono);
        this.cuit = cuit;
        this.razonSocial = razonSocial;
    }

    @Override
    public String getIdentificador(){
        return this.cuit;
    }

    public String getCuit(){
        return cuit;
    }
    public void setCuit(String cuit){
        this.cuit = cuit;
    }
    public String getRazonSocial(){
        return razonSocial;
    }
    public void setRazonSocial(String razonSocial){
        this.razonSocial = razonSocial;
    }

    @Override
     public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ClienteEmpresarial that = (ClienteEmpresarial) obj;
        return Objects.equals(cuit, that.cuit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cuit);
    }

}