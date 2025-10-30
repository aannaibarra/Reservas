package reservas.reserva.costo.tarifas;

import java.math.BigDecimal;

import reservas.reserva.Reserva; 

public abstract class Tarifa {
    private String nombre;

    public Tarifa(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract BigDecimal calcularCostoBase(Reserva reserva); //Calcula el costo BASE (sin extras ni promociones) para la reserva dada
}