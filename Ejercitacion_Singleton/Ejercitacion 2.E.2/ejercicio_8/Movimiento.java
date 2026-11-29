package ejercicio_8;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimiento {
    private String codigoInsumo;
    private String tipo;
    private int cantidad;
    private String sector;
    private LocalDateTime fecha;

    public Movimiento(String codigoInsumo, String tipo, int cantidad, String sector) {
        this.codigoInsumo = codigoInsumo;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.sector = sector;
        this.fecha = LocalDateTime.now();
    }

    public String getCodigoInsumo() { return codigoInsumo; }
    public String getTipo() { return tipo; }
    public int getCantidad() { return cantidad; }
    public String getSector() { return sector; }

    public void mostrarDatos() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println(fecha.format(formato) + " | " + codigoInsumo + " | "
                + tipo + " | Cantidad: " + cantidad + " | Sector: " + sector);
    }
}
