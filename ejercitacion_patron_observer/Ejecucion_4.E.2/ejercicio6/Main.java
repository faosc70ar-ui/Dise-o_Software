package ejercicios.ejercicio6;

public class Main {
    public static void main(String[] args) {
        MercadoDivisas mercado = new MercadoDivisas();
        CotizacionObserver grafico = new GraficoTendencia();
        mercado.agregarObservador(grafico);
        mercado.agregarObservador(new TablaConversion());
        mercado.agregarObservador(new AlarmaLimite(1200));
        mercado.actualizarCotizacion("USD", 1100);
        mercado.actualizarCotizacion("USD", 1210);
        mercado.quitarObservador(grafico);
        mercado.actualizarCotizacion("USD", 1190);
    }
}
