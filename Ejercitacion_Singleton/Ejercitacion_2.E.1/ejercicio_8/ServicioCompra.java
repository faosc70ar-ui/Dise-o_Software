package ejercicio_8;

// Este servicio utiliza una pasarela de pago sin conocer su implementación concreta.
public class ServicioCompra {

    // La dependencia se declara mediante la interfaz, no mediante el Singleton concreto.
    private final PasarelaPago pasarelaPago;

    // El constructor recibe la dependencia desde afuera (inyección por constructor).
    public ServicioCompra(PasarelaPago pasarelaPago) {

        // Se valida que el servicio siempre tenga una pasarela disponible.
        if (pasarelaPago == null) {
            throw new IllegalArgumentException("La pasarela de pago no puede ser null.");
        }

        this.pasarelaPago = pasarelaPago;
    }

    // El servicio delega el procesamiento del pago a la dependencia recibida.
    public void realizarCompra(double monto) {
        System.out.println("Iniciando compra...");

        boolean pagoRealizado = pasarelaPago.procesarPago(monto);

        if (pagoRealizado) {
            System.out.println("Compra finalizada correctamente.");
        } else {
            System.out.println("No se pudo completar la compra.");
        }
    }
}
