package observer.ejercicio06;

public class Cotizacion {
    private String activo;
    private double precio;
    private double variacion;

    public Cotizacion(String activo, double precio, double variacion) {
        this.activo = activo;
        this.precio = precio;
        this.variacion = variacion;
    }

    public String getActivo() {
        return activo;
    }

    public double getPrecio() {
        return precio;
    }

    public double getVariacion() {
        return variacion;
    }
}
