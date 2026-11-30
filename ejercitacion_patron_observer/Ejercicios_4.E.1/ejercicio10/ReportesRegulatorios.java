package observer.ejercicio10;

public class ReportesRegulatorios implements ObservadorRiesgo {
    public String getNombre() {
        return "Reportes regulatorios";
    }

    public void procesar(String cliente, String nivelRiesgo) {
        System.out.println("Reporte regulatorio generado para " + cliente);
    }
}
