package reservas.reserva.costo;

import java.math.BigDecimal;
import java.time.Month;
import java.util.HashSet;
import java.util.Set;


//Clase que centraliza los parámetros configurables del sistema.
//Permite modificar los porcentajes de descuento sin tener valores fijos
//dentro del código de negocio.

public class ParametrosSistema {

    // Descuentos configurables 
    private BigDecimal descuentoVehiculoElectrico;
    private BigDecimal descuentoClienteEmpresarial;
    private BigDecimal descuentoTemporadaBaja;
    private Set<Month> mesesTemporadaBaja;

    public ParametrosSistema() {
        // Inicialmente sin descuentos 
        this.descuentoVehiculoElectrico = BigDecimal.ZERO;
        this.descuentoClienteEmpresarial = BigDecimal.ZERO;
        this.descuentoTemporadaBaja = BigDecimal.ZERO;
        this.mesesTemporadaBaja = new HashSet<>();
    }

    public BigDecimal getDescuentoVehiculoElectrico() {
        return descuentoVehiculoElectrico;
    }
    public void setDescuentoVehiculoElectrico(BigDecimal descuentoVehiculoElectrico) {
        this.descuentoVehiculoElectrico = descuentoVehiculoElectrico;
    }

    public BigDecimal getDescuentoClienteEmpresarial() {
        return descuentoClienteEmpresarial;
    }
    public void setDescuentoClienteEmpresarial(BigDecimal descuentoClienteEmpresarial) {
        this.descuentoClienteEmpresarial = descuentoClienteEmpresarial;
    }

    public BigDecimal getDescuentoTemporadaBaja() {
        return descuentoTemporadaBaja;
    }
    public void setDescuentoTemporadaBaja(BigDecimal descuentoTemporadaBaja) {
        this.descuentoTemporadaBaja = descuentoTemporadaBaja;
    }
    
    public Set<Month> getMesesTemporadaBaja() {
        return mesesTemporadaBaja;
    }
    public void agregarMesTemporadaBaja(Month mes) { 
        this.mesesTemporadaBaja.add(mes); 
    }
}
