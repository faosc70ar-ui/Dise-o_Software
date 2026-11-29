package ejercicio_6;

public class Main {
    static void main() {
        var pestania = GestorTema.getInstancia();
        var pestania2 = GestorTema.getInstancia();

        pestania.mostrarModo();
        pestania.activarOscuro();

        pestania.mostrarModo();
        pestania2.activarClaro();
        pestania2.mostrarModo();
        pestania.mostrarModo();
    }
}
