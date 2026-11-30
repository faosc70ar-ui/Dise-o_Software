package ejercicios.ejercicio4;

public interface PrecioObserver {
    void actualizar(String producto, double precioAnterior, double precioNuevo, double descuentoPorcentaje);
}
