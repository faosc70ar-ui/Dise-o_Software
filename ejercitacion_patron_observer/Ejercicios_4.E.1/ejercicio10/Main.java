package observer.ejercicio10;

public class Main {
    public static void main(String[] args) {
        PerfilRiesgo perfil = new PerfilRiesgo("Cliente 458", "BAJO");

        perfil.agregarObservador(new CumplimientoLegal());
        perfil.agregarObservador(new PrevencionLavado());
        perfil.agregarObservador(new ReportesRegulatorios());

        perfil.cambiarRiesgo("ALTO");

        System.out.println("\nREGISTRO DE AUDITORIA:");
        for (RegistroAuditoria registro : perfil.obtenerAuditoria()) {
            System.out.println(registro);
        }
    }
}
