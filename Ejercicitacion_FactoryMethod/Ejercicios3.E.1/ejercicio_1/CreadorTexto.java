package ejercicio_1;

public class CreadorTexto extends CreadorDocumento {
    @Override
    public Documento crearDocumento() {
        return new DocumentoTexto();
    }
}
