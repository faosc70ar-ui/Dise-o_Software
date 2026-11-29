package ejercicio_10;

import java.time.Instant;

// La clase es final para impedir que otras clases creen subclases que alteren su comportamiento.
public final class EventoAuditoria {

    // Todos los atributos son privados y finales para que el evento sea inmutable.
    private final long id;
    private final String idSesion;
    private final String operador;
    private final String accion;
    private final String detalle;
    private final Instant marcaTemporal;

    // El constructor tiene acceso de paquete: el auditor crea los eventos del registro.
    EventoAuditoria(long id, String idSesion, String operador,
                    String accion, String detalle, Instant marcaTemporal) {

        this.id = id;
        this.idSesion = idSesion;
        this.operador = operador;
        this.accion = accion;
        this.detalle = detalle;
        this.marcaTemporal = marcaTemporal;
    }

    // Los getters permiten consultar los datos sin modificarlos.
    public long getId() {
        return id;
    }

    public String getIdSesion() {
        return idSesion;
    }

    public String getOperador() {
        return operador;
    }

    public String getAccion() {
        return accion;
    }

    public String getDetalle() {
        return detalle;
    }

    public Instant getMarcaTemporal() {
        return marcaTemporal;
    }

    // Devuelve una representación legible del evento para mostrar la traza.
    @Override
    public String toString() {
        return "EventoAuditoria{" +
                "id=" + id +
                ", idSesion='" + idSesion + '\'' +
                ", operador='" + operador + '\'' +
                ", accion='" + accion + '\'' +
                ", detalle='" + detalle + '\'' +
                ", marcaTemporal=" + marcaTemporal +
                '}';
    }
}
