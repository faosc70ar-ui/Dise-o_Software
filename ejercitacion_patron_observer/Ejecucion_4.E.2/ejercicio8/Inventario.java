package ejercicios.ejercicio8;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private final String producto;
    private int stock;
    private final List<StockObserver> observadores = new ArrayList<>();
    public Inventario(String producto, int stockInicial) { this.producto = producto; this.stock = stockInicial; }
    public void agregarObservador(StockObserver o) { observadores.add(o); }
    public void quitarObservador(StockObserver o) { observadores.remove(o); }
    public void cambiarStock(int cantidad) {
        if (stock + cantidad < 0) throw new IllegalArgumentException("No hay stock suficiente");
        stock += cantidad;
        for (StockObserver o : new ArrayList<>(observadores)) o.stockActualizado(producto, stock);
    }
}
