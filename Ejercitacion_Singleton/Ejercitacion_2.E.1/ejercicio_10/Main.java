package ejercicio_10;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Se obtiene la instancia única del auditor.
        AuditorSeguridad auditor = AuditorSeguridad.INSTANCE;

        // Se registran acciones críticas realizadas por operadores.
        auditor.registrarEvento(
                "SESION-001",
                "Axel",
                "TRANSFERENCIA",
                "Transferencia de $25000 a la cuenta 102"
        );

        auditor.registrarEvento(
                "SESION-001",
                "Axel",
                "MODIFICACION_PERMISOS",
                "Se modificó el nivel de acceso del usuario 15"
        );

        auditor.registrarEvento(
                "SESION-002",
                "Juan",
                "INICIO_SESION",
                "El operador inició sesión"
        );

        // Se consulta la cantidad de registros almacenados.
        System.out.println("\nCantidad de registros: " + auditor.cantidadRegistros());

        // Se obtiene una copia de solo lectura de toda la traza.
        List<EventoAuditoria> traza = auditor.obtenerTrazaCompleta();

        System.out.println("\n===== TRAZA DE AUDITORÍA =====");

        // Se muestran los eventos respetando el orden en que fueron registrados.
        for (EventoAuditoria evento : traza) {
            System.out.println(evento);
        }

        // Se comprueba que el auditor es el mismo Singleton.
        AuditorSeguridad auditor2 = AuditorSeguridad.INSTANCE;
        System.out.println("\n¿Es la misma instancia? " + (auditor == auditor2));
    }
}
