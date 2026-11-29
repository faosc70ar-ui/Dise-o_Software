package ejercicio_4;

import java.time.LocalDate;

public class Prestamo {
    private String idEjemplar;
    private String socio;
    private LocalDate fecha;

    public Prestamo(String idEjemplar, String socio, LocalDate fecha) {
        this.idEjemplar = idEjemplar;
        this.socio = socio;
        this.fecha = fecha;
    }

    public String getIdEjemplar() { return idEjemplar; }
    public String getSocio() { return socio; }
    public LocalDate getFecha() { return fecha; }

    public void mostrarDatos() {
        System.out.println("Ejemplar: " + idEjemplar + " | Socio: " + socio + " | Fecha: " + fecha);
    }
}
