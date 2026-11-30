package observer.ejercicio10;

public class RegistroAuditoria {
    private final String observador;
    private final boolean exitoso;
    private final String detalle;

    public RegistroAuditoria(String observador, boolean exitoso, String detalle) {
        this.observador = observador;
        this.exitoso = exitoso;
        this.detalle = detalle;
    }

    public String getObservador() {
        return observador;
    }

    public boolean isExitoso() {
        return exitoso;
    }

    public String getDetalle() {
        return detalle;
    }

    @Override
    public String toString() {
        return observador + " | " + (exitoso ? "EXITOSO" : "ERROR")
                + " | " + detalle;
    }
}
