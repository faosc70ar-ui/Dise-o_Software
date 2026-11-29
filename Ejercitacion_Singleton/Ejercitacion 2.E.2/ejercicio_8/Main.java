package ejercicio_8;

public class Main {
    public static void main(String[] args) {
        RegistroMovimientos deposito = RegistroMovimientos.getInstancia();
        RegistroMovimientos consultorios = RegistroMovimientos.getInstancia();
        RegistroMovimientos laboratorio = RegistroMovimientos.getInstancia();

        // El saldo inicial se carga como una entrada, no como un valor separado.
        deposito.registrarEntrada("GUANTES", 100, "Deposito");
        deposito.registrarSalida("GUANTES", 15, "Consultorios");
        laboratorio.registrarSalida("GUANTES", 20, "Laboratorio");
        consultorios.registrarEntrada("JERINGAS", 50, "Deposito");
        laboratorio.registrarSalida("GUANTES", 100, "Laboratorio"); // Se rechaza por falta de saldo.

        System.out.println("\nHistorial completo:");
        deposito.mostrarHistorial();

        System.out.println("\nMovimientos de GUANTES:");
        consultorios.mostrarPorInsumo("GUANTES");

        deposito.mostrarSaldos();
        System.out.println("\n¿Los sectores usan el mismo registro? "
                + (deposito == consultorios && consultorios == laboratorio));
    }
}
