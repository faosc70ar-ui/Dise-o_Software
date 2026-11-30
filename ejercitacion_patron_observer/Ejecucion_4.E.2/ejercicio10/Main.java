package ejercicios.ejercicio10;

public class Main {
    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta("CORP-001", NivelRiesgo.MEDIO);
        GestorRiesgo gestor = new GestorRiesgo();
        gestor.agregarObservador(new SubsistemaAML());
        gestor.agregarObservador(new AnalisisLegal());
        gestor.agregarObservador(new NotificacionRegulatoria());

        gestor.cambiarRiesgo(cuenta, NivelRiesgo.ALTO);
        gestor.cambiarRiesgo(cuenta, NivelRiesgo.CRITICO);

        System.out.println("\n--- REGISTRO DE AUDITORÍA ---");
        for (ResultadoAuditoria resultado : gestor.obtenerAuditoria()) System.out.println(resultado);
    }
}
