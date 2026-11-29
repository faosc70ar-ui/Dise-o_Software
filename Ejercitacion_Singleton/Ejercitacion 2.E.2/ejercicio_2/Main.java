package ejercicio_2;

public class Main {
    public static void main(String[] args) {
        RegistroActividades prestamos = RegistroActividades.getInstancia();
        RegistroActividades devoluciones = RegistroActividades.getInstancia();
        RegistroActividades atencion = RegistroActividades.getInstancia();

        prestamos.registrarActividad(new Actividad("Prestamos", "Se registro un prestamo"));
        devoluciones.registrarActividad(new Actividad("Devoluciones", "Se recibio un libro"));
        atencion.registrarActividad(new Actividad("Atencion", "Se actualizo un socio"));
        prestamos.registrarActividad(new Actividad("Prestamos", "Se renovo un prestamo"));

        System.out.println("Historial completo:");
        prestamos.mostrarHistorial();

        System.out.println("\nActividades del sector Prestamos:");
        atencion.mostrarPorSector("Prestamos");

        System.out.println("\nTotal de eventos: " + devoluciones.getCantidadActividades());
        System.out.println("¿Es el mismo registro? " + (prestamos == devoluciones));
    }
}
