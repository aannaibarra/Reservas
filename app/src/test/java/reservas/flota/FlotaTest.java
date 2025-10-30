package reservas.flota;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import org.junit.Test;

import reservas.flota.excepciones.VehiculoExistenteException;
import reservas.flota.excepciones.VehiculoInexistenteException;
import reservas.flota.motor.Motor;
import reservas.flota.motor.MotorCombustion;
import reservas.flota.motor.MotorElectrico;

public class FlotaTest {

    private boolean vehiculoEstaEnLista(List<Vehiculo> lista, String patente) {
        for (Vehiculo v : lista) {
            if (v.getPatente().equals(patente)) {
                return true;
            }
        }
        return false;
    }

    @Test
    public void testAgregarVehiculoCorrectamente() {
        Flota flota = new Flota();
        Motor motorCombustion = new MotorCombustion();
        Vehiculo auto = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);
        int cantidadInicial = flota.cantidadDeVehiculos();

        try {
            flota.agregarVehiculo(auto);
        } catch (VehiculoExistenteException e) {
            fail("No debería lanzar excepción al agregar un vehículo nuevo.");
        }

        int cantidadFinal = flota.cantidadDeVehiculos();
        assertEquals("La cantidad de vehículos debería ser 1", 1, cantidadFinal);
        List<Vehiculo> todos = flota.getTodosLosVehiculos();
        assertTrue("La flota debe contener el vehículo agregado", todos.contains(auto));
    }

    @Test(expected = VehiculoExistenteException.class)
    public void testAgregarVehiculoConPatenteDuplicadaLanzaExcepcion() throws VehiculoExistenteException {
        Flota flota = new Flota();
        Motor motorCombustion = new MotorCombustion();
        Vehiculo auto1 = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);
        Vehiculo auto2 = new Auto("ABC123", "Ford", "Fiesta", 3, motorCombustion);

        flota.agregarVehiculo(auto1);
        flota.agregarVehiculo(auto2);
    }

    @Test
    public void testEliminarVehiculoExistente() {
        Flota flota = new Flota();
        Motor motorCombustion = new MotorCombustion();
        Vehiculo auto1 = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);
        try {
            flota.agregarVehiculo(auto1);
        } catch (VehiculoExistenteException e) {
            fail("Falló la preparación del test al agregar vehículo: " + e.getMessage());
        }
        String patenteAEliminar = "ABC123";
        int cantidadInicial = flota.cantidadDeVehiculos();

        try {
            flota.eliminarVehiculo(patenteAEliminar);
        } catch (VehiculoInexistenteException e) {
            fail("No debería lanzar excepción al eliminar un vehículo existente.");
        }

        int cantidadFinal = flota.cantidadDeVehiculos();
        assertEquals("La cantidad de vehículos debería ser 0", 0, cantidadFinal);
        assertTrue("La lista de vehículos debería estar vacía", flota.getTodosLosVehiculos().isEmpty());
    }

    @Test(expected = VehiculoInexistenteException.class)
    public void testEliminarVehiculoInexistenteLanzaExcepcion() throws VehiculoInexistenteException {
        Flota flota = new Flota();
        String patenteInexistente = "XXX000";
        flota.eliminarVehiculo(patenteInexistente);
    }

    @Test
    public void testCambiarEstadoVehiculoCorrectamente() {
        Flota flota = new Flota();
        Motor motorCombustion = new MotorCombustion();
        Vehiculo auto = new Auto("DEF456", "Ford", "Focus", 5, motorCombustion);
        try {
            flota.agregarVehiculo(auto);
        } catch (VehiculoExistenteException e) {
            fail("Falló la preparación del test al agregar vehículo: " + e.getMessage());
        }
        String patente = "DEF456";
        EstadoVehiculo nuevoEstado = EstadoVehiculo.MANTENIMIENTO;

        try {
            flota.cambiarEstadoVehiculo(patente, nuevoEstado);
        } catch (VehiculoInexistenteException e) {
            fail("No debería lanzar excepción al cambiar estado de vehículo existente.");
        }

        List<Vehiculo> disponibles = flota.listarVehiculosPorEstado(EstadoVehiculo.DISPONIBLE);
        List<Vehiculo> mantenimiento = flota.listarVehiculosPorEstado(EstadoVehiculo.MANTENIMIENTO);

        assertTrue("La lista de disponibles debe estar vacía", disponibles.isEmpty());
        assertEquals("Debería haber 1 vehículo en mantenimiento", 1, mantenimiento.size());
        assertTrue("La lista de mantenimiento debe contener el vehículo", mantenimiento.contains(auto));
    }

    @Test(expected = VehiculoInexistenteException.class)
    public void testCambiarEstadoVehiculoInexistenteLanzaExcepcion() throws VehiculoInexistenteException {
        Flota flota = new Flota();
        String patenteInexistente = "XXX000";
        EstadoVehiculo estado = EstadoVehiculo.RENTADO;
        flota.cambiarEstadoVehiculo(patenteInexistente, estado);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCambiarEstadoVehiculoConEstadoNullLanzaExcepcion() throws VehiculoInexistenteException {
        Flota flota = new Flota();
        Motor motorCombustion = new MotorCombustion();
        Vehiculo auto = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);
        try {
            flota.agregarVehiculo(auto);
        } catch (VehiculoExistenteException e) {
            fail("Falló la preparación del test al agregar vehículo: " + e.getMessage());
        }
        String patente = "ABC123";
        flota.cambiarEstadoVehiculo(patente, null);
    }

    @Test
    public void testListarVehiculosPorEstado() {
        Flota flota = new Flota();
        Motor motorCombustion = new MotorCombustion();
        Motor motorElectrico = new MotorElectrico(100);
        Vehiculo auto1 = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);
        Vehiculo auto2 = new Auto("DEF456", "Ford", "Focus", 5, motorCombustion);
        Vehiculo suv1 = new SUV("GHI789", "Jeep", "Renegade", "4x2", motorCombustion);
        Vehiculo bici1 = new Bicicleta("BICI01", "Trek", "Marlin", "29", motorElectrico);

        try {
            flota.agregarVehiculo(auto1);
            flota.agregarVehiculo(auto2);
            flota.agregarVehiculo(suv1);
            flota.agregarVehiculo(bici1);
            flota.cambiarEstadoVehiculo("ABC123", EstadoVehiculo.MANTENIMIENTO);
            flota.cambiarEstadoVehiculo("GHI789", EstadoVehiculo.RENTADO);
        } catch (Exception e) {
            fail("Falló la preparación del test: " + e.getMessage());
        }

        List<Vehiculo> disponibles = flota.listarVehiculosPorEstado(EstadoVehiculo.DISPONIBLE);
        assertEquals("Debería haber 2 vehículos disponibles", 2, disponibles.size());
        assertTrue("La lista de disponibles debe contener a auto2", vehiculoEstaEnLista(disponibles, "DEF456"));
        assertTrue("La lista de disponibles debe contener a bici1", vehiculoEstaEnLista(disponibles, "BICI01"));
        assertFalse("La lista de disponibles NO debe contener a auto1", vehiculoEstaEnLista(disponibles, "ABC123"));
        assertFalse("La lista de disponibles NO debe contener a suv1", vehiculoEstaEnLista(disponibles, "GHI789"));

        List<Vehiculo> mantenimiento = flota.listarVehiculosPorEstado(EstadoVehiculo.MANTENIMIENTO);
        assertEquals("Debería haber 1 vehículo en mantenimiento", 1, mantenimiento.size());
        assertTrue("La lista de mantenimiento debe contener a auto1", vehiculoEstaEnLista(mantenimiento, "ABC123"));

        List<Vehiculo> rentados = flota.listarVehiculosPorEstado(EstadoVehiculo.RENTADO);
        assertEquals("Debería haber 1 vehículo rentado", 1, rentados.size());
        assertTrue("La lista de rentados debe contener a suv1", vehiculoEstaEnLista(rentados, "GHI789"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testListarVehiculosPorEstadoNullLanzaExcepcion() {
        Flota flota = new Flota();
        flota.listarVehiculosPorEstado(null);
    }

    @Test
    public void testGetVehiculosDisponibles() {
        Flota flota = new Flota();
        Motor motorCombustion = new MotorCombustion();
        Motor motorElectrico = new MotorElectrico(100);
        Vehiculo auto1 = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);
        Vehiculo auto2 = new Auto("DEF456", "Ford", "Focus", 5, motorCombustion);
        Vehiculo suv1 = new SUV("GHI789", "Jeep", "Renegade", "4x2", motorCombustion);
        Vehiculo bici1 = new Bicicleta("BICI01", "Trek", "Marlin", "29", motorElectrico);

        try {
            flota.agregarVehiculo(auto1);
            flota.agregarVehiculo(auto2);
            flota.agregarVehiculo(suv1);
            flota.agregarVehiculo(bici1);
            flota.cambiarEstadoVehiculo("GHI789", EstadoVehiculo.MANTENIMIENTO);
        } catch (Exception e) {
            fail("Falló la preparación del test: " + e.getMessage());
        }
        int cantidadEsperadaDisponibles = 3;

        List<Vehiculo> disponibles = flota.getVehiculosDisponibles();

        assertEquals("Debería haber " + cantidadEsperadaDisponibles + " vehículos disponibles", cantidadEsperadaDisponibles, disponibles.size());
        assertTrue("La lista de disponibles debe contener a auto1", vehiculoEstaEnLista(disponibles, "ABC123"));
        assertTrue("La lista de disponibles debe contener a auto2", vehiculoEstaEnLista(disponibles, "DEF456"));
        assertTrue("La lista de disponibles debe contener a bici1", vehiculoEstaEnLista(disponibles, "BICI01"));
        assertFalse("La lista de disponibles NO debe contener a suv1", vehiculoEstaEnLista(disponibles, "GHI789"));
    }

    @Test
    public void testGetTodosLosVehiculos() {
        Flota flota = new Flota();
        Motor motorCombustion = new MotorCombustion();
        Vehiculo auto1 = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);
        Vehiculo auto2 = new Auto("DEF456", "Ford", "Focus", 5, motorCombustion);
         try {
            flota.agregarVehiculo(auto1);
            flota.agregarVehiculo(auto2);
        } catch (VehiculoExistenteException e) {
            fail("Falló la preparación del test: " + e.getMessage());
        }
        int cantidadEsperada = 2;

        List<Vehiculo> todos = flota.getTodosLosVehiculos();

        assertNotNull("La lista no debería ser nula", todos);
        assertEquals("La lista debería contener todos los vehículos agregados", cantidadEsperada, todos.size());
        assertTrue("Debería contener auto1", todos.contains(auto1));
        assertTrue("Debería contener auto2", todos.contains(auto2));

        try {
            todos.add(new Auto("TEMP", "Temp", "Temp", 3, motorCombustion));
        } catch (UnsupportedOperationException e) {
            // OK si es inmutable
        } catch (Exception e) {
            fail("Excepción inesperada al modificar la lista devuelta: " + e.getMessage());
        }
        assertEquals("La cantidad original en la flota no debe cambiar", cantidadEsperada, flota.cantidadDeVehiculos());
    }

    @Test
    public void testCantidadDeVehiculos() {
        Flota flota = new Flota();
        assertEquals("Flota nueva debe tener 0 vehículos", 0, flota.cantidadDeVehiculos());
        Motor motorCombustion = new MotorCombustion();
        Vehiculo auto1 = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);
        Vehiculo auto2 = new Auto("DEF456", "Ford", "Focus", 5, motorCombustion);

        try {
            flota.agregarVehiculo(auto1);
            assertEquals("Después de agregar 1, la cantidad debe ser 1", 1, flota.cantidadDeVehiculos());
            flota.agregarVehiculo(auto2);
            assertEquals("Después de agregar 2, la cantidad debe ser 2", 2, flota.cantidadDeVehiculos());
        } catch (VehiculoExistenteException e) {
            fail("No debería lanzar excepción al agregar vehículos únicos: " + e.getMessage());
        }

        try {
            flota.eliminarVehiculo("ABC123");
             assertEquals("Después de eliminar 1, la cantidad debe ser 1", 1, flota.cantidadDeVehiculos());
        } catch (VehiculoInexistenteException e) {
             fail("No debería lanzar excepción al eliminar vehículo existente: " + e.getMessage());
        }
    }
}
