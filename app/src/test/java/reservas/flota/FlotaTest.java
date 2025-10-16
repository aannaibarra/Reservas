package reservas.flota;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import org.junit.Before;
import org.junit.Test;

import reservas.flota.excepciones.VehiculoExistenteException;
import reservas.flota.excepciones.VehiculoInexistenteException;
import reservas.flota.motor.Motor;
import reservas.flota.motor.MotorCombustion;
import reservas.flota.motor.MotorElectrico;

public class FlotaTest {

    private Flota flota;
    private Motor motorCombustion;
    private Motor motorElectrico;

    @Before
    public void setUp() {
        flota = new Flota();
        motorCombustion = new MotorCombustion();
        motorElectrico = new MotorElectrico(100); // 100km de autonomía
    }

    @Test
    public void testAgregarVehiculoCorrectamente() {
        // 1
        Vehiculo auto = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);

        // 2
        try {
            flota.agregarVehiculo(auto);
        } catch (VehiculoExistenteException e) {
            fail("No debería lanzar excepción al agregar un vehículo nuevo.");
        }

        // 3
        int cantidad = flota.cantidadDeVehiculos();
        assertEquals("La flota debería tener 1 vehículo después de agregar uno", 1, cantidad);
    }

    @Test(expected = VehiculoExistenteException.class)
    public void testAgregarVehiculoConPatenteDuplicadaLanzaExcepcion() throws VehiculoExistenteException {
        // 1
        Vehiculo auto1 = new Auto("ABC123", "Toyota", "Corolla", 5, motorCombustion);
        Vehiculo auto2 = new Auto("ABC123", "Ford", "Fiesta", 3, motorCombustion);
        flota.agregarVehiculo(auto1);

        // 2
        flota.agregarVehiculo(auto2);

        // 3
    }

    @Test
    public void testBuscarVehiculoExistente() {
        // 1
        Vehiculo autoAgregado = new Auto("DEF456", "Ford", "Focus", 5, motorCombustion);
        try {
            flota.agregarVehiculo(autoAgregado);
        } catch (VehiculoExistenteException e) {
            fail("La preparación del test falló: " + e.getMessage());
        }

        // 2
        Vehiculo vehiculoEncontrado = null;
        try {
            vehiculoEncontrado = flota.buscarVehiculo("DEF456");
        } catch (VehiculoInexistenteException e) {
            fail("No debería lanzar excepción al buscar un vehículo que sí existe.");
        }

        // 3
        assertNotNull("El vehículo encontrado no debería ser nulo", vehiculoEncontrado);
        assertEquals("El vehículo encontrado debe ser el que se agregó", autoAgregado, vehiculoEncontrado);
    }

    @Test(expected = VehiculoInexistenteException.class)
    public void testBuscarVehiculoInexistenteLanzaExcepcion() throws VehiculoInexistenteException {

        flota.buscarVehiculo("XYZ789");

    }
    
    @Test
    public void testGetVehiculosDisponibles() {
 
        Vehiculo autoDisponible = new Auto("GHI111", "Chevrolet", "Cruze", 5, motorCombustion);
        Vehiculo suvNoDisponible = new SUV("JKL222", "Jeep", "Renegade", "4x2", motorCombustion);
        suvNoDisponible.setDisponible(false);
        Vehiculo biciDisponible = new Bicicleta("BICI01", "Trek", "Marlin", "29", motorElectrico);
        
        try {
            flota.agregarVehiculo(autoDisponible);
            flota.agregarVehiculo(suvNoDisponible);
            flota.agregarVehiculo(biciDisponible);
        } catch (VehiculoExistenteException e) {
            fail("La preparación del test falló: " + e.getMessage());
        }

        ArrayList<Vehiculo> disponibles = flota.getVehiculosDisponibles();

        assertEquals("Debería haber 2 vehículos disponibles", 2, disponibles.size());
        assertTrue("La lista de disponibles debe contener el auto", disponibles.contains(autoDisponible));
        assertTrue("La lista de disponibles debe contener la bicicleta", disponibles.contains(biciDisponible));
    }
}
