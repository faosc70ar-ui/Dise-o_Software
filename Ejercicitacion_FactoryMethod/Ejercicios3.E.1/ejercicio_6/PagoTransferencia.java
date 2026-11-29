package ejercicio_6;

public class PagoTransferencia implements PasarelaPago {
    @Override
    public Comprobante cobrar(double monto) {
        return new Comprobante("Transferencia bancaria", monto, monto, "TR-001");
    }
}
