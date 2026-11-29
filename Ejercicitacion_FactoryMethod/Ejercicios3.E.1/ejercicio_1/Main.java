package ejercicio_1;

public class Main {
    public static void main(String[] args) {
        CreadorDocumento creadorTexto = new CreadorTexto();
        CreadorDocumento creadorEnriquecido = new CreadorEnriquecido();

        creadorTexto.abrirDocumento();
        creadorEnriquecido.abrirDocumento();
    }
}
