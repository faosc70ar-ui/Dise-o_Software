package ejercicio_7;

public class NumeroAtencion {
    private int numero;
    private String terminal;

    public NumeroAtencion(int numero, String terminal) {
        this.numero = numero;
        this.terminal = terminal;
    }

    public int getNumero() { return numero; }
    public String getTerminal() { return terminal; }

    public void mostrarDatos() {
        System.out.println("Numero: " + numero + " | Terminal: " + terminal);
    }
}
