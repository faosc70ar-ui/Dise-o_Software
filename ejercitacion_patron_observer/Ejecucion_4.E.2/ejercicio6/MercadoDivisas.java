package ejercicios.ejercicio6;

import java.util.ArrayList;
import java.util.List;

public class MercadoDivisas {
    private final List<CotizacionObserver> observadores = new ArrayList<>();
    private double valorAnterior;
    private boolean tieneValorAnterior;

    public synchronized void agregarObservador(CotizacionObserver o) { observadores.add(o); }
    public synchronized void quitarObservador(CotizacionObserver o) { observadores.remove(o); }

    public void actualizarCotizacion(String divisa, double nuevoValor) {
        if (nuevoValor <= 0) throw new IllegalArgumentException("La cotización debe ser positiva");
        Cotizacion cotizacion;
        List<CotizacionObserver> copia;
        synchronized (this) {
            double diferencia = tieneValorAnterior ? (nuevoValor - valorAnterior) * 100.0 / valorAnterior : 0;
            cotizacion = new Cotizacion(divisa, nuevoValor, diferencia);
            valorAnterior = nuevoValor;
            tieneValorAnterior = true;
            copia = new ArrayList<>(observadores);
        }
        // Se notifica sobre una copia: los cambios de suscripción no alteran este recorrido.
        for (CotizacionObserver o : copia) o.actualizar(cotizacion);
    }
}
