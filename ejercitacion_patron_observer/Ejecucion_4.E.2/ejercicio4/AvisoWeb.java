package ejercicios.ejercicio4;

public class AvisoWeb implements PrecioObserver {
    @Override public void actualizar(String producto, double anterior, double nuevo, double descuento) {
        System.out.printf("Panel web: ¡Oferta en %s! Ahora cuesta $%.2f (%.1f%% menos).%n", producto, nuevo, descuento);
    }
}
