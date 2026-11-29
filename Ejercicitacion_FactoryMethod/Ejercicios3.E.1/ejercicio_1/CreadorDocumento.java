package ejercicio_1;

// Clase creadora que declara el método de fábrica.
public abstract class CreadorDocumento {
    public abstract Documento crearDocumento();

    public void abrirDocumento() {
        Documento documento = crearDocumento();
        documento.abrir();
    }
}
