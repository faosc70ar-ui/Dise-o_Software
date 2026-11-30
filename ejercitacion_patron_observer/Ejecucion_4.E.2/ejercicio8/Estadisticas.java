package ejercicios.ejercicio8;

public class Estadisticas implements StockObserver {
    @Override public void stockActualizado(String producto, int cantidad) {
        System.out.println("Estadísticas actualizadas: " + producto + " tiene " + cantidad + " unidades.");
    }
}
