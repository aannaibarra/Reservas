package reservas.reserva.costo;

import java.math.BigDecimal;

import reservas.reserva.Reserva;

//Servicio Extra. Un elemento que SUMA al costo de la reserva.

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
    
    public BigDecimal calcularCosto(Reserva reserva) {
        return this.costoFijo;
    }
}