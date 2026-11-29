package ejercicio_8;

// Esta interfaz define las operaciones que cualquier pasarela de pago debe ofrecer.
public interface PasarelaPago {

    // Procesa un pago y devuelve si la operación fue exitosa.
    boolean procesarPago(double monto);
}
