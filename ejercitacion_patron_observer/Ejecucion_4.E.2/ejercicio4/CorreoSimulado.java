package ejercicios.ejercicio4;

public class CorreoSimulado implements PrecioObserver {
    @Override public void actualizar(String producto, double anterior, double nuevo, double descuento) {
        System.out.printf("Correo: %s bajó de $%.2f a $%.2f (%.1f%% de descuento).%n", producto, anterior, nuevo, descuento);
    }
}
