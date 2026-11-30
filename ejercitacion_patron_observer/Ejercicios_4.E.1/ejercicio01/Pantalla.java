package observer.ejercicio01;

public class Pantalla implements Observador {
    private String nombre;

    public Pantalla(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(double temperatura) {
        System.out.println(nombre + " muestra: " + temperatura + " grados.");
    }
}
