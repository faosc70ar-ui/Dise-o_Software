package observer.ejercicio06;

public class Main {
    public static void main(String[] args) {
        Mercado mercado = new Mercado("ACME", 100.0);

        mercado.suscribir(new PanelInversor("Grafico de lineas"));
        mercado.suscribir(new PanelInversor("Tabla de resumen"));
        mercado.suscribir(new PanelInversor("Alerta de volatilidad"));

        mercado.actualizarPrecio(105.0);
        mercado.actualizarPrecio(99.0);
    }
}
