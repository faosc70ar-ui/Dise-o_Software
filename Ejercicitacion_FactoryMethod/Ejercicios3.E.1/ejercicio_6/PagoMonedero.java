package ejercicio_6;

public class PagoMonedero implements PasarelaPago {
    @Override
    public Comprobante cobrar(double monto) {
        return new Comprobante("Monedero digital", monto, monto * 0.98, "MD-001");
    }
}
