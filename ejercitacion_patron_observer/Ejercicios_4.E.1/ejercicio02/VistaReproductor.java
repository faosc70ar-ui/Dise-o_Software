package observer.ejercicio02;

public class VistaReproductor implements ObservadorReproductor {
    private String nombre;

    public VistaReproductor(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String cancion, String estado) {
        System.out.println(nombre + " -> Cancion: " + cancion
                + " | Estado: " + estado);
    }
}
