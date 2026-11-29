package ejercicio_2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Actividad {
    private LocalDateTime fechaHora;
    private String sector;
    private String descripcion;

    public Actividad(String sector, String descripcion) {
        this.fechaHora = LocalDateTime.now();
        setSector(sector);
        setDescripcion(descripcion);
    }

    public String getSector() {
        return sector;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String mostrarDatos() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaHora.format(formato) + " | " + sector + " | " + descripcion;
    }

    private void setSector(String sector) {
        if (sector != null && !sector.isBlank()) {
            this.sector = sector;
        } else {
            this.sector = "Sin sector";
        }
    }

    private void setDescripcion(String descripcion) {
        if (descripcion != null && !descripcion.isBlank()) {
            this.descripcion = descripcion;
        } else {
            this.descripcion = "Sin descripcion";
        }
    }
}
