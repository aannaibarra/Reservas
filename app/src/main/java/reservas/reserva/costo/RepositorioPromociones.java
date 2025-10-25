package reservas.reserva.costo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import reservas.reserva.Reserva;

public class RepositorioPromociones {

    private final List<Promocion> promocionesDisponibles;

    public RepositorioPromociones() {
        this.promocionesDisponibles = new ArrayList<>();
        // Aquí inicializaremos las promociones (lo haremos después)
        inicializarPromociones();
    }

    // Método privado para cargar las promociones al inicio
    private void inicializarPromociones() {
        // Por ahora, lo dejamos vacío. Más adelante agregaremos
        // instancias como PromoVehiculoElectrico aquí.
        // Ejemplo:
        // BigDecimal descuentoEle = new BigDecimal("0.10"); // 10%
        // this.promocionesDisponibles.add(new PromoVehiculoElectrico(descuentoEle));
        System.out.println("RepositorioPromociones inicializado."); // Log simple
    }

    /**
     * Devuelve una lista de TODAS las promociones configuradas en el repositorio.
     * @return Una lista inmutable de las promociones disponibles.
     */
    public List<Promocion> getTodasLasPromociones() {
        // Devolvemos una vista inmutable para que no modifiquen nuestra lista interna
        return Collections.unmodifiableList(this.promocionesDisponibles);
    }

    /**
     * (Este método lo implementaremos después)
     * Encuentra y devuelve las promociones que aplican a una reserva específica.
     * @param reserva La reserva para la cual buscar promociones.
     * @return Una lista de promociones aplicables.
     */
    public List<Promocion> getPromocionesAplicables(Reserva reserva) {
        List<Promocion> aplicables = new ArrayList<>();
        // Aquí irá la lógica para verificar cada promoción disponible
        // contra las condiciones de la reserva (vehículo, cliente, fechas, etc.)
        System.out.println("Buscando promociones aplicables para reserva..."); // Log simple (temporal)

        // --- Lógica de ejemplo (a implementar después) ---
        for (Promocion promo : this.promocionesDisponibles) {
             // // Pseudo-código: if (promo.esAplicable(reserva)) {
             // //     aplicables.add(promo);
             // // }
        }
        // --- Fin Lógica de ejemplo ---

        return aplicables;
    }

    // Podríamos añadir métodos para agregar/quitar promociones dinámicamente si fuera necesario
    // public void agregarPromocion(Promocion promo) { ... }
    // public void quitarPromocion(Promocion promo) { ... }
}