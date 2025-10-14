package reservas.flota.motor;

public interface Motor {
    String getTipo(); // Devuelve "Combustión" o "Eléctrico"
    void arrancar();
}