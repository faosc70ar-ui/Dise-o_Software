package ejercicios.ejercicio4;

import java.util.ArrayList;
import java.util.List;

public class Producto {
    private final String nombre;
    private double precio;
    private final List<PrecioObserver> observadores = new ArrayList<>();

    public Producto(String nombre, double precio) {
        if (precio < 0) throw new IllegalArgumentException("El precio no puede ser negativo");
        this.nombre = nombre; this.precio = precio;
    }
    public synchronized double getPrecio() { return precio; }
    public void agregarObservador(PrecioObserver o) { observadores.add(o); }
    public void quitarObservador(PrecioObserver o) { observadores.remove(o); }

    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio < 0) throw new IllegalArgumentException("El precio no puede ser negativo");
        double anterior;
        synchronized (this) { anterior = precio; precio = nuevoPrecio; }
        if (nuevoPrecio < anterior) {
            double descuento = (anterior - nuevoPrecio) * 100.0 / anterior;
            for (PrecioObserver o : new ArrayList<>(observadores))
                o.actualizar(nombre, anterior, nuevoPrecio, descuento);
        }
    }
}
