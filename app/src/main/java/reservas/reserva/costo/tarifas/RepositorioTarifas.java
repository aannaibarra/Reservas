package reservas.reserva.costo.tarifas;

import java.math.BigDecimal;

import reservas.flota.Auto;
import reservas.flota.Bicicleta;
import reservas.flota.Camioneta;
import reservas.flota.SUV;
import reservas.flota.Vehiculo;

public class RepositorioTarifas {

    public Tarifa obtenerTarifaPara(Vehiculo vehiculo) {
        if (vehiculo instanceof Auto) {
            return new TarifaDiaria(BigDecimal.ZERO); // Valor configurable más adelante
        } else if (vehiculo instanceof SUV) {
            return new TarifaDiaria(BigDecimal.ZERO);
        } else if (vehiculo instanceof Camioneta) {
            return new TarifaDiaria(BigDecimal.ZERO);
        } else if (vehiculo instanceof Bicicleta) {
            return new TarifaDiaria(BigDecimal.ZERO);
        } else {
            return new TarifaDiaria(BigDecimal.ZERO);
        }
    }
}
