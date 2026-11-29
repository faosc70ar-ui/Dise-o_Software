package ejercicio_6;

public abstract class CreadorPago {
    protected abstract PasarelaPago crearPasarela();

    protected abstract double obtenerMontoMinimo();

    public Comprobante procesarPago(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }

        if (monto < obtenerMontoMinimo()) {
            throw new IllegalArgumentException("El monto no alcanza el mínimo para este medio de pago.");
        }

        PasarelaPago pasarela = crearPasarela();
        return pasarela.cobrar(monto);
    }
}
