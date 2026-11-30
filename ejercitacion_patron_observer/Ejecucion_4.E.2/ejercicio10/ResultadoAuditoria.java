package ejercicios.ejercicio10;

import java.time.LocalDateTime;

public final class ResultadoAuditoria {
    private final String observador;
    private final boolean exitoso;
    private final String detalle;
    private final LocalDateTime fecha;

    public ResultadoAuditoria(String observador, boolean exitoso, String detalle) {
        this.observador = observador; this.exitoso = exitoso; this.detalle = detalle;
        this.fecha = LocalDateTime.now();
    }
    public String getObservador() { return observador; }
    public boolean isExitoso() { return exitoso; }
    public String getDetalle() { return detalle; }
    public LocalDateTime getFecha() { return fecha; }
    @Override public String toString() {
        return fecha + " | " + observador + " | " + (exitoso ? "ÉXITO" : "ERROR") + " | " + detalle;
    }
}
