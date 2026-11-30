package observer.ejercicio03;

public class Main {
    public static void main(String[] args) {
        SistemaEmpleados sistema = new SistemaEmpleados();

        ObservadorAuditoria consola = new RegistroConsola();
        ObservadorAuditoria archivo = new RegistroArchivo();

        sistema.agregarAuditor(consola);
        sistema.agregarAuditor(archivo);

        sistema.modificarEmpleado("Carlos", "Supervisor");

        sistema.quitarAuditor(consola);
        sistema.modificarEmpleado("Lucia", "Administrativa");
    }
}
