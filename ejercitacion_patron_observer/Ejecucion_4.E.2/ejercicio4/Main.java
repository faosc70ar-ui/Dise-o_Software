package ejercicios.ejercicio4;

public class Main {
    public static void main(String[] args) {
        Producto producto = new Producto("Auriculares", 50000);
        producto.agregarObservador(new CorreoSimulado());
        producto.agregarObservador(new AvisoWeb());
        producto.actualizarPrecio(45000); // Notifica porque bajó.
        producto.actualizarPrecio(47000); // No notifica porque subió.
    }
}
