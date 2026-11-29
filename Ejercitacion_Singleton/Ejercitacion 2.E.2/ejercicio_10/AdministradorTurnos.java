package ejercicio_10;

import java.util.HashMap;
import java.util.HashSet;

public class AdministradorTurnos {
    private static AdministradorTurnos instancia;
    private HashSet<String> horariosDisponibles;
    private HashMap<String, Turno> turnosOcupados;

    private AdministradorTurnos() {
        horariosDisponibles = new HashSet<>();
        turnosOcupados = new HashMap<>();
    }

    public static synchronized AdministradorTurnos getInstancia() {
        if (instancia == null) {
            instancia = new AdministradorTurnos();
        }
        return instancia;
    }

    // La clave identifica profesional + fecha + horario.
    private String crearClave(String profesional, String fecha, String horario) {
        return profesional + "|" + fecha + "|" + horario;
    }

    public synchronized void agregarHorario(String profesional, String fecha, String horario) {
        if (profesional == null || profesional.isBlank() || fecha == null || fecha.isBlank()
                || horario == null || horario.isBlank()) {
            System.out.println("Datos de horario invalidos");
            return;
        }

        horariosDisponibles.add(crearClave(profesional, fecha, horario));
        System.out.println("Horario cargado: " + profesional + " " + fecha + " " + horario);
    }

    public synchronized void reservarTurno(String paciente, String profesional, String fecha, String horario) {
        if (paciente == null || paciente.isBlank()) {
            System.out.println("Paciente invalido");
            return;
        }

        String clave = crearClave(profesional, fecha, horario);

        if (!horariosDisponibles.contains(clave)) {
            System.out.println(paciente + ": el horario no esta disponible en la agenda");
            return;
        }

        if (turnosOcupados.containsKey(clave)) {
            System.out.println(paciente + ": el horario ya fue reservado");
            return;
        }

        turnosOcupados.put(clave, new Turno(paciente, profesional, fecha, horario));
        System.out.println(paciente + ": turno confirmado");
    }

    public synchronized void cancelarTurno(String profesional, String fecha, String horario) {
        String clave = crearClave(profesional, fecha, horario);
        if (turnosOcupados.remove(clave) != null) {
            System.out.println("Turno cancelado");
        } else {
            System.out.println("No existe un turno reservado en ese horario");
        }
    }

    public synchronized void mostrarAgenda() {
        System.out.println("\nAgenda:");
        for (String clave : horariosDisponibles) {
            Turno turno = turnosOcupados.get(clave);
            if (turno == null) {
                System.out.println(clave + " | DISPONIBLE");
            } else {
                turno.mostrarDatos();
            }
        }
    }
}
