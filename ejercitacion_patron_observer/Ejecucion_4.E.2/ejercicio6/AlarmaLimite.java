package ejercicios.ejercicio6;

public class AlarmaLimite implements CotizacionObserver {
    private final double limite;
    public AlarmaLimite(double limite) { this.limite = limite; }
    @Override public void actualizar(Cotizacion c) {
        if (c.getValor() >= limite) System.out.println("Alarma: se alcanzó el límite configurado.");
    }
}
