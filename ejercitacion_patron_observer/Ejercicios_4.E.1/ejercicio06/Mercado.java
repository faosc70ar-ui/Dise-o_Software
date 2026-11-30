package observer.ejercicio06;

import java.util.ArrayList;

public class Mercado {
    private ArrayList<ObservadorCotizacion> observadores =
            new ArrayList<ObservadorCotizacion>();
    private String activo;
    private double precioAnterior;
    private double precioActual;

    public Mercado(String activo, double precioInicial) {
        this.activo = activo;
        this.precioAnterior = precioInicial;
        this.precioActual = precioInicial;
    }

    public synchronized void suscribir(ObservadorCotizacion observador) {
        observadores.add(observador);
    }

    public synchronized void cancelarSuscripcion(ObservadorCotizacion observador) {
        observadores.remove(observador);
    }

    public synchronized void actualizarPrecio(double nuevoPrecio) {
        if (precioActual == 0) {
            System.out.println("No se puede calcular la variacion.");
            return;
        }

        precioAnterior = precioActual;
        precioActual = nuevoPrecio;
        double variacion = ((precioActual - precioAnterior) / precioAnterior) * 100;

        Cotizacion cotizacion = new Cotizacion(activo, precioActual, variacion);
        ArrayList<ObservadorCotizacion> copia =
                new ArrayList<ObservadorCotizacion>(observadores);

        for (ObservadorCotizacion observador : copia) {
            observador.actualizar(cotizacion.getActivo(),
                    cotizacion.getPrecio(), cotizacion.getVariacion());
        }
    }
}
