package ejercicios.ejercicio8;

public class Facturacion implements StockObserver {
    @Override public void stockActualizado(String producto, int cantidad) {
        System.out.println("Facturación recibió cambio de stock de " + producto + ": " + cantidad);
    }
}
