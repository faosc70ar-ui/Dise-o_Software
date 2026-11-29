package ejercicio_6;

public class Comprobante {
    private String medioPago;
    private double montoOriginal;
    private double montoFinal;
    private String codigo;

    public Comprobante(String medioPago, double montoOriginal, double montoFinal, String codigo) {
        this.medioPago = medioPago;
        this.montoOriginal = montoOriginal;
        this.montoFinal = montoFinal;
        this.codigo = codigo;
    }

    @Override
    public String toString() {
        return "Comprobante " + codigo + " | Medio: " + medioPago
                + " | Original: $" + montoOriginal + " | Total: $" + montoFinal;
    }
}
