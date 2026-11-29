package ejercicio_10;

// Producto final. Sus atributos no se modifican después de su creación.
public final class ComprobanteFiscal {
    private final String pais;
    private final String codigoAutorizacion;
    private final String selloDigital;
    private final String cliente;
    private final double monto;

    public ComprobanteFiscal(String pais, String codigoAutorizacion,
                             String selloDigital, String cliente, double monto) {
        this.pais = pais;
        this.codigoAutorizacion = codigoAutorizacion;
        this.selloDigital = selloDigital;
        this.cliente = cliente;
        this.monto = monto;
    }

    @Override
    public String toString() {
        return "Comprobante fiscal | País: " + pais
                + " | Autorización: " + codigoAutorizacion
                + " | Sello: " + selloDigital
                + " | Cliente: " + cliente
                + " | Monto: $" + monto;
    }
}
