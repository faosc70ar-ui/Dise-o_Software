package observer.ejercicio06;

public class PanelInversor implements ObservadorCotizacion {
    private String nombre;

    public PanelInversor(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String activo, double precio, double variacion) {
        System.out.printf("%s -> %s: $%.2f (variacion: %.2f%%)%n",
                nombre, activo, precio, variacion);
    }
}
