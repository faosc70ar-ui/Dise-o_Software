package ejercicio_6;

public class PagoTarjeta implements PasarelaPago {
    @Override
    public Comprobante cobrar(double monto) {
        return new Comprobante("Tarjeta de crédito", monto, monto * 1.05, "TC-001");
    }
}
