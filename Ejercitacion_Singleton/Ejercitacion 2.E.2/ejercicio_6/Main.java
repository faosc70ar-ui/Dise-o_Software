package ejercicio_6;

import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        // La primera llamada crea la instancia.
        ConfiguracionHospital recepcion = ConfiguracionHospital.getInstancia();
        // La segunda llamada recupera la instancia existente.
        ConfiguracionHospital consultorios = ConfiguracionHospital.getInstancia();

        recepcion.setNombreHospital("Hospital del Parque");
        recepcion.setHorarioApertura(LocalTime.of(7, 30));
        recepcion.setHorarioCierre(LocalTime.of(19, 30));
        recepcion.setDuracionTurno(20);

        System.out.println("Datos desde consultorios:");
        System.out.println("Nombre: " + consultorios.getNombreHospital());
        System.out.println("Horario: " + consultorios.getHorarioApertura()
                + " a " + consultorios.getHorarioCierre());
        System.out.println("Duracion: " + consultorios.getDuracionTurno() + " minutos");
        System.out.println("¿Misma instancia? " + (recepcion == consultorios));
    }
}
