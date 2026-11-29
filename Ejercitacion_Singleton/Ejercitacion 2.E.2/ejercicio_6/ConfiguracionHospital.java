package ejercicio_6;

import java.time.LocalTime;

public class ConfiguracionHospital {
    private static ConfiguracionHospital instancia;

    private String nombreHospital;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private int duracionTurno;

    private ConfiguracionHospital() {
        nombreHospital = "Hospital Central";
        horarioApertura = LocalTime.of(8, 0);
        horarioCierre = LocalTime.of(20, 0);
        duracionTurno = 30;
    }

    // Inicializacion diferida: el objeto se crea cuando se solicita por primera vez.
    public static ConfiguracionHospital getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionHospital();
        }
        return instancia;
    }

    public String getNombreHospital() { return nombreHospital; }
    public LocalTime getHorarioApertura() { return horarioApertura; }
    public LocalTime getHorarioCierre() { return horarioCierre; }
    public int getDuracionTurno() { return duracionTurno; }

    public void setNombreHospital(String nombreHospital) {
        if (nombreHospital != null && !nombreHospital.isBlank()) {
            this.nombreHospital = nombreHospital;
        } else {
            System.out.println("El nombre no puede estar vacio");
        }
    }

    public void setHorarioApertura(LocalTime horarioApertura) {
        if (horarioApertura != null && horarioApertura.isBefore(horarioCierre)) {
            this.horarioApertura = horarioApertura;
        } else {
            System.out.println("La apertura debe ser anterior al cierre");
        }
    }

    public void setHorarioCierre(LocalTime horarioCierre) {
        if (horarioCierre != null && horarioCierre.isAfter(horarioApertura)) {
            this.horarioCierre = horarioCierre;
        } else {
            System.out.println("El cierre debe ser posterior a la apertura");
        }
    }

    public void setDuracionTurno(int duracionTurno) {
        if (duracionTurno > 0) {
            this.duracionTurno = duracionTurno;
        } else {
            System.out.println("La duracion del turno debe ser positiva");
        }
    }
}
