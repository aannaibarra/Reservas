package reservas.reserva.costo;

import java.math.BigDecimal;

import reservas.reserva.Reserva;


public interface Promocion {
    
    BigDecimal calcularDescuento(Reserva reserva);
    
    String getNombre();
}