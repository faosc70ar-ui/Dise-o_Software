package observer.ejercicio04;

import java.util.ArrayList;

public class Producto {
    private String nombre;
    private int stock;
    private int umbral;
    private ArrayList<ObservadorStock> observadores =
            new ArrayList<ObservadorStock>();

    public Producto(String nombre, int stock, int umbral) {
        this.nombre = nombre;
        this.stock = stock;
        this.umbral = umbral;
    }

    public void suscribir(ObservadorStock observador) {
        observadores.add(observador);
    }

    public void cancelarSuscripcion(ObservadorStock observador) {
        observadores.remove(observador);
    }

    public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a vender debe ser positiva.");
            return;
        }
        if (cantidad > stock) {
            System.out.println("No hay stock suficiente.");
            return;
        }

        stock = stock - cantidad;
        System.out.println("Venta realizada. Stock de " + nombre + ": " + stock);

        if (stock <= umbral) {
            for (ObservadorStock observador : observadores) {
                observador.actualizar(nombre, stock);
            }
        }
    }

    public int getStock() {
        return stock;
    }
}
