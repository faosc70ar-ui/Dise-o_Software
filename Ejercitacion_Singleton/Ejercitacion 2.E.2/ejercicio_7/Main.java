package ejercicio_7;

public class Main {
    public static void main(String[] args) {
        GeneradorNumeros terminal1 = GeneradorNumeros.getInstancia();
        GeneradorNumeros terminal2 = GeneradorNumeros.getInstancia();
        GeneradorNumeros terminal3 = GeneradorNumeros.getInstancia();

        // Veinte solicitudes alternadas y secuenciales.
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 1) {
                terminal1.generarNumero("Terminal 1");
            } else if (i % 3 == 2) {
                terminal2.generarNumero("Terminal 2");
            } else {
                terminal3.generarNumero("Terminal 3");
            }
        }

        System.out.println("\nUltimo numero emitido: " + terminal1.getUltimoNumero());
        System.out.println("\nHistorial:");
        terminal2.mostrarHistorial();

        System.out.println("\n¿Las tres terminales comparten el generador? "
                + (terminal1 == terminal2 && terminal2 == terminal3));
    }
}
