package ejercicio_8;

// Esta clase representa la pasarela de pago real de la aplicación.
public class PasarelaPagoSingleton implements PasarelaPago {

    // Se crea una única instancia y se conserva durante toda la ejecución.
    private static final PasarelaPagoSingleton instance = new PasarelaPagoSingleton();

    // Constructor privado para impedir que otras clases creen pasarelas directamente.
    private PasarelaPagoSingleton() {
    }

    // Método público para obtener la única instancia disponible.
    public static PasarelaPagoSingleton getInstance() {
        return instance;
    }

    // Implementación de la operación definida en la interfaz.
    @Override
    public boolean procesarPago(double monto) {

        // Se valida que el monto sea válido antes de simular el pago.
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }

        System.out.println("Procesando pago...");
        System.out.println("Monto: $" + monto);
        System.out.println("Pago procesado correctamente.");

        return true;
    }
}
