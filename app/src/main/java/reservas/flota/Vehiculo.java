package reservas.flota;
import java.util.Objects;

import reservas.flota.motor.Motor;

public abstract class Vehiculo {
    private final String patente; 
    private String marca;
    private String modelo;
    private Motor motor;
    private boolean disponible;
   

    public Vehiculo(String patente, String marca, String modelo, Motor motor){
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
        this.disponible = true; 
    }

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public boolean isDisponible() {
        return disponible;
    }
    public boolean esElectrico() {
        return this.motor instanceof VehiculoElectrico;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; 
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehiculo vehiculo = (Vehiculo) obj;
        return Objects.equals(patente, vehiculo.patente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patente);
    }
}
