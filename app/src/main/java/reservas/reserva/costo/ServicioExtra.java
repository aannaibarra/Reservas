package reservas.reserva.costo;

import java.math.BigDecimal;

import reservas.reserva.Reserva;

/**
 * Clase que modela un Servicio Extra. Un elemento que SUMA al costo de la reserva.
 */
public class ServicioExtra {
    private String nombre;
    private BigDecimal costoFijo; 

    public ServicioExtra(String nombre, BigDecimal costoFijo) {
        this.nombre = nombre;
        this.costoFijo = costoFijo;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Calcula el costo total del servicio para esta reserva.
     */
    public BigDecimal calcularCosto(Reserva reserva) {
        // Lógica simple: Por ahora, costo fijo.
        return this.costoFijo;
    }
}