package ejercicio_4;

import java.util.List;

// Contiene los datos que luego se van a exportar.
public class Reporte {
    private String encabezado;
    private List<String> datos;

    public Reporte(String encabezado, List<String> datos) {
        this.encabezado = encabezado;
        this.datos = datos;
    }

    public String getEncabezado() {
        return encabezado;
    }

    public List<String> getDatos() {
        return datos;
    }
}
