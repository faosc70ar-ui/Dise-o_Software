package ejercicio_10;

// Datos necesarios para solicitar la emisión de un comprobante.
public class SolicitudFiscal {
    private String pais;
    private String identificadorFiscal;
    private String nombreCliente;
    private double monto;

    public SolicitudFiscal(String pais, String identificadorFiscal, String nombreCliente, double monto) {
        this.pais = pais;
        this.identificadorFiscal = identificadorFiscal;
        this.nombreCliente = nombreCliente;
        this.monto = monto;
    }

    public String getPais() {
        return pais;
    }

    public String getIdentificadorFiscal() {
        return identificadorFiscal;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public double getMonto() {
        return monto;
    }
}
