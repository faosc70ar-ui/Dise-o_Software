package ejercicio_9;

public class DocumentoImpresion {
    private String id;
    private String nombre;
    private String sector;
    private int paginas;

    public DocumentoImpresion(String id, String nombre, String sector, int paginas) {
        this.id = id;
        this.nombre = nombre;
        this.sector = sector;
        this.paginas = paginas;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getSector() { return sector; }
    public int getPaginas() { return paginas; }

    public void mostrarDatos() {
        System.out.println("ID: " + id + " | Documento: " + nombre + " | Sector: "
                + sector + " | Paginas: " + paginas);
    }
}
