package ejercicios.ejercicio6;

public class Cotizacion {
    private final String divisa;
    private final double valor;
    private final double diferenciaPorcentual;

    public Cotizacion(String divisa, double valor, double diferenciaPorcentual) {
        this.divisa = divisa; this.valor = valor; this.diferenciaPorcentual = diferenciaPorcentual;
    }
    public String getDivisa() { return divisa; }
    public double getValor() { return valor; }
    public double getDiferenciaPorcentual() { return diferenciaPorcentual; }
}
