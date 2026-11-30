package ejercicios.ejercicio6;

public class GraficoTendencia implements CotizacionObserver {
    @Override public void actualizar(Cotizacion c) {
        System.out.printf("Gráfico: %s = %.2f (variación %.2f%%)%n", c.getDivisa(), c.getValor(), c.getDiferenciaPorcentual());
    }
}
