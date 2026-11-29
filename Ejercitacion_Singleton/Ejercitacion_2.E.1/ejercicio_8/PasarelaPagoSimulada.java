package ejercicio_8;

// Esta implementación alternativa permite probar ServicioCompra sin usar la pasarela real.
public class PasarelaPagoSimulada implements PasarelaPago {

    // Simula el procesamiento de un pago para realizar pruebas aisladas.
    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Pasarela simulada: pago de $" + monto);
        return true;
    }
}
