package ejercicio_7;

public class Main {
    public static void main(String[] args) {
        CreadorInterfaz creador = new CreadorEscritorio();
        creador.construirPantalla();

        System.out.println();

        creador = new CreadorMovil();
        creador.construirPantalla();
    }
}
