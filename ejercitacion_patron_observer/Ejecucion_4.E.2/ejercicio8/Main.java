package ejercicios.ejercicio8;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario("Teclado", 10);
        inventario.agregarObservador(new Facturacion());
        inventario.agregarObservador(new Estadisticas());
        inventario.cambiarStock(5);
        inventario.cambiarStock(-3);
    }
}
